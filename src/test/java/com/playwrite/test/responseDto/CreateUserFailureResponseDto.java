package com.playwrite.test.responseDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateUserFailureResponseDto {
    private String code;
    private String detail;
    private String instance;
    @JsonProperty("request_id")
    private String requestId;
    private int status;
    private String title;
    private String type;
}
