package com.hrushikesh.email_delivery_service_v2.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailDTO {
    private String to;
    private String from;
    private String subject;
    private String body;
}
