package com.evnttec.api.event_tec.service;

import com.evnttec.api.event_tec.domain.address.Address;
import com.evnttec.api.event_tec.domain.event.Event;
import com.evnttec.api.event_tec.domain.event.EventRequestDTO;
import com.evnttec.api.event_tec.repositories.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    public Address createAddress(EventRequestDTO data, Event event) {
        Address address = new Address();
        Address.setCity(data.city());
        Address.setUf(data.state());
        Address.setEvent(data.event());

        return addressRepository.save(address);

    }
}
