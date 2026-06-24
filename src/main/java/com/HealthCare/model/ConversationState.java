package com.HealthCare.model;

public enum ConversationState {
	 	IDLE,                      // no active context
	    DOCTOR_SELECTED,           // doctor detected
	    PATIENT_SELECTED,          // patient detected
	    MEDICINE_SELECTED,         // medicine detected

	    AWAITING_APPOINTMENT_CONFIRMATION,
	    AWAITING_PATIENT_SELECTION,
	    AWAITING_DOCTOR_SELECTION, 

	    PROCESSING,                // executing action
	    COMPLETED                  // flow finished
}
