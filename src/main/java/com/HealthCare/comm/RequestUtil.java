package com.HealthCare.comm;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.HealthCare.model.MedicineTaper;
import com.HealthCare.model.MedicineTiming;

public class RequestUtil {
	public static String getClientIp(HttpServletRequest request) {
        String xff = request.getHeader("X-Forwarded-For");
        if (xff != null && !xff.isEmpty() && !"unknown".equalsIgnoreCase(xff)) {
            return xff.split(",")[0];
        }
        return request.getRemoteAddr();
    }
	
	public String getString(Object obj) {
	    return obj == null ? "" : obj.toString();
	}
	
	public Integer getInteger(Object obj) {
	    try {
	        return obj == null ? 0 : Integer.parseInt(obj.toString());
	    } catch (Exception e) {
	        return 0;
	    }
	}

	
	public MedicineTiming getTiming(Object obj) {
	    try { 
	        return obj == null ? null : MedicineTiming.valueOf(obj.toString());
	    } catch (Exception e) {
	        return null;
	    }
	}

	
	public MedicineTaper getTapper(Map<String, Object> taper) {
		MedicineTaper mobj=new MedicineTaper();
		try {
			
                	 int sequenceOrder = taper.get("sequence_order") != null
                             ? Integer.parseInt(taper.get("sequence_order").toString())
                             : 0;

                     String dosage = taper.get("dosage") != null 
                             ? taper.get("dosage").toString()
                             : null;

                     String frequency = taper.get("frequency") != null
                             ? taper.get("frequency").toString()
                             : null;

                     int days = taper.get("days") != null
                             ? Integer.parseInt(taper.get("days").toString())
                             : 0;

                     String timing = taper.get("timing") != null
                             ? taper.get("timing").toString()
                             : null;
                     
                     int tapper_id = taper.get("tapper_id") != null
                             ? Integer.parseInt(taper.get("tapper_id").toString())
                             : 0;
                     
                     
                     mobj.setSequence_order(sequenceOrder);
                     mobj.setDosage(dosage);
                     mobj.setFrequency(frequency);
                     mobj.setDays(days);
                     mobj.setTiming(timing);
                     mobj.setId(tapper_id);
                     
      
			
		} catch (Exception e) {
			return null;
		}
		return mobj;
	}
	
}

		
