package com.example;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;

@Controller
public class WebController {
    private final LaplaceService laplaceService;

    public WebController(LaplaceService laplaceService) {
        this.laplaceService = laplaceService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping(value = "/process", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FileSystemResource> process(@RequestParam("file") MultipartFile file, Model model) throws IOException {
        Path output = laplaceService.process(file.getBytes(), file.getOriginalFilename());
        FileSystemResource resource = new FileSystemResource(output);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=laplace_output.png")
                .contentType(MediaType.IMAGE_PNG)
                .body(resource);
    }
}


