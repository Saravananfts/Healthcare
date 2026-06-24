package com.HealthCare.comm;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateRangeUtil {

	 private static final DateTimeFormatter FORMATTER =
	            DateTimeFormatter.ofPattern("yyyy-MM-dd");

		    public static String[] getDateRange(String filterRange) {
		    	
		        LocalDate today = LocalDate.now();
		        LocalDate fromDate;
		        LocalDate toDate = today;

		        if ("TODAY".equalsIgnoreCase(filterRange)) {
		            fromDate = today;

		        } else if ("WEEKLY".equalsIgnoreCase(filterRange)) {
		            fromDate = today.minusDays(6);   // last 7 days

		        } else if ("BIWEEKLY".equalsIgnoreCase(filterRange)) {
		            fromDate = today.minusDays(13);  // last 14 days

		        } else if ("MONTHLY".equalsIgnoreCase(filterRange)) {
//		            fromDate = today.withDayOfMonth(1); // current month
		        	fromDate=today.minusDays(29);

		        } else {
		        	if(filterRange.contains("-")) { 
		        		return new String[] {
		        				filterRange,filterRange
		        		};
		        	}else {
			            throw new IllegalArgumentException("Invalid filterType: " + filterRange);
		        	}
		        }

		        return new String[]{
		            fromDate.format(FORMATTER),
		            toDate.format(FORMATTER)
		        };
    }
}
