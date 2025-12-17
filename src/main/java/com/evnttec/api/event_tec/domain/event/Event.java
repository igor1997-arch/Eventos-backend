package com.evnttec.api.event_tec.domain.event;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "event")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor


public class Event {
    private UUID id;
    private String title;
    private String description;
    private Date date;
    private String city;
    private Boolean remote;
    private String imgUrl;
    private String Url;

}
