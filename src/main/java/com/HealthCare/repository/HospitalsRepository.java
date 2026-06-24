package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.Hospitals;

public interface HospitalsRepository extends JpaRepository<Hospitals, Integer>{
	
	Boolean existsByPhone(String phone);
	
	Boolean existsByEmail(String email);
		
	@Modifying 
    @Transactional
	@Query(value = "update hospitals set name=:name,address=:address,phone=:phone,email=:email,isactive=:isactive,organization_type_id=:organization_type_id where id=:id",nativeQuery = true)
	void updateHospitalProfile(String name,String address,String phone,String email,boolean isactive,int organization_type_id,int id);
	
	//@Query(value ="select h.id,user_id,name,address,phone,email,isactive,type_name as organization_type,ot.id as organization_type_id from hospitals as h, organization_type as ot where h.organization_type_id=ot.id",nativeQuery = true)
	//List<Map<String,Object>> getHospitals();
	
	@Query(value = "SELECT h.id, user_id, name, address, phone, email, isactive, " +
            "type_name AS organization_type, ot.id AS organization_type_id " +
            "FROM hospitals h, organization_type ot " +
            "WHERE h.organization_type_id = ot.id " +
            "ORDER BY h.id DESC",
             nativeQuery = true)
    List<Map<String,Object>> getHospitals();
	
	@Query(value ="select h.id,user_id,name,address,phone,email,isactive,type_name as organization_type,ot.id as organization_type_id from hospitals as h, organization_type as ot where h.organization_type_id=ot.id and h.id=:id",nativeQuery = true)
	List<Map<String,Object>> getHospitalsById(int id);
	
//	@Query(value = "select hospital_id,user_id,created_at,first_name,last_name,email,phone,concat('ROLE_DOCTOR') as role from doctors where hospital_id=:hospital_id union select hospital_id,user_id,created_at,first_name,last_name,email,phone,concat('ROLE_RECEPTION') as role from receptionist where hospital_id=:hospital_id order by created_at",nativeQuery = true)
//	@Query(value ="select hospital_id,d.user_id,created_at,first_name,last_name,d.email,d.phone,concat('ROLE_DOCTOR') as role from doctors as d,hospitals as h where h.id=d.hospital_id and h.user_id=:user_id union select hospital_id,r.user_id,created_at,first_name,last_name,r.email,r.phone,concat('ROLE_RECEPTION') as role from receptionist as r,hospitals as h where h.id=r.hospital_id and h.user_id=:user_id",nativeQuery = true)
//	@Query(value =
//    "SELECT n.hospital_id, n.user_id, n.first_name, n.last_name, n.email, n.phone, 'ROLE_NURSE' AS role " +
//    "FROM nurses n JOIN hospitals h ON h.id = n.hospital_id WHERE h.user_id = :user_id " +
//    "UNION ALL " +
//    "SELECT d.hospital_id, d.user_id, d.first_name, d.last_name, d.email, d.phone, 'ROLE_DOCTOR' AS role " +
//    "FROM doctors d JOIN hospitals h ON h.id = d.hospital_id WHERE h.user_id = :user_id " +
//    "UNION ALL " +
//    "SELECT r.hospital_id, r.user_id, r.first_name, r.last_name, r.email, r.phone, 'ROLE_RECEPTIONIST' AS role " +
//    "FROM receptionist r JOIN hospitals h ON h.id = r.hospital_id WHERE h.user_id = :user_id",
//    nativeQuery = true)
	
	//@Query(value = "SELECT n.hospital_id,n.user_id,n.first_name,n.last_name,n.email,n.phone,'-' AS specialization_name,'ROLE_NURSE' AS role FROM nurses n JOIN hospitals h ON h.id=n.hospital_id WHERE h.user_id=:user_id UNION ALL SELECT d.hospital_id,d.user_id,d.first_name,d.last_name,d.email,d.phone,COALESCE(sm.specialization_name,'-') AS specialization_name,'ROLE_DOCTOR' AS role FROM doctors d JOIN hospitals h ON h.id=d.hospital_id LEFT JOIN specialization_master sm ON sm.id=d.specialization_id WHERE h.user_id=:user_id UNION ALL SELECT r.hospital_id,r.user_id,r.first_name,r.last_name,r.email,r.phone,'-' AS specialization_name,'ROLE_RECEPTIONIST' AS role FROM receptionist r JOIN hospitals h ON h.id=r.hospital_id WHERE h.user_id=:user_id",nativeQuery = true)
	//List<Map<String, Object>> getStaffList(int user_id);
	
	//@Query(value="SELECT n.hospital_id,n.user_id,n.first_name,n.last_name,n.email,n.phone,'-' specialization_name,'-' qualification_name,'-' qualification_type,'ROLE_NURSE' role FROM nurses n JOIN hospitals h ON h.id=n.hospital_id WHERE h.user_id=:user_id UNION ALL SELECT d.hospital_id,d.user_id,d.first_name,d.last_name,d.email,d.phone,COALESCE(sm.specialization_name,'-') specialization_name,COALESCE(qm.qualification_name,'-') qualification_name,COALESCE(qm.qualification_type,'-') qualification_type,'ROLE_DOCTOR' role FROM doctors d JOIN hospitals h ON h.id=d.hospital_id LEFT JOIN specialization_master sm ON sm.id=d.specialization_id LEFT JOIN qualification_master qm ON qm.id=d.qualification_id WHERE h.user_id=:user_id UNION ALL SELECT r.hospital_id,r.user_id,r.first_name,r.last_name,r.email,r.phone,'-' specialization_name,'-' qualification_name,'-' qualification_type,'ROLE_RECEPTIONIST' role FROM receptionist r JOIN hospitals h ON h.id=r.hospital_id WHERE h.user_id=:user_id", nativeQuery=true)
	//List<Map<String,Object>> getStaffList(int user_id);
	/*@Query(value =
			"SELECT n.hospital_id,n.user_id,n.first_name,n.last_name,n.email,n.phone," +
			"'-' specialization_name,'-' qualification_name,'-' qualification_type," +
			"0 experience,'ROLE_NURSE' role " +
			"FROM nurses n " +
			"JOIN hospitals h ON h.id=n.hospital_id " +
			"WHERE h.user_id=:user_id " +

			"UNION ALL " +

			"SELECT d.hospital_id,d.user_id,d.first_name,d.last_name,d.email,d.phone," +
			"COALESCE(sm.specialization_name,'-') specialization_name," +
			"COALESCE(qm.qualification_name,'-') qualification_name," +
			"COALESCE(qm.qualification_type,'-') qualification_type," +
			"COALESCE(d.experience,0) experience," +
			"'ROLE_DOCTOR' role " +
			"FROM doctors d " +
			"JOIN hospitals h ON h.id=d.hospital_id " +
			"LEFT JOIN specialization_master sm ON sm.id=d.specialization_id " +
			"LEFT JOIN qualification_master qm ON qm.id=d.qualification_id " +
			"WHERE h.user_id=:user_id " +

			"UNION ALL " +

			"SELECT r.hospital_id,r.user_id,r.first_name,r.last_name,r.email,r.phone," +
			"'-' specialization_name,'-' qualification_name,'-' qualification_type," +
			"0 experience,'ROLE_RECEPTIONIST' role " +
			"FROM receptionist r " +
			"JOIN hospitals h ON h.id=r.hospital_id " +
			"WHERE h.user_id=:user_id",
			nativeQuery = true)
			List<Map<String,Object>> getStaffList(int user_id);*/
	
	@Query(value =
		    "SELECT n.id,n.hospital_id,n.user_id,n.first_name,n.last_name,n.email,n.phone," +
		    "'-' specialization_name,'-' qualification_name,'-' qualification_type," +
		    "0 experience,'ROLE_NURSE' role " +
		    "FROM nurses n " +
		    "JOIN hospitals h ON h.id=n.hospital_id " +
		    "WHERE h.user_id=:user_id " +

		    "UNION ALL " +

		    "SELECT d.id,d.hospital_id,d.user_id,d.first_name,d.last_name,d.email,d.phone," +
		    "COALESCE(sm.specialization_name,'-') specialization_name," +
		    "COALESCE(qm.qualification_name,'-') qualification_name," +
		    "COALESCE(qm.qualification_type,'-') qualification_type," +
		    "COALESCE(d.experience,0) experience," +
		    "'ROLE_DOCTOR' role " +
		    "FROM doctors d " +
		    "JOIN hospitals h ON h.id=d.hospital_id " +
		    "LEFT JOIN specialization_master sm ON sm.id=d.specialization_id " +
		    "LEFT JOIN qualification_master qm ON qm.id=d.qualification_id " +
		    "WHERE h.user_id=:user_id " +

		    "UNION ALL " +

		    "SELECT r.id,r.hospital_id,r.user_id,r.first_name,r.last_name,r.email,r.phone," +
		    "'-' specialization_name,'-' qualification_name,'-' qualification_type," +
		    "0 experience,'ROLE_RECEPTIONIST' role " +
		    "FROM receptionist r " +
		    "JOIN hospitals h ON h.id=r.hospital_id " +
		    "WHERE h.user_id=:user_id " +
		    
             "UNION ALL " +

		    "SELECT t.id,t.hospital_id,t.user_id,t.first_name,t.last_name,t.email,t.phone," +
		    "'-' specialization_name,'-' qualification_name,'-' qualification_type," +
		    "0 experience,'ROLE_TOKENOP' role " +
		    "FROM tokenist t " +
		    "JOIN hospitals h ON h.id=t.hospital_id " +
		    "WHERE h.user_id=:user_id " +

		    "ORDER BY id DESC",
		    nativeQuery = true)
		List<Map<String,Object>> getStaffList(int user_id);
	
	/*@Query(value =
		    "SELECT d.scan_center_id, d.user_id, d.first_name, d.last_name, d.email, d.phone, 'ROLE_SRAD' AS role " +
		    "FROM radiologists d JOIN scan_centers h ON h.id = d.scan_center_id WHERE h.id = :scan_center_id " +
		    "UNION ALL " +
		    "SELECT r.scan_center_id, r.user_id, r.first_name, r.last_name, r.email, r.phone, 'ROLE_RADASSIST' AS role " +
		    "FROM scan_assistants r JOIN scan_centers h ON h.id = r.scan_center_id WHERE h.id = :scan_center_id",
		    nativeQuery = true)
			List<Map<String, Object>> getCentersStaffList(int scan_center_id);*/
	
	@Query(value =
		    "SELECT d.id, d.scan_center_id, d.user_id, d.first_name, d.last_name, d.email, d.phone, 'ROLE_SRAD' AS role " +
		    "FROM radiologists d JOIN scan_centers h ON h.id = d.scan_center_id WHERE h.id = :scan_center_id " +

		    "UNION ALL " +

		    "SELECT r.id, r.scan_center_id, r.user_id, r.first_name, r.last_name, r.email, r.phone, 'ROLE_RADASSIST' AS role " +
		    "FROM scan_assistants r JOIN scan_centers h ON h.id = r.scan_center_id WHERE h.id = :scan_center_id " +

		    "ORDER BY id DESC",
		    nativeQuery = true)
		List<Map<String, Object>> getCentersStaffList(int scan_center_id);
	
	@Query(value = "select name from hospitals where user_id=:user_id",nativeQuery = true)
	String getProfileByUserId(long user_id);
	
	@Query(value = "select name from hospitals where id=:id",nativeQuery = true)
	String getProfileById(int id);
	
	@Query(value = "select id from hospitals where user_id=:user_id",nativeQuery = true)
	Integer getHospitalIdByUserId(int user_id);
	
	@Query(value = "select isactive from hospitals where user_id=:user_id",nativeQuery = true)
	Integer isHospitalActive(long user_id);

	@Query(value =
			"SELECT MIN(t.isactive) FROM ( " +
			"SELECT CASE WHEN h.isactive = 1 THEN 1 ELSE 0 END AS isactive FROM hospitals h JOIN users u ON u.id = h.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) " +
			"UNION ALL " +
			"SELECT CASE WHEN h.isactive = 1 THEN 1 ELSE 0 END AS isactive FROM doctors d JOIN hospitals h ON h.id = d.hospital_id JOIN users u ON u.id = d.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) " +
			"UNION ALL " +
			"SELECT CASE WHEN h.isactive = 1 THEN 1 ELSE 0 END AS isactive FROM nurses n JOIN hospitals h ON h.id = n.hospital_id JOIN users u ON u.id = n.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) " +
			"UNION ALL " +
			"SELECT CASE WHEN h.isactive = 1 THEN 1 ELSE 0 END AS isactive FROM receptionist r JOIN hospitals h ON h.id = r.hospital_id JOIN users u ON u.id = r.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) " +
			"UNION ALL " +
			"SELECT CASE WHEN h.isactive = 1 THEN 1 ELSE 0 END AS isactive FROM tokenist t JOIN hospitals h ON h.id = t.hospital_id JOIN users u ON u.id = t.user_id WHERE (LOWER(u.username) = LOWER(:username) OR LOWER(u.email) = LOWER(:username)) " +
			") t",
			nativeQuery = true)
	Integer findHospitalActiveFlagByUsername(@Param("username") String username);

	@Query(value =
		    "SELECT user_id FROM hospitals WHERE id=:hospital_id " +
		    "UNION " +
		    "SELECT user_id FROM doctors WHERE hospital_id=:hospital_id " +
		    "UNION " +
		    "SELECT user_id FROM nurses WHERE hospital_id=:hospital_id " +
		    "UNION " +
		    "SELECT user_id FROM receptionist WHERE hospital_id=:hospital_id " +
		    "UNION " +
		    "SELECT user_id FROM tokenist WHERE hospital_id=:hospital_id",
		    nativeQuery = true)
	List<Integer> getUserIdsByHospitalId(int hospital_id);
	
}
