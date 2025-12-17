package com.evnttec.api.event_tec.controller;

import com.evnttec.api.event_tec.domain.coupon.Coupon;
import com.evnttec.api.event_tec.domain.coupon.CouponRequestDTO;
import com.evnttec.api.event_tec.repositories.CouponRepository;
import com.evnttec.api.event_tec.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/coupon/api")
public class CouponController {
    @Autowired
    private CouponRepository couponRepository;
    @Autowired
    private CouponService couponService;
    @PostMapping
    public ResponseEntity<Coupon> addCouponToEvent(@PathVariable UUID eventID,  @RequestBody CouponRequestDTO data) {
        Coupon coupons = couponService.addCouponToEvent(eventID, data);
        return ResponseEntity.ok().body(coupons);

    }
}
