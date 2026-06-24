package com.HealthCare.comm;

import java.util.ArrayList;
import java.util.List;

public class VitalLogicService {
	
	public List<ClinicalAlert> analyzeVitals(
            Integer pulse, Integer spo2, Integer respRate, 
            Double temp, Double bmi, Integer systolic, 
            Double sugarValue, String sugarType) {
        
        List<ClinicalAlert> alerts = new ArrayList<>();

        // 1. Pulse Rate Logic 
        if (pulse != null && pulse > 0) {
            if (pulse > 100) alerts.add(new ClinicalAlert("Tachycardia", "WARNING", "Check for pain/fever; order ECG","Pulse Rate- "+pulse));
            else if (pulse < 60) alerts.add(new ClinicalAlert("Bradycardia", "WARNING", "Check meds; monitor dizziness","Pulse Rate- "+pulse));
        }

        // 2. SpO2 Logic
        if (spo2 != null && spo2 > 0) {
            if (spo2 <= 90) alerts.add(new ClinicalAlert("Hypoxia", "CRITICAL", "Immediate Oxygen; ER Referral","SpO2- "+spo2));
            else if (spo2 <= 94) alerts.add(new ClinicalAlert("Low Oxygen", "WARNING", "Assess respiratory effort","SpO2- "+spo2));
        }

        // 3. Respiratory Rate
        if (respRate != null && respRate>0) {
            if (respRate > 25) alerts.add(new ClinicalAlert("Tachypnea", "CRITICAL", "Check for distress/Sepsis","Respiratory Rate- "+respRate));
            else if (respRate < 10) alerts.add(new ClinicalAlert("Bradypnea", "CRITICAL", "Neurological/Opioid assessment","Respiratory Rate- "+respRate));
        }

        // 4. Temperature (Fahrenheit)
        if (temp != null && temp > 0) {
            if (temp > 103) alerts.add(new ClinicalAlert("Hyperpyrexia", "CRITICAL", "Cold compress; Antipyretics","Temperature- "+temp));
            else if (temp > 100.4) alerts.add(new ClinicalAlert("Pyrexia (Fever)", "WARNING", "Investigate infection source","Temperature- "+temp));
        }

        // 5. Blood Pressure (Systolic)
        if (systolic != null && systolic>0) {
            if (systolic >= 180) alerts.add(new ClinicalAlert("Hypertensive Crisis", "CRITICAL", "EMERGENCY: Immediate IV meds","Blood Pressure- "+systolic));
            else if (systolic >= 140) alerts.add(new ClinicalAlert("Hypertension", "WARNING", "Counsel lifestyle; review meds","Blood Pressure- "+systolic));
        }

        // 6. Blood Sugar Logic
        if (sugarValue != null && sugarType != null && sugarValue>0) {
            if (sugarValue < 70) {
                alerts.add(new ClinicalAlert("Hypoglycemia", "CRITICAL", "Administer Glucose; Monitor vitals","Blood Sugar- "+sugarValue));
            } else if (sugarType.equalsIgnoreCase("FBS") && sugarValue > 126) {
                alerts.add(new ClinicalAlert("Hyperglycemia (F)", "WARNING", "Order HbA1c; Diabetes screening","Blood Sugar(FBS)- "+sugarValue));
            } else if (sugarValue > 200) {
                alerts.add(new ClinicalAlert("Hyperglycemia", "WARNING", "Check symptoms; adjust insulin","Blood Sugar- "+sugarValue));
            }
        }

        // 7. BMI
        if (bmi != null && bmi>0) {
            if (bmi >= 30) alerts.add(new ClinicalAlert("Obesity", "WARNING", "Refer to Dietitian; Lipid Profile","BMI- "+bmi));
            else if (bmi < 18.5) alerts.add(new ClinicalAlert("Underweight", "WARNING", "Screen for malnutrition","BMI- "+bmi));
        }

        return alerts;
    }
}
