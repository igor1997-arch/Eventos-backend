package com.evnttec.api.event_tec.domain.coupon;

import com.evnttec.api.event_tec.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "coupon")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Coupon {
    private String id;
    private String code;
    private Integer discount;
    private Date validade;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

}
