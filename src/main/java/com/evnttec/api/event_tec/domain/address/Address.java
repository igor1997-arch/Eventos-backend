package com.evnttec.api.event_tec.domain.address;

import com.evnttec.api.event_tec.domain.event.Event;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class Address {
    private String id;
    private String city;
    private String uf;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;


}
