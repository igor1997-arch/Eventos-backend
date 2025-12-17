package com.evnttec.api.event_tec.domain.coupon;

import java.util.Date;

public record CouponRequestDTO(String code, Integer discount, Date validade) {
}
