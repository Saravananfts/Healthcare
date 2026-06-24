package com.HealthCare.DTO;

public class LabRequestDTO {

		private int id;
	
	 	private int user_id;

	    private String lab_name;

	    private String contact_person;

	    private String phone;

	    private String email;

	    private String address;

	    private Integer turn_around_days;

	    private Double rating;

	    private String notes;
	    
	    private String status;
	    
		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public int getUser_id() {
			return user_id;
		}

		public void setUser_id(int user_id) {
			this.user_id = user_id;
		}

		public String getLab_name() {
			return lab_name;
		}

		public void setLab_name(String lab_name) {
			this.lab_name = lab_name;
		}

		public String getContact_person() {
			return contact_person;
		}

		public void setContact_person(String contact_person) {
			this.contact_person = contact_person;
		}

		public Integer getTurn_around_days() {
			return turn_around_days;
		}

		public void setTurn_around_days(Integer turn_around_days) {
			this.turn_around_days = turn_around_days;
		}

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		

		public Double getRating() {
			return rating;
		}

		public void setRating(Double rating) {
			this.rating = rating;
		}

		public String getNotes() {
			return notes;
		}

		public void setNotes(String notes) {
			this.notes = notes;
		}
		

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public LabRequestDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
	
}
