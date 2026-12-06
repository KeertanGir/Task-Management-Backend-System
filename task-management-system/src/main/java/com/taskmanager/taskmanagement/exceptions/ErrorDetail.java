package com.taskmanager.taskmanagement.exceptions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ErrorDetail {

    private int code;
    private String errorDetail;
    private LocalDateTime timeStamp;

}
