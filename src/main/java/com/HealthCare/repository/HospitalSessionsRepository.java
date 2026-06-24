package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.HospitalSessions;

public interface HospitalSessionsRepository extends JpaRepository<HospitalSessions, Integer>{

	@Query(value = "select count(id) as count from hospital_sessions where session_name=:session_name and hospital_id=:hospital_id",nativeQuery = true)
	Integer isSessionAvailable(String session_name,int hospital_id);
	
	@Modifying
    @Transactional
	@Query(value = "update hospital_sessions set session_name=:session_name,doctor_id=:doctor_id,appointment_mode=:appointment_mode,session_start=:session_start,session_end=:session_end,slot_duration_minutes=:slot_duration_minutes,max_patients=:max_patients,is_active=:is_active,updated_at=now() where id=:id",nativeQuery = true)
	 int updateSession(
	            @Param("session_name") String session_name,
	            @Param("doctor_id") Integer doctor_id,
	            @Param("appointment_mode") String appointment_mode,
	            @Param("session_start") String session_start,
	            @Param("session_end") String session_end,
	            @Param("slot_duration_minutes") Integer slot_duration_minutes,
	            @Param("max_patients") Integer max_patients,
	            @Param("is_active") Boolean is_active,
	            @Param("id") Integer id
	    );
	
//	@Query(value = "select doctor_id,hs.id,h.user_id,session_name,appointment_mode,session_start,session_end,slot_duration_minutes,max_patients,is_active,updated_at,created_at from hospital_sessions as hs,hospitals as h where hs.hospital_id=h.id and hospital_id=:hospital_id and (:doctor_id=0 or doctor_id=:doctor_id)",nativeQuery = true)
	@Query(value = "select concat(first_name,' ',last_name,'-',(select specialization_name from specialization_master where id=d.specialization_id)) as doctor_name,doctor_id,hs.id,h.user_id,session_name,appointment_mode,session_start,session_end,slot_duration_minutes,max_patients,hs.is_active,hs.updated_at,hs.created_at from hospital_sessions as hs,hospitals as h,doctors as d where hs.hospital_id=h.id and d.id=hs.doctor_id and hs.hospital_id=:hospital_id and (:doctor_id=0 or doctor_id=:doctor_id) order by hs.created_at",nativeQuery = true)
	List<Map<String, Object>> getSessionListByHospitalId(int hospital_id,int doctor_id);
	
	//conflict_session
	@Query(value = "SELECT COUNT(*) AS conflict_count FROM hospital_sessions WHERE hospital_id = :hospital_id AND doctor_id = :doctor_id AND is_active = 1 AND is_delete = 0 AND :new_session_start <= session_end AND :new_session_end   >= session_start",nativeQuery = true)
	Integer getConflictCount(int hospital_id,int doctor_id,String new_session_start,String new_session_end);

	//conflict_session
	@Query(value = "SELECT COUNT(*) AS conflict_count FROM hospital_sessions WHERE hospital_id = :hospital_id AND doctor_id = :doctor_id AND is_active = 1 AND is_delete = 0 AND session_name=:session_name",nativeQuery = true)
	Integer isExistSessionName(int hospital_id,int doctor_id,String session_name);
	
	
//	@Query(value = "SELECT hs.id AS session_id,hs.session_name,hs.session_start,hs.session_end,hs.max_patients,COUNT(mr.id) AS booked_patients,(hs.max_patients - COUNT(mr.id)) AS remaining_patients,CASE WHEN (hs.max_patients - COUNT(mr.id)) > 0 THEN 'OPEN' ELSE 'FULL' END AS status,CASE WHEN CURTIME() > hs.session_end THEN 0 ELSE 1 END AS booking_enabled FROM hospital_sessions hs LEFT JOIN medical_records mr ON mr.visit_date = CURDATE() AND mr.isactive = 1 AND TIME(mr.created_at) BETWEEN hs.session_start AND hs.session_end  WHERE hs.hospital_id = :hospital_id AND hs.appointment_mode = 'TOKEN' AND hs.is_active = 1 AND hs.is_delete = 0 AND CURTIME() BETWEEN hs.session_start AND hs.session_end  GROUP BY hs.id",nativeQuery = true)
	@Query(value = "SELECT     hs.id AS session_id,     hs.session_name,     hs.session_start,     hs.session_end,     hs.max_patients,      COUNT(mr.id) AS booked_patients,     (hs.max_patients - COUNT(mr.id)) AS remaining_patients,      CASE                  WHEN :ap_date < CURDATE()              OR (:ap_date = CURDATE() AND CURTIME() > hs.session_end)         THEN 'CLOSED'          WHEN (hs.max_patients - COUNT(mr.id)) > 0         THEN 'OPEN'          ELSE 'FULL'     END AS status,      CASE         WHEN :ap_date < CURDATE()              OR (:ap_date = CURDATE() AND CURTIME() > hs.session_end)\n"
			+ "      THEN 0         ELSE 1     END AS booking_enabled  FROM hospital_sessions hs LEFT JOIN medical_records mr        ON mr.visit_date = :ap_date       AND mr.isactive = 1       AND TIME(mr.appointment_time) BETWEEN hs.session_start AND hs.session_end  WHERE hs.hospital_id = :hospital_id   AND hs.appointment_mode = 'TOKEN'   AND hs.is_active = 1   AND hs.is_delete = 0 AND hs.doctor_id=:doctor_id GROUP BY     hs.id,     hs.session_name,     hs.session_start,     hs.session_end,     hs.max_patients  ORDER BY     hs.session_start;",nativeQuery = true)
	List<Map<String, Object>> getAppointmentsByHospitalToken(String ap_date,int hospital_id,int doctor_id);
	
//	@Query(value = "WITH RECURSIVE active_session AS (     SELECT *     FROM hospital_sessions     WHERE hospital_id = :hospital_id       AND appointment_mode = 'TIME'       AND is_active = 1       AND is_delete = 0       AND CURTIME() BETWEEN session_start AND session_end     ORDER BY session_start     LIMIT 1 ), time_slots AS (     SELECT         s.id AS session_id,         s.session_start AS slot_start,         ADDTIME(\n"
//			+ "         s.session_start,             SEC_TO_TIME(s.slot_duration_minutes * 60)         ) AS slot_end,         s.session_end,         s.max_patients,         s.slot_duration_minutes     FROM active_session s     UNION ALL     SELECT         ts.session_id,         ts.slot_end,         ADDTIME(             ts.slot_end,             SEC_TO_TIME(ts.slot_duration_minutes * 60)         ),         ts.session_end,         ts.max_patients,         ts.slot_duration_minutes     FROM time_slots ts     WHERE ts.slot_end < ts.session_end ) SELECT     ts.slot_start,     ts.slot_end,     ts.max_patients,     COUNT(mr.id) AS booked_patients,     (ts.max_patients - COUNT(mr.id)) AS remaining_patients,     CASE         WHEN (ts.max_patients - COUNT(mr.id)) > 0         THEN 'OPEN'         ELSE 'FULL'     END AS slot_status,     CASE         WHEN ts.slot_start <= CURTIME()         THEN 0         ELSE 1     END AS booking_enabled FROM time_slots ts LEFT JOIN medical_records mr        ON mr.visit_date = CURDATE()       AND\n"
//			+ "mr.isactive = 1       AND TIME(mr.created_at) >= ts.slot_start       AND TIME(mr.created_at) < ts.slot_end  GROUP BY     ts.slot_start,     ts.slot_end,     ts.max_patients  ORDER BY ts.slot_start",nativeQuery = true)
	@Query(value = " WITH RECURSIVE session_list AS (     SELECT         id,         session_start,         session_end,         slot_duration_minutes,         max_patients     FROM hospital_sessions     WHERE hospital_id = :hospital_id AND doctor_id=:doctor_id       AND appointment_mode = 'TIME'       AND is_active = 1       AND is_delete = 0 ),  time_slots AS (     SELECT         s.id AS session_id,         s.session_start AS slot_start,         ADDTIME(             s.session_start,             SEC_TO_TIME(s.slot_duration_minutes * 60)         ) AS slot_end,         s.session_end,         s.max_patients,         s.slot_duration_minutes     FROM session_list s      UNION ALL      SELECT         ts.session_id,         ts.slot_end,         ADDTIME(             ts.slot_end,             SEC_TO_TIME(ts.slot_duration_minutes * 60)         ),         ts.session_end,         ts.max_patients,         ts.slot_duration_minutes     FROM time_slots ts     WHERE ts.slot_end < ts.session_end )  SELECT     ts.session_id,     ts.slot_start,     ts.slot_end,     ts.max_patients,      COUNT(mr.id) AS booked_patients,     (ts.max_patients - COUNT(mr.id)) AS remaining_patients,      CASE         WHEN :ap_date = CURDATE()              AND ts.slot_start <= CURTIME()         THEN 'CLOSED'          WHEN (ts.max_patients - COUNT(mr.id)) > 0         THEN 'OPEN'          ELSE 'FULL'     END AS slot_status,      CASE         WHEN :ap_date = CURDATE()              AND ts.slot_start <= CURTIME()         THEN 0         ELSE 1     END AS booking_enabled  FROM time_slots ts LEFT JOIN medical_records mr        ON mr.visit_date = :ap_date       AND mr.isactive = 1\n"
			+ "  AND TIME(mr.appointment_time) >= ts.slot_start       AND TIME(mr.appointment_time) < ts.slot_end  GROUP BY     ts.session_id,     ts.slot_start,     ts.slot_end,     ts.max_patients  ORDER BY     ts.session_id,\n"
			+ "  ts.slot_start",nativeQuery = true)
	List<Map<String, Object>> getAppointmentsByHospitalTime(String ap_date,int hospital_id,int doctor_id);
	
	//comment on feb-14-2026 due to current token slot not enable for book appointments 
//	@Query(value = "WITH RECURSIVE session_list AS (     SELECT         id,         session_name,         session_start,         session_end,         slot_duration_minutes,         max_patients     FROM hospital_sessions     WHERE hospital_id = :hospital_id       AND doctor_id = :doctor_id      AND appointment_mode = 'TIME'       AND is_active = 1       AND is_delete = 0 ),  time_slots AS (     SELECT         id AS session_id,         session_name,         session_start AS slot_start,         ADDTIME(session_start, SEC_TO_TIME(slot_duration_minutes * 60)) AS slot_end,         session_end,         max_patients,         slot_duration_minutes     FROM session_list      UNION ALL      SELECT         ts.session_id,         ts.session_name,         ts.slot_end,         ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)),         ts.session_end,         ts.max_patients,         ts.slot_duration_minutes     FROM time_slots ts     WHERE ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)) <= ts.session_end ),  all_sessions AS (     SELECT         'TIME' AS appointment_type,         session_id,         session_name,         slot_start,         slot_end,         max_patients     FROM time_slots      UNION ALL      SELECT         'TOKEN' AS appointment_type,         id AS session_id,         session_name,         session_start AS slot_start,         session_end AS slot_end,         max_patients     FROM hospital_sessions     WHERE hospital_id = :hospital_id       AND doctor_id = :doctor_id       AND appointment_mode = 'TOKEN'       AND is_active = 1       AND is_delete = 0 )  SELECT     s.*,           (         SELECT COUNT(*)         FROM medical_records mr         JOIN patients p ON p.id = mr.patient_id         WHERE p.hospital_id = :hospital_id           AND mr.doctor_id = :doctor_id           AND mr.isactive = 1           AND DATE(mr.appointment_time) = :ap_date           AND TIME(mr.appointment_time) >= s.slot_start           AND TIME(mr.appointment_time) < s.slot_end     ) AS booked_patients,           (         s.max_patients -         (             SELECT COUNT(*)             FROM medical_records mr             JOIN patients p ON p.id = mr.patient_id             WHERE p.hospital_id = :hospital_id               AND mr.doctor_id = :doctor_id               AND mr.isactive = 1               AND DATE(mr.appointment_time) = :ap_date               AND TIME(mr.appointment_time) >= s.slot_start               AND TIME(mr.appointment_time) < s.slot_end         )     ) AS remaining_patients,           CASE         WHEN (:ap_date < CURDATE())           OR (:ap_date = CURDATE() AND s.slot_start <= CURTIME())             THEN 'CLOSED'          WHEN (             s.max_patients -             (                 SELECT COUNT(*)                 FROM medical_records mr                 JOIN patients p ON p.id = mr.patient_id                 WHERE p.hospital_id = :hospital_id                   AND mr.doctor_id = :doctor_id                   AND mr.isactive = 1                   AND DATE(mr.appointment_time) = :ap_date                   AND TIME(mr.appointment_time) >= s.slot_start                   AND TIME(mr.appointment_time) < s.slot_end             )         ) > 0 THEN 'OPEN'          ELSE 'FULL'     END AS status,CASE\n"
//			+ "        WHEN (:ap_date < CURDATE())\n"
//			+ "          OR (:ap_date = CURDATE() AND s.slot_start <= CURTIME())\n"
//			+ "            THEN 0\n"
//			+ "        ELSE 1\n"
//			+ "    END AS booking_enabled FROM all_sessions s ORDER BY s.slot_start",nativeQuery = true)
//	List<Map<String, Object>> getTokenTimeSessions(String ap_date,int hospital_id,int doctor_id);
	
	/*@Query(value = "WITH RECURSIVE session_list AS (     SELECT         id,         session_name,         session_start,         session_end,         slot_duration_minutes,         max_patients     FROM hospital_sessions     WHERE hospital_id = :hospital_id       AND doctor_id = :doctor_id      AND appointment_mode = 'TIME'       AND is_active = 1       AND is_delete = 0 ),  time_slots AS (     SELECT         id AS session_id,         session_name,         session_start AS slot_start,         ADDTIME(session_start, SEC_TO_TIME(slot_duration_minutes * 60)) AS slot_end,         session_end,         max_patients,         slot_duration_minutes     FROM session_list      UNION ALL      SELECT         ts.session_id,         ts.session_name,         ts.slot_end,         ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)),         ts.session_end,         ts.max_patients,         ts.slot_duration_minutes     FROM time_slots ts     WHERE ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)) <= ts.session_end ),  all_sessions AS (     SELECT         'TIME' AS appointment_type,         session_id,         session_name,         slot_start,         slot_end,         max_patients     FROM time_slots      UNION ALL      SELECT         'TOKEN' AS appointment_type,         id AS session_id,         session_name,         session_start AS slot_start,         session_end AS slot_end,         max_patients     FROM hospital_sessions     WHERE hospital_id = :hospital_id       AND doctor_id = :doctor_id       AND appointment_mode = 'TOKEN'       AND is_active = 1       AND is_delete = 0 )  SELECT     s.*,           (         SELECT COUNT(*)         FROM medical_records mr         JOIN patients p ON p.id = mr.patient_id         WHERE p.hospital_id = :hospital_id           AND mr.doctor_id = :doctor_id           AND mr.isactive = 1           AND DATE(mr.appointment_time) = :ap_date           AND TIME(mr.appointment_time) >= s.slot_start           AND TIME(mr.appointment_time) < s.slot_end     ) AS booked_patients,           (         s.max_patients -         (             SELECT COUNT(*)             FROM medical_records mr             JOIN patients p ON p.id = mr.patient_id             WHERE p.hospital_id = :hospital_id               AND mr.doctor_id = :doctor_id               AND mr.isactive = 1               AND DATE(mr.appointment_time) = :ap_date               AND TIME(mr.appointment_time) >= s.slot_start               AND TIME(mr.appointment_time) < s.slot_end         )     ) AS remaining_patients,           CASE         WHEN (:ap_date < CURDATE())           OR (:ap_date = CURDATE() AND s.slot_end <= CURTIME())             THEN 'CLOSED'          WHEN (             s.max_patients -             (                 SELECT COUNT(*)                 FROM medical_records mr                 JOIN patients p ON p.id = mr.patient_id                 WHERE p.hospital_id = :hospital_id                   AND mr.doctor_id = :doctor_id                   AND mr.isactive = 1                   AND DATE(mr.appointment_time) = :ap_date                   AND TIME(mr.appointment_time) >= s.slot_start                   AND TIME(mr.appointment_time) < s.slot_end             )         ) > 0 THEN 'OPEN'          ELSE 'FULL'     END AS status,CASE\n"
			+ "        WHEN (:ap_date < CURDATE())\n"
			+ "          OR (:ap_date = CURDATE() AND s.slot_end <= CURTIME())\n"
			+ "            THEN 0\n"
			+ "        ELSE 1\n"
			+ "    END AS booking_enabled FROM all_sessions s ORDER BY s.slot_start",nativeQuery = true)
	List<Map<String, Object>> getTokenTimeSessions(String ap_date,int hospital_id,int doctor_id);*/
	
	@Query(value = "WITH RECURSIVE session_list AS ( " +
	        "SELECT id, session_name, session_start, session_end, slot_duration_minutes, max_patients " +
	        "FROM hospital_sessions " +
	        "WHERE hospital_id = :hospital_id AND doctor_id = :doctor_id " +
	        "AND appointment_mode = 'TIME' AND is_active = 1 AND is_delete = 0 " +
	        "), " +
	        "time_slots AS ( " +
	        "SELECT id AS session_id, session_name, session_start AS slot_start, " +
	        "ADDTIME(session_start, SEC_TO_TIME(slot_duration_minutes * 60)) AS slot_end, " +
	        "session_end, max_patients, slot_duration_minutes " +
	        "FROM session_list " +
	        "UNION ALL " +
	        "SELECT ts.session_id, ts.session_name, ts.slot_end, " +
	        "ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)), " +
	        "ts.session_end, ts.max_patients, ts.slot_duration_minutes " +
	        "FROM time_slots ts " +
	        "WHERE ADDTIME(ts.slot_end, SEC_TO_TIME(ts.slot_duration_minutes * 60)) <= ts.session_end " +
	        "), " +
	        "all_sessions AS ( " +
	        "SELECT 'TIME' AS appointment_type, session_id, session_name, slot_start, slot_end, max_patients, slot_duration_minutes " +
	        "FROM time_slots " +
	        "UNION ALL " +
	        "SELECT 'TOKEN' AS appointment_type, id AS session_id, session_name, session_start AS slot_start, session_end AS slot_end, max_patients, slot_duration_minutes " +
	        "FROM hospital_sessions " +
	        "WHERE hospital_id = :hospital_id AND doctor_id = :doctor_id " +
	        "AND appointment_mode = 'TOKEN' AND is_active = 1 AND is_delete = 0 " +
	        ") " +
	        "SELECT s.*, " +
	        "(SELECT COUNT(*) FROM medical_records mr JOIN patients p ON p.id = mr.patient_id " +
	        "WHERE p.hospital_id = :hospital_id AND mr.doctor_id = :doctor_id AND mr.isactive = 1 " +
	        "AND DATE(mr.appointment_time) = :ap_date AND TIME(mr.appointment_time) >= s.slot_start AND TIME(mr.appointment_time) < s.slot_end) AS booked_patients, " +
	        "(s.max_patients - (SELECT COUNT(*) FROM medical_records mr JOIN patients p ON p.id = mr.patient_id " +
	        "WHERE p.hospital_id = :hospital_id AND mr.doctor_id = :doctor_id AND mr.isactive = 1 " +
	        "AND DATE(mr.appointment_time) = :ap_date AND TIME(mr.appointment_time) >= s.slot_start AND TIME(mr.appointment_time) < s.slot_end)) AS remaining_patients, " +
	        "CASE WHEN (:ap_date < CURDATE()) OR (:ap_date = CURDATE() AND s.slot_end <= CURTIME()) THEN 'CLOSED' " +
	        "WHEN (s.max_patients - (SELECT COUNT(*) FROM medical_records mr JOIN patients p ON p.id = mr.patient_id " +
	        "WHERE p.hospital_id = :hospital_id AND mr.doctor_id = :doctor_id AND mr.isactive = 1 " +
	        "AND DATE(mr.appointment_time) = :ap_date AND TIME(mr.appointment_time) >= s.slot_start AND TIME(mr.appointment_time) < s.slot_end)) > 0 THEN 'OPEN' " +
	        "ELSE 'FULL' END AS status, " +
	        "CASE WHEN (:ap_date < CURDATE()) OR (:ap_date = CURDATE() AND s.slot_end <= CURTIME()) THEN 0 ELSE 1 END AS booking_enabled " +
	        "FROM all_sessions s ORDER BY s.slot_start",
	        nativeQuery = true)
	List<Map<String, Object>> getTokenTimeSessions(String ap_date, int hospital_id, int doctor_id);

	@Query(value = " SELECT mr.id as mr_id,phone,emergency_contact,mr.symptoms,health_id,concat(p.first_name,' ',p.last_name) as patient_name,      p.id AS patient_id,      mr.token,      mr.appointment_time,      mr.status FROM medical_records mr  JOIN patients p ON p.id = mr.patient_id  WHERE p.hospital_id = :hospital_id   AND mr.doctor_id = :doctor_id   AND mr.visit_date = date(:appointment_date)    AND mr.isactive = 1    AND TIME(mr.appointment_time) >= :slot_start   AND TIME(mr.appointment_time) <=:slot_end ORDER BY mr.token ASC",nativeQuery = true)
	List<Map<String, Object>> getAppointedPatients(String appointment_date,int hospital_id,int doctor_id,String slot_start,String slot_end);

	@Query(value = "SELECT COUNT(*) AS conflict_count FROM hospital_sessions WHERE hospital_id = :hospital_id AND doctor_id = :doctor_id AND is_delete = 0 AND is_active=true AND id <> :session_id AND :new_session_start <= session_end AND :new_session_end >= session_start",nativeQuery = true)
	Integer getConflictCountExcludingId(@Param("hospital_id") int hospitalId,
			@Param("doctor_id") int doctorId,
			@Param("new_session_start") String newSessionStart,
			@Param("new_session_end") String newSessionEnd,
			@Param("session_id") int sessionId);
	
	//@Query(value = "SELECT mr.id as id, CONCAT(p.first_name,' ',p.last_name) as title, mr.appointment_time as start, DATE_ADD(mr.appointment_time, INTERVAL IFNULL(hs.slot_duration_minutes,15) MINUTE) as end, mr.status, mr.token, d.id as doctor_id, CONCAT(d.first_name,' ',d.last_name) as doctor_name FROM medical_records mr JOIN patients p ON p.id = mr.patient_id JOIN doctors d ON d.id = mr.doctor_id LEFT JOIN hospital_sessions hs ON hs.doctor_id = mr.doctor_id AND TIME(mr.appointment_time) BETWEEN hs.session_start AND hs.session_end WHERE p.hospital_id = :hospital_id AND DATE(mr.appointment_time) BETWEEN :start_date AND :end_date AND mr.isactive = 1 AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) ORDER BY mr.appointment_time", nativeQuery = true)
	//List<Map<String, Object>> getCalendarAppointments(@Param("hospital_id") int hospital_id,@Param("start_date") String start_date,@Param("end_date") String end_date,@Param("doctor_id") int doctor_id);
//	@Query(value = "SELECT mr.id as id, " +
//	        "CONCAT(p.first_name,' ',p.last_name) as name, " +
//	        "TIMESTAMP(mr.visit_date, mr.slot_start_time) as start, " +
//	        "TIMESTAMP(mr.visit_date, mr.slot_end_time) as end, " +
//	        "mr.status, mr.token, " +
//	        "d.id as doctor_id, " +
//	        "CONCAT(d.first_name,' ',d.last_name) as doctor_name " +
//	        "FROM medical_records mr " +
//	        "JOIN patients p ON p.id = mr.patient_id " +
//	        "JOIN doctors d ON d.id = mr.doctor_id " +
//	        "WHERE p.hospital_id = :hospital_id " +
//	        "AND mr.visit_date >= :start_date " +
//	        "AND mr.visit_date <= :end_date " +
//	        "AND mr.isactive = 1 " +
//	        "AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) " +
//	        "ORDER BY mr.appointment_time",
//	        nativeQuery = true)
//	List<Map<String, Object>> getCalendarAppointments(
//	        @Param("hospital_id") int hospital_id,
//	        @Param("start_date") String start_date,
//	        @Param("end_date") String end_date,
//	        @Param("doctor_id") int doctor_id);
//	@Query(value = "SELECT mr.id as id, CONCAT(p.first_name,' ',p.last_name) as name, TIMESTAMP(mr.visit_date, mr.slot_start_time) as start, TIMESTAMP(mr.visit_date, mr.slot_end_time) as end, mr.status, mr.token, d.id as doctor_id, CONCAT(d.first_name,' ',d.last_name) as doctor_name FROM medical_records mr JOIN patients p ON p.id = mr.patient_id JOIN doctors d ON d.id = mr.doctor_id WHERE p.hospital_id = :hospital_id AND DATE(mr.appointment_time)>=:start_date AND DATE(mr.appointment_time)<=:end_date AND mr.isactive = 1 AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) ORDER BY mr.appointment_time", nativeQuery = true)
//	List<Map<String, Object>> getCalendarAppointments(@Param("hospital_id") int hospital_id, @Param("start_date") String start_date, @Param("end_date") String end_date, @Param("doctor_id") int doctor_id);
	 
	

@Query(value = "SELECT mr.id as id, " +
	        "CONCAT(p.first_name,' ',p.last_name) as name, " +
	        "mr.visit_date as visit_date, " +
	        "mr.slot_start_time as slot_start, " +
	        "mr.slot_end_time as slot_end, " +
	        "mr.status, mr.token, " +
	        "d.id as doctor_id, " +
	        "CONCAT(d.first_name,' ',d.last_name) as doctor_name " +
	        "FROM medical_records mr " +
	        "JOIN patients p ON p.id = mr.patient_id " +
	        "JOIN doctors d ON d.id = mr.doctor_id " +
	        "WHERE p.hospital_id = :hospital_id " +
	        "AND mr.visit_date >= :start_date " +
	        "AND mr.visit_date <= :end_date " +
	        "AND mr.isactive = 1 " +
	        "AND (:doctor_id = 0 OR mr.doctor_id = :doctor_id) " +
	        "ORDER BY mr.appointment_time",
	        nativeQuery = true)
	List<Map<String, Object>> getCalendarAppointments(
	        @Param("hospital_id") int hospital_id,
	        @Param("start_date") String start_date,
	        @Param("end_date") String end_date,
	        @Param("doctor_id") int doctor_id);
}
