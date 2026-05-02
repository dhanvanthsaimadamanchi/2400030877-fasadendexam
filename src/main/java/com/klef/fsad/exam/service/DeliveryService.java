package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository repo;

    // Add Delivery
    public Delivery addDelivery(Delivery delivery) 
    {
        if (delivery.getDeliveryId() == null) 
        {
            throw new RuntimeException("Delivery ID must not be null");
        }
        return repo.save(delivery);
    }

    // Delete Delivery
    public String deleteDelivery(Integer id) 
    {
        if (repo.existsById(id)) 
        {
            repo.deleteById(id);
            return "Delivery Deleted Successfully";
        } 
        else 
        {
            return "Delivery ID Not Found";
        }
    }
}