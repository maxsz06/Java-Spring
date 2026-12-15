package com.maxwillian.gopark.exception;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ErrorResponse {

    private String meassage;
    private Integer status;

}
