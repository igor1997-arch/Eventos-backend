package com.evnttec.api.event_tec.service;

import com.evnttec.api.event_tec.domain.coupon.Coupon;
import com.evnttec.api.event_tec.repositories.CouponRepository;
import com.evnttec.api.event_tec.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

@Service
public class CouponService {
    @Autowired
    private CouponRepository couponRepository;
    @Autowired
    private EventRepository eventRepository;

    public Coupon addCouponToEvent(UUID eventId, Coupon data) {

        Coupon coupon = new Coupon();
        coupon.setCode(data.getCode());
        coupon.setDiscount(data.getDiscount());
        coupon.setValidade(data.getValidade());

        coupon.setEvent(eventRepository.findById(eventId).get());
        return couponRepository.save(coupon);
    }
}
