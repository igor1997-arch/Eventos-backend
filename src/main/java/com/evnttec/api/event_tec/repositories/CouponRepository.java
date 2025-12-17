package com.evnttec.api.event_tec.repositories;

import com.evnttec.api.event_tec.domain.coupon.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CouponRepository extends JpaRepository<Coupon, UUID> {
}
