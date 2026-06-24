package com.HealthCare.DTO;

public class DetectedEntity {

	 	private String name;
	    private String type;
	    private int id;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public DetectedEntity(String name, String type, int id) {
			super();
			this.name = name;
			this.type = type;
			this.id = id;
		}
		public DetectedEntity() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	
}
