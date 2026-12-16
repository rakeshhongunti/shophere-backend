package com.shophere.common.exception;

import java.time.Instant;
import java.util.Map;

public record ApiError(

        Instant timeStamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> validationErrors

        )
{
}
