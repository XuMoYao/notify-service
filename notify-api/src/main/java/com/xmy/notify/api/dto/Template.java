package com.xmy.notify.api.dto;

import lombok.Data;

import java.util.Map;

@Data
public class Template {
    private String templateId;

    private Map<String, String> templateData;
}
