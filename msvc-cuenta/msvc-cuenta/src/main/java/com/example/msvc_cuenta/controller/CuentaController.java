package com.example.msvc_cuenta.controller;

import com.example.msvc_cuenta.model.Cuenta;
import com.example.msvc_cuenta.service.ICuentaClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/Cuenta")
@RequiredArgsConstructor
public class CuentaController {
    private final ICuentaClient service;

    @GetMapping
    public List<Cuenta> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cuenta> getById(@PathVariable Long id){
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public Cuenta create(@RequestBody Cuenta cuenta){
        return service.save(cuenta);
    }
    @PutMapping("/{id}")
    public Cuenta update(@PathVariable Long id,@RequestBody Cuenta cuenta){
        return service.update(id,cuenta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/depositar/{id}")
    public Cuenta depositar(
            @PathVariable Long id,
            @RequestBody Cuenta cuentaBody
    ) {
        return service.depositar(id, cuentaBody);
    }

    @PutMapping("/retirar/{id}")
    public Cuenta retirar(
            @PathVariable Long id,
            @RequestBody Cuenta cuentaBody
    ) {
        return service.retirar(id, cuentaBody);
    }

}