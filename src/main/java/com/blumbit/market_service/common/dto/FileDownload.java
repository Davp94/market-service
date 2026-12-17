package com.blumbit.market_service.common.dto;

import java.io.InputStream;

public record FileDownload(String fileName, String contentType, long size, InputStream content){

}
