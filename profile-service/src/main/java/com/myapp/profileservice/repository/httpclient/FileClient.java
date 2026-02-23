/*
 * FileClient.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.profileservice.repository.httpclient;

import com.myapp.profileservice.configuration.AuthenticationRequestInterceptor;
import com.myapp.profileservice.dto.ApiResponse;
import com.myapp.profileservice.dto.response.FileResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

/**
 * FileClient.java
 *
 * @author Nguyen
 */
@FeignClient(name = "file-service", url = "http://localhost:8084",
configuration = {AuthenticationRequestInterceptor.class})
public interface FileClient {
    @PostMapping(value = "/file/media/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ApiResponse<FileResponse> uploadMedia(@RequestPart("file") MultipartFile file);
}
