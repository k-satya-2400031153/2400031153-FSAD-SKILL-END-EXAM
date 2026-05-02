package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportService {

    @Autowired
    private TransportRepository transportRepository;

    /**
     * Insert a new Transport record into the database.
     * The ID is provided manually by the client — no auto-increment.
     *
     * @param transport the Transport object to persist
     * @return success or failure message
     */
    public String insertTransport(Transport transport) {
        try {
            transportRepository.save(transport);
            return "Transport Record Inserted Successfully with ID: " + transport.getId();
        } catch (Exception e) {
            return "Failed to Insert Transport Record: " + e.getMessage();
        }
    }

    /**
     * Delete a Transport record by its manually assigned ID.
     *
     * @param id the integer ID of the Transport to delete
     * @return success or failure message
     */
    public String deleteTransport(int id) {
        try {
            if (transportRepository.existsById(id)) {
                transportRepository.deleteById(id);
                return "Transport Record with ID " + id + " Deleted Successfully";
            } else {
                return "Transport Record with ID " + id + " Not Found";
            }
        } catch (Exception e) {
            return "Failed to Delete Transport Record: " + e.getMessage();
        }
    }
}
