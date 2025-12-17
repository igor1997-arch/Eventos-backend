package com.evnttec.api.event_tec.service;

import com.evnttec.api.event_tec.domain.event.Event;
import com.evnttec.api.event_tec.domain.event.EventRequestDTO;
import com.evnttec.api.event_tec.domain.event.EventResponseDTO;
import com.evnttec.api.event_tec.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service

public class EventService {

    @Autowired
    private S3Client s3Client;

    @Autowired
    private EventRepository eventRepository;
    public Event createEvent(EventRequestDTO data) {
        String imgUrl = null;

        if(data.imgUrl() != null){
            this.uploadImag(data.imgUrl());
        }

        Event event = new Event();
        event.setTitle(data.title());
        event.setDescription(data.description());
        event.setDate(data.date());
        event.setUrl(data.Url());
        event.setImgUrl(imgUrl);

        eventRepository.save(event);




        return event;
    }

    private String uploadImag(MultipartFile multipartFile){
        String imgName = UUID.randomUUID().toString() + multipartFile.getOriginalFilename();

        try{
            File file = this.convertMultipartFileToFile(multipartFile);
            S3Client.putObject(bucketName, filename, file);
            file.delete();
            return S3Client.getUrl(bucketname, filename).toString();
        }catch (Exception e){
            return "";
        }
    }
    public List<EventResponseDTO> getEvents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Event> eventsPage = this.eventRepository.findAll(pageable);
        return eventsPage.map(event -> new EventResponseDTO(event.getId(), event.getDescription(), event.getDate(), event.getCity(), event.getUrl(), event.getUrl()));
    }
    public List<EventResponseDTO> getUpcomingEvents(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Event> eventsPage = this.eventRepository.findUpcomingEvents(new Date(), pageable());
        return eventsPage.map(event -> new EventResponseDTO(event.getId(), event.getDescription(), event.getDate(), event.getCity(), event.getUrl(), event.getUrl()));
    }


    private File convertMultipartFileToFile(MultipartFile multipartFile) throws IOException {
        File convFile = new File(Objects.requireNonNull(multipartFile.getOriginalFilename()));
        FileOutputStream fos = new FileOutputStream(convFile);
        fos.write(multipartFile.getBytes());
        fos.close();
        return convFile;
    }
}
