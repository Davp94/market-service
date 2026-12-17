package com.blumbit.market_service.common.dto;

import java.time.Instant;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import software.amazon.awssdk.services.s3.model.S3Object;

@Getter
@Setter
@Builder
public class FileResponseDto {
    private String key;
    private String fileName;
    private String contentType;
    private Long size;
    private String etag;
    private Instant lastModified;

    public static FileResponseDto toFileResponse(S3Object object) {
        return FileResponseDto.builder()
            .key(object.key())
            .fileName(object.key())
            .size(object.size())
            .etag(object.eTag())
            .lastModified(object.lastModified())
            .build();
    }
}
