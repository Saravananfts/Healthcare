package com.HealthCare.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.HealthCare.model.MedicalReportImages;

public interface MedicalReportImagesRepository extends JpaRepository<MedicalReportImages, Integer>{

	@Query(value = "select concat((select hostname from server_ips),image_path,file_name) as file,id,report_id from medical_report_images where report_id=:report_id order by sequence_no",nativeQuery = true)
	List<Map<String, Object>> getImages(int report_id);
	
	@Query(value =
		       "SELECT id FROM medical_report_images " +
		       "WHERE report_id = :reportId",
		       nativeQuery = true)
		List<Integer> getImageIds(@Param("reportId") Integer reportId);
	
	@Modifying
    @Transactional
	@Query(value =
	       "UPDATE medical_report_images " +
	       "SET sequence_no = :sequenceNo " +
	       "WHERE id = :id",
	       nativeQuery = true)
	void updateSequence(@Param("sequenceNo") Integer sequenceNo,
	                    @Param("id") Integer id);
	
	@Modifying
    @Transactional
	@Query(value =
	       "delete from medical_report_images " +
	       "WHERE id IN (:ids)",
	       nativeQuery = true)
	void deleteImages(@Param("ids") List<Integer> ids);
	
	
}
