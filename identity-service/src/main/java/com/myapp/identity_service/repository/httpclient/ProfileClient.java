/*
 * ProfileClient.java
 *
 * Copyright (c) 2025 Nguyen. All rights reserved.
 * This software is the confidential and proprietary information of Nguyen.
 */

package com.myapp.identity_service.repository.httpclient;

import com.myapp.identity_service.configuration.AuthenticationRequestInterceptor;
import com.myapp.identity_service.dto.ApiResponse;
import com.myapp.identity_service.dto.request.ProfileCreationRequest;
import com.myapp.identity_service.dto.response.UserProfileResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * ProfileClient.java
 *
 * @author Nguyen
 */
@FeignClient(name = "profile-service", url = "${app.services.profile.url}",
    configuration = {AuthenticationRequestInterceptor.class})
public interface ProfileClient {
    @PostMapping(value = "/internal/users", produces = MediaType.APPLICATION_JSON_VALUE)
    ApiResponse<UserProfileResponse> createProfile(@RequestBody ProfileCreationRequest request);
}
