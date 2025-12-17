package com.evnttec.api.event_tec.controller;

import com.evnttec.api.event_tec.domain.event.Event;
import com.evnttec.api.event_tec.domain.event.EventRequestDTO;
import com.evnttec.api.event_tec.domain.event.EventResponseDTO;
import com.evnttec.api.event_tec.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

import static com.sun.beans.introspect.PropertyInfo.Name.description;
import static jdk.javadoc.internal.doclets.formats.html.markup.HtmlStyles.title;

@RestController
@RequestMapping("/api/event")
public class EventController {
    @Autowired
    private EventService eventService;


    @PostMapping(consumes = "multipart/from-data")

    public ResponseEntity<Event> create(@RequestParam("title") String  title,
                                        @RequestParam(value = "description"),
                                        @RequestParam("date") Long date,
                                        @RequestParam("city")String city,
                                        @RequestParam("state")String state,
                                        @RequestParam("remote")Boolean remote,
                                        @RequestParam("eventUrl")String eventUrl,
                                        @RequestParam(value = "image", required = false)) {

        EventRequestDTO eventRequestDTO = new EventRequestDTO(String title, String description, Date date, String location, MultipartFile imgUrl, String Url, Boolean remote)
        Event newEvent = this.eventService.createEvent(eventRequestDTO);
        return ResponseEntity.ok(newEvent);
    }

    @GetMapping
    public ResponseEntity<List<EventResponseDTO>> getUpcomingEvents(@RequestParam(value = "page") int page, @RequestParam(value = "size") int size) {
        List<EventResponseDTO> eventResponseDTOS = this.eventService.getUpcomingEvents(page, size);
        return ResponseEntity.ok(eventResponseDTOS);
    }

    public ResponseEntity<List<EventResponseDTO>> filerEvents(){

    }



}



