package com.imgpdf.Controller;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.imgpdf.entity.PdfFile;
import com.imgpdf.entity.User;
import com.imgpdf.entity.repo.PdfRepository;
import com.imgpdf.entity.repo.UserRepository;
import com.imgpdf.service.PdfService;


import jakarta.annotation.Resource;
import jakarta.persistence.criteria.Path;

@Controller
public class FileController {
	
	 @Autowired
	    private PdfService pdfService;

	    @Autowired
	    private PdfRepository repo;

	    @Autowired
	    private UserRepository userRepo;

	    @Autowired
	    private PasswordEncoder encoder;
	    
	  


	    // HOME
	    @GetMapping("/")
	    public String home() {
	        return "index";
	    }

	    // LOGIN
	    @GetMapping("/login")
	    public String login() {
	        return "login";
	    }

	    // REGISTER PAGE
	    @GetMapping("/register")
	    public String registerPage() {
	        return "register";
	    }

	    // REGISTER
	    @PostMapping("/register")
	    public String register(User user) {
	        user.setPassword(encoder.encode(user.getPassword()));
	        userRepo.save(user);
	        return "redirect:/login";
	    }

	    // UPLOAD
	    @PostMapping("/upload")
	    public String upload(@RequestParam("files") List<MultipartFile> files,
	                         Model model) throws Exception {

	        String fileName = pdfService.convertImagesToPdf(files);

	        PdfFile pdf = new PdfFile();
	        pdf.setFileName(fileName);
	        pdf.setFilePath("/uploads/" + fileName);
	        pdf.setCreatedAt(LocalDateTime.now());

	        repo.save(pdf);

	        model.addAttribute("filePath", "/uploads/" + fileName);

	        return "result";
	    }

	    // HISTORY
	    @GetMapping("/history")
	    public String history(Model model) {
	        model.addAttribute("files", repo.findAll());
	        return "history";
	    }
	    
	   
	}