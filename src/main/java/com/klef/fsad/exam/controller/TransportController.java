package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    /**
     * POST /transport/insert
     * Inserts a new Transport record.
     * The request body must contain all fields including the manually assigned ID.
     *
     * Example JSON body:
     * {
     *   "id": 101,
     *   "name": "Express Cargo",
     *   "date": "2026-05-02",
     *   "status": "Active"
     * }
     */
    @PostMapping("/insert")
    public String insertTransport(@RequestBody Transport transport) {
        return transportService.insertTransport(transport);
    }

    /**
     * DELETE /transport/delete/{id}
     * Deletes a Transport record by its ID using a Path Variable.
     *
     * Example: DELETE /transport/delete/101
     */
    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id) {
        return transportService.deleteTransport(id);
    }
}
