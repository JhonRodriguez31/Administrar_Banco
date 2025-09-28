package com.example.msvc_cajero.controller;

import com.example.msvc_cajero.dto.CuentaDTO;
import com.example.msvc_cajero.service.ICajero;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/cajero")
@RequiredArgsConstructor
public class ControllerCajero {
    private final ICajero service;
    private final RabbitTemplate rabbitTemplate;

    @GetMapping("/cajeros")
    public List<CuentaDTO> listAll(){
        return  service.getAllCuentas();
    }
    @GetMapping("/cajeros/{id}")
    public CuentaDTO listById(@PathVariable Long id){
        return service.getCuentaById(id);
    }
    @PostMapping("/cuentas")
    public CuentaDTO saveCuenta(@RequestBody CuentaDTO cuentaDTO){
        return service.createCuenta(cuentaDTO);
    }
    @PutMapping("/depositar/{id}")
    public ResponseEntity<String> depositar(
            @PathVariable Long id,
            @RequestBody CuentaDTO cuentaBody
    ) {
        CuentaDTO resultado = service.depositar(id, cuentaBody);
        return ResponseEntity.ok("Depósito de S/." + cuentaBody.getMonto() +
                " realizado con éxito en " + cuentaBody.getLugar() +
                ". Nuevo saldo: S/." + resultado.getMonto());
    }

    @PutMapping("/retirar/{id}")
    public ResponseEntity<String> retirar(
            @PathVariable Long id,
            @RequestBody CuentaDTO cuentaBody
    ) {
        CuentaDTO resultado = service.retirar(id, cuentaBody);
        return ResponseEntity.ok("Retiro de S/." + cuentaBody.getMonto() +
                " realizado con éxito en " + cuentaBody.getLugar() +
                ". Nuevo saldo: S/." + resultado.getMonto());
    }
}
