package com.example.msvc_cajero.service;

import com.example.msvc_cajero.dto.CuentaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
@FeignClient(name = "msvc-cuenta", url = "${producer.url}")
public interface ICajero {

    @GetMapping("/Cuenta")
    List<CuentaDTO> getAllCuentas();

    @GetMapping("/Cuenta/{id}")
    CuentaDTO getCuentaById(@PathVariable("id")Long id);

    @PostMapping("/Cuenta")
    CuentaDTO createCuenta(@RequestBody CuentaDTO cuentaDTO);

    @PutMapping("/Cuenta/{id}")
    CuentaDTO updateCuenta(@PathVariable("id")Long id,@RequestBody CuentaDTO cuentaDTO);

    @PutMapping("/Cuenta/depositar/{id}")
    CuentaDTO depositar(@PathVariable("id")Long id, @RequestBody CuentaDTO cuentaDTO);

    @PutMapping("/Cuenta/retirar/{id}")
    CuentaDTO retirar(@PathVariable("id")Long id, @RequestBody CuentaDTO cuentaDTO);

}
