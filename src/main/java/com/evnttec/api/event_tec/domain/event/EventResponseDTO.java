package com.evnttec.api.event_tec.domain.event;

import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

public record EventResponseDTO(String title, String description, Date date, String location, MultipartFile imgUrl, String Url, Boolean remote ) {
}
