package com.example.msvc_cuenta.service;

import com.example.msvc_cuenta.model.Cuenta;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ICuentaClient {

List<Cuenta> findAll();
Optional<Cuenta> findById(Long id);
Cuenta save(Cuenta cuenta);
Cuenta update(Long id,Cuenta cuenta);
Cuenta depositar(Long id, Cuenta  cuenta);
Cuenta retirar(Long id, Cuenta  cuenta);
void delete(Long id);

}