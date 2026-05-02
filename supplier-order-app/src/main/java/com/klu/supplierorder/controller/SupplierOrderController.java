package com.klu.supplierorder.controller;

import com.klu.supplierorder.entity.SupplierOrder;
import com.klu.supplierorder.service.SupplierOrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class SupplierOrderController {

    private final SupplierOrderService service;

    public SupplierOrderController(SupplierOrderService service) {
        this.service = service;
    }

    @PostMapping
    public SupplierOrder create(@RequestBody SupplierOrder order) {
        return service.save(order);
    }

    @GetMapping
    public List<SupplierOrder> getAll() {
        return service.getAll();
    }
}