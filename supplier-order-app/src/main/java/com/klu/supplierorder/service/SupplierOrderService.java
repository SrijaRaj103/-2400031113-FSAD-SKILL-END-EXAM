package com.klu.supplierorder.service;

import com.klu.supplierorder.entity.SupplierOrder;
import com.klu.supplierorder.repository.SupplierOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierOrderService {

    private final SupplierOrderRepository repo;

    public SupplierOrderService(SupplierOrderRepository repo) {
        this.repo = repo;
    }

    public SupplierOrder save(SupplierOrder order) {
        return repo.save(order);
    }

    public List<SupplierOrder> getAll() {
        return repo.findAll();
    }
}