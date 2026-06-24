package com.HealthCare.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="lab_order_types")
public class LabOrderTypes {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String order_type_code;
	private String order_type_name;
	private String category;
	private String description;
	private boolean tooth_required;
	private boolean shade_required;
	private boolean material_required;
	private boolean qty_required;
	private boolean impression_required;
	private boolean implant_case;
	private boolean active_flag;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrder_type_code() {
		return order_type_code;
	}
	public void setOrder_type_code(String order_type_code) {
		this.order_type_code = order_type_code;
	}
	public String getOrder_type_name() {
		return order_type_name;
	}
	public void setOrder_type_name(String order_type_name) {
		this.order_type_name = order_type_name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public boolean isTooth_required() {
		return tooth_required;
	}
	public void setTooth_required(boolean tooth_required) {
		this.tooth_required = tooth_required;
	}
	public boolean isShade_required() {
		return shade_required;
	}
	public void setShade_required(boolean shade_required) {
		this.shade_required = shade_required;
	}
	public boolean isMaterial_required() {
		return material_required;
	}
	public void setMaterial_required(boolean material_required) {
		this.material_required = material_required;
	}
	public boolean isQty_required() {
		return qty_required;
	}
	public void setQty_required(boolean qty_required) {
		this.qty_required = qty_required;
	}
	public boolean isImpression_required() {
		return impression_required;
	}
	public void setImpression_required(boolean impression_required) {
		this.impression_required = impression_required;
	}
	public boolean isImplant_case() {
		return implant_case;
	}
	public void setImplant_case(boolean implant_case) {
		this.implant_case = implant_case;
	}
	public boolean isActive_flag() {
		return active_flag;
	}
	public void setActive_flag(boolean active_flag) {
		this.active_flag = active_flag;
	}
	
	
	
}
