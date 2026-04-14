package com.imgpdf.entity.repo;

import org.hibernate.query.Page;
import org.springdoc.core.converters.models.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.imgpdf.entity.PdfFile;


public interface PdfRepository extends JpaRepository<PdfFile, Long> {
	
//    Page<PdfFile> findByUser(User user, Pageable pageable);
}