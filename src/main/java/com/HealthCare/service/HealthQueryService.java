package com.HealthCare.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.ahocorasick.trie.Emit;
import org.ahocorasick.trie.Trie;
import org.springframework.dao.DataAccessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; 

import com.HealthCare.DTO.DetectedEntity;
import com.HealthCare.DTO.IntentResponse;
import com.HealthCare.model.AgentSessions;
import com.HealthCare.model.ChatbotAuditLog;
import com.HealthCare.model.HealthKnowledgeBase;
import com.HealthCare.model.KnowledgeIndex;
import com.HealthCare.model.MedicalIntent;
import com.HealthCare.model.SynonymDictionary;
import com.HealthCare.repository.ChatbotAuditRepository;
import com.HealthCare.repository.HealthKnowledgeRepository;
import com.HealthCare.repository.KnowledgeIndexRepository;
import com.HealthCare.repository.SynonymRepository;

@Service
public class HealthQueryService {

    private Trie trie;

    @Autowired
    private HealthKnowledgeRepository knowledgeRepository;

    @Autowired
    private KnowledgeIndexRepository indexRepository;

    @Autowired
    private SynonymRepository synonymRepository;

    @Autowired
    private ChatbotAuditRepository auditRepository;

    private Map<Integer, Set<String>> indexedCache = new HashMap<>();
    private Map<String, List<String>> synonymCache = new HashMap<>();
    private Map<String, String> reverseSynonymMap = new HashMap<>();
    private Map<String, Set<Integer>> keywordToKnowledgeMap = new HashMap<>();

    private final Set<String> stopWords = new HashSet<>(
            Arrays.asList("is","the","a","an","are","what","how","to",
                    "for","of","and","in","on","with","i","have","me","give","some"));

    // =========================================================
    // INIT
    // =========================================================
    @PostConstruct
    public void init() {
    	 loadCache();
         buildTrie();
    }

    private void loadCache() {

        // 🔹 Load Knowledge Index
        for (KnowledgeIndex idx : indexRepository.findAll()) {

            int knowledgeId = idx.getKnowledgeId();

            Set<String> words = Arrays.stream(idx.getIndexedWords().split(","))
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .collect(Collectors.toSet());

            indexedCache.put(knowledgeId, words);

            // 🔥 Build inverted index
            for (String word : words) {
                keywordToKnowledgeMap
                    .computeIfAbsent(word, k -> new HashSet<>())
                    .add(knowledgeId);
            }
        }

        // 🔹 Load Synonyms
        for (SynonymDictionary s : synonymRepository.findByIsActive(true)) {

            String base = s.getWord().toLowerCase();
            String syn = s.getSynonym().toLowerCase();

            synonymCache.computeIfAbsent(base, k -> new ArrayList<>()).add(syn);
            reverseSynonymMap.put(syn, base);

            // 🔥 Add synonym also to inverted index
            keywordToKnowledgeMap
                .computeIfAbsent(base, k -> new HashSet<>());
        }
    }

    private void buildTrie() {

        Trie.TrieBuilder builder = Trie.builder().ignoreCase();

        indexedCache.values()
                .forEach(set -> set.forEach(builder::addKeyword));

        reverseSynonymMap.keySet()
                .forEach(builder::addKeyword);

        trie = builder.build();
    }

    // =========================================================
    // MAIN HANDLER
    // =========================================================
    public IntentResponse handleGeneralHealthQuery(String message,
            AgentSessions session) {

String cleaned = cleanMessage(message);

List<String> tokens = Arrays.stream(cleaned.split(" "))
.filter(w -> !stopWords.contains(w))
.collect(Collectors.toList());

MedicalIntent intent = classifyIntent(new HashSet<>(tokens));

if (intent == MedicalIntent.EMERGENCY) {
return new IntentResponse(
"EMERGENCY",
"🚨 This may be a medical emergency. Please visit hospital immediately.",
"",
new ArrayList<>(),
1.0,
"HIGH"
);
}

// 🔥 STEP 1 — Extract matched keywords using Trie
Set<String> matchedKeywords = new HashSet<>();

trie.parseText(cleaned).forEach(hit -> {
matchedKeywords.add(hit.getKeyword().toLowerCase());
});

if (matchedKeywords.isEmpty()) {
return buildFallbackResponse(message, session);
}

// 🔥 STEP 2 — Normalize synonyms (expand, not replace)
Set<String> expandedKeywords = new HashSet<>(matchedKeywords);

for (String word : matchedKeywords) {

// reverse mapping
String base = reverseSynonymMap.getOrDefault(word, word);
expandedKeywords.add(base);

// forward synonyms
if (synonymCache.containsKey(base)) {
expandedKeywords.addAll(synonymCache.get(base));
}
}

// 🔥 STEP 3 — Get candidate Knowledge IDs
Set<Integer> candidateIds = new HashSet<>();

for (String keyword : expandedKeywords) {
Set<Integer> ids = keywordToKnowledgeMap.get(keyword);
if (ids != null) {
candidateIds.addAll(ids);
}
}

if (candidateIds.isEmpty()) {
return buildFallbackResponse(message, session);
}

// 🔥 STEP 4 — Score ONLY candidates
double bestScore = 0;
HealthKnowledgeBase bestMatch = null;

List<HealthKnowledgeBase> candidates =
knowledgeRepository.findAllById(candidateIds);

for (HealthKnowledgeBase kb : candidates) {

if (kb.getIntent_type() != null &&
!kb.getIntent_type().equalsIgnoreCase(intent.name())) {
continue;
}

Set<String> dbWords = indexedCache.get(kb.getId());
if (dbWords == null) continue;

double score = semanticScore(expandedKeywords, dbWords);

if (score > bestScore) {
bestScore = score;
bestMatch = kb;
}
}

return buildFinalResponse(bestMatch, bestScore, message, session);
}

    // =========================================================
    // INTENT CLASSIFIER
    // =========================================================
    private MedicalIntent classifyIntent(Set<String> tokens) {

    	if (tokens.contains("tips")) {

    	    if (tokens.contains("improve") ||
    	        tokens.contains("boost") ||
    	        tokens.contains("gain") ||
    	        tokens.contains("increase")) {
    	        return MedicalIntent.IMPROVEMENT;
    	    }

    	    if (tokens.contains("prevent") ||
    	        tokens.contains("avoid")) {
    	        return MedicalIntent.PREVENTION;
    	    }

    	    if (tokens.contains("pain") ||
    	        tokens.contains("fever") ||
    	        tokens.contains("cough")) {
    	        return MedicalIntent.SYMPTOM;
    	    }
    	}
    	
    	
        if (tokens.contains("severe") ||
            tokens.contains("unbearable") ||
            tokens.contains("emergency") ||
            tokens.contains("urgent")) {
            return MedicalIntent.EMERGENCY;
        }

        if (tokens.contains("pain") ||
            tokens.contains("swelling") ||
            tokens.contains("fever") ||
            tokens.contains("infection")) {
            return MedicalIntent.SYMPTOM;
        }

        if (tokens.contains("improve") ||
            tokens.contains("increase") ||
            tokens.contains("boost") ||
            tokens.contains("enhance") ||
            tokens.contains("gain")) {
            return MedicalIntent.IMPROVEMENT;
        }

        if (tokens.contains("prevent") ||
            tokens.contains("avoid")) {
            return MedicalIntent.PREVENTION;
        }

        if (tokens.contains("dosage") ||
            tokens.contains("medicine") ||
            tokens.contains("tablet")) {
            return MedicalIntent.MEDICATION;
        }

        if (tokens.contains("what") ||
            tokens.contains("define")) {
            return MedicalIntent.GENERAL_INFO;
        }

        return MedicalIntent.UNKNOWN;
    }

    
    
    // =========================================================
    // CLEAN
    // =========================================================
    private String cleanMessage(String msg) {
        return msg.toLowerCase()
                .replaceAll("[^a-zA-Z0-9 ]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private Set<String> generateNGrams(List<String> tokens) {

        Set<String> phrases = new HashSet<>();

        for (int i = 0; i < tokens.size(); i++) {

            phrases.add(tokens.get(i));

            if (i + 1 < tokens.size())
                phrases.add(tokens.get(i) + " " + tokens.get(i+1));

            if (i + 2 < tokens.size())
                phrases.add(tokens.get(i) + " " + tokens.get(i+1)
                        + " " + tokens.get(i+2));
        }

        return phrases;
    }

    // =========================================================
    // IMPROVED SCORING (Balanced + Min Match)
    // =========================================================
    private double semanticScore(Set<String> queryPhrases,
                                 Set<String> dbWords) {

        double matchScore = 0;

        for (String db : dbWords) {

            Set<String> dbTokens =
                    new HashSet<>(Arrays.asList(db.split(" ")));

            for (String q : queryPhrases) {
                if (db.equals(q)) {
                    matchScore += 3;
                    continue;
                }

                Set<String> qTokens =
                        new HashSet<>(Arrays.asList(q.split(" ")));

                qTokens.retainAll(dbTokens);

                if (!qTokens.isEmpty()) {
                    matchScore += qTokens.size();
                }
            	System.out.println("qp:"+q+" db word:"+db+" score:"+matchScore);

            }
        }

//        if (matchScore < 2) return 0;  // 🔥 prevent weak match

        double precision = matchScore / queryPhrases.size();
        double recall = matchScore / dbWords.size();
        
    	System.out.println("precision:"+precision+" db word:"+(precision * 0.7) + (recall * 0.3)+" recall:"+recall);

        return (precision * 0.7) + (recall * 0.3);
    }

    // =========================================================
    // RESPONSE
    // =========================================================
    private IntentResponse buildFinalResponse(
            HealthKnowledgeBase bestMatch,
            double score,
            String message,
            AgentSessions session) {

        if (bestMatch == null || score < 0.25) {
            return buildFallbackResponse(message, session);
        }

        String severity = bestMatch.getSeverity_level();
        String response;

        if ("HIGH".equalsIgnoreCase(severity)) {
            response = "🚨 Your symptoms may require urgent medical attention. "
                    + "Please visit the nearest hospital immediately.";
        } else {
            response = bestMatch.getResponse_text()
                    + "\n\n⚠️ This is general health guidance only.";
        }

        ChatbotAuditLog log = new ChatbotAuditLog();
        log.setSession_id(session.getId());
        log.setUser_message(message);
        log.setSeverity_level(severity);
        log.setResponse_given(response);
        auditRepository.save(log);

        return new IntentResponse(
                "GENERAL_HEALTH_QUERY",
                response,
                "",
                new ArrayList<>(),
                score, 
                severity
        );
    }

    private IntentResponse buildFallbackResponse(String message,
                                                 AgentSessions session) {

        return new IntentResponse(
                "GENERAL_HEALTH_QUERY",
                "I'm unable to determine your condition clearly. "
                        + "Please consult a doctor for proper medical advice.",
                "",
                new ArrayList<>(),
                0.0,
                "LOW"
        );
    }
}
