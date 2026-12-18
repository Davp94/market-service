package com.blumbit.market_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.blumbit.market_service.common.dto.FileDownload;
import com.blumbit.market_service.common.dto.FileResponseDto;
import com.blumbit.market_service.service.spec.IFileService;

import lombok.RequiredArgsConstructor;
import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final IFileService fileService;

    @PostMapping
    public ResponseEntity<FileResponseDto> upload(@RequestParam("file") MultipartFile file) {

        return ResponseEntity.status(HttpStatus.CREATED).body(fileService.upload(file));
    }

    @GetMapping
    public ResponseEntity<List<FileResponseDto>> getFiles() {
        return ResponseEntity.ok(fileService.listFiles());
    }

    @GetMapping("/download")
    public ResponseEntity<InputStreamResource> download(@RequestParam("key") String key) {
        FileDownload file = fileService.download(key);
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        return ResponseEntity.ok()
            .contentType(mediaType)
            .contentLength(file.size())
            .header(HttpHeaders.CONTENT_DISPOSITION, 
                ContentDisposition.attachment().filename(file.fileName()).build().toString())
                .body(new InputStreamResource(file.content()));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteFile(@RequestParam("key") String key) {
        fileService.delete(key);
        return ResponseEntity.noContent().build();
    }
    
    
    
}
