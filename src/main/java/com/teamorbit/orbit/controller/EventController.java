package com.teamorbit.orbit.controller;

import com.teamorbit.orbit.dto.request.EventRequest;
import com.teamorbit.orbit.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

// Browse/search/filter (slide 4), create/edit/delete events
@Controller
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public String list(@RequestParam(required = false) String city,
                        @RequestParam(required = false) Long categoryId,
                        @RequestParam(required = false) String date,
                        @RequestParam(required = false) String q,
                        Model model) {
        // TODO: call eventService.search / filter depending on which params are present
        return "events/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getById(id));
        return "events/detail";
    }

    @GetMapping("/new")
    public String createForm() {
        return "events/form";
    }

    @PostMapping
    public String create(@Validated EventRequest request) {
        // TODO: organizerId from authenticated principal
        return "redirect:/events";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getById(id));
        return "events/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Validated EventRequest request) {
        return "redirect:/events/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        return "redirect:/events";
    }
}
