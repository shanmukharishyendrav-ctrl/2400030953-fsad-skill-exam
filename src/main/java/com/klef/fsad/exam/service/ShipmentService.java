package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository repository;

    public Shipment addShipment(Shipment shipment) {
        // shipmentId must not be null
        if (shipment.getShipmentId() == null) {
            throw new IllegalArgumentException("Shipment ID must be provided");
        }
        return repository.save(shipment);
    }

    public Shipment updateShipment(Long id, Shipment updated) {
        Optional<Shipment> existing = repository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Shipment with id " + id + " not found");
        }
        Shipment s = existing.get();
        // update fields except id
        s.setName(updated.getName());
        s.setDate(updated.getDate());
        s.setStatus(updated.getStatus());
        s.setOrigin(updated.getOrigin());
        s.setDestination(updated.getDestination());
        return repository.save(s);
    }
}