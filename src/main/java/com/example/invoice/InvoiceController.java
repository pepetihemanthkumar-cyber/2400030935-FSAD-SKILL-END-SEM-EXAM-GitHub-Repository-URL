package com.example.invoice;

import java.util.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

    @Autowired
    InvoiceRepository repo;

    @PostMapping("/add")
    public Invoice add(@RequestBody Invoice i){
        return repo.save(i);
    }

    @GetMapping("/all")
    public List<Invoice> get(){
        return repo.findAll();
    }
}
