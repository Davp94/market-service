package com.blumbit.market_service.service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.blumbit.market_service.common.dto.FileDownload;
import com.blumbit.market_service.common.dto.FileResponseDto;
import com.blumbit.market_service.config.MinioProperties;
import com.blumbit.market_service.service.spec.IFileService;

import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.CreateBucketRequest;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.HeadBucketRequest;
import software.amazon.awssdk.services.s3.model.HeadObjectRequest;
import software.amazon.awssdk.services.s3.model.HeadObjectResponse;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

@Service
@RequiredArgsConstructor
public class FileService implements IFileService{

    private final S3Client s3Client;
    private final MinioProperties properties;

    @Override
    public FileResponseDto upload(MultipartFile file) {
        if(file == null || file.isEmpty()) {
            throw new IllegalArgumentException("El archivo no puede ser vacío");
        }
        ensureBucketExist();
        
        String key = UUID.randomUUID()+"-"+file.getOriginalFilename();
        String contentType  = file.getContentType() != null 
        ? file.getContentType() 
        : MediaType.APPLICATION_OCTET_STREAM_VALUE;

        try(InputStream inputStream = file.getInputStream()) {
            PutObjectRequest request = PutObjectRequest.builder()
            .bucket(properties.getBucket())
            .key(key)
            .contentType(contentType)
            .contentLength(file.getSize())
            .build();
            PutObjectResponse response = s3Client.putObject(
                request, 
                RequestBody.fromInputStream(inputStream, file.getSize()));
            
            return FileResponseDto.builder()
            .key(key)
            .fileName(file.getOriginalFilename())
            .contentType(contentType)
            .size(file.getSize())
            .etag(response.eTag())    
            .build();
        } catch (IOException e) {
            throw new IllegalArgumentException("No se pudo leer el archivo");
        }
    }

    @Override
    public List<FileResponseDto> listFiles() {
        ensureBucketExist();

        ListObjectsV2Request request = ListObjectsV2Request.builder().
                     bucket(properties.getBucket()).build();
        return s3Client.listObjectsV2Paginator(request).contents().stream()
        .map(FileResponseDto::toFileResponse)
        .toList();
    }

    @Override
    public FileDownload download(String key) {

        HeadObjectResponse head = s3Client.headObject(HeadObjectRequest.builder()
        .bucket(properties.getBucket())
        .key(key)
        .build());
        GetObjectRequest request = GetObjectRequest.builder()
        .bucket(properties.getBucket())
        .key(key)
        .build();
        ResponseInputStream<GetObjectResponse> stream = s3Client.getObject(request);
        return new FileDownload(key, head.contentType(), head.contentLength(), stream);
    }

    @Override
    public void delete(String key) {
        ensureBucketExist();
        s3Client.deleteObject(DeleteObjectRequest.builder()
            .bucket(properties.getBucket())
            .key(key)
            .build());
            
    }

    private void ensureBucketExist() {
        String bucket = properties.getBucket();
        try {
            s3Client.headBucket(HeadBucketRequest.builder().bucket(bucket).build());
        } catch (Exception e) {
            s3Client.createBucket(CreateBucketRequest.builder().bucket(bucket).build());
        }
    }

}
