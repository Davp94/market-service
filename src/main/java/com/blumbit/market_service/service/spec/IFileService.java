package com.blumbit.market_service.service.spec;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.blumbit.market_service.common.dto.FileDownload;
import com.blumbit.market_service.common.dto.FileResponseDto;

public interface IFileService {

    FileResponseDto upload(MultipartFile file);

    List<FileResponseDto> listFiles();

    FileDownload download(String key);

    void delete (String key);
}
