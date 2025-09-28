package com.example.msvc_cuenta.service;

import com.example.msvc_cuenta.model.Cuenta;
import com.example.msvc_cuenta.repository.IRepoCuenta;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CuentaService implements ICuentaClient {

    private final IRepoCuenta repository;
    private final RabbitTemplate rabbitTemplate;


    @Transactional(readOnly = true)
    @Override
    public List<Cuenta> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Cuenta> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Cuenta save(Cuenta cuenta) {
        return repository.save(cuenta);
    }


    @Override
    public Cuenta update(Long id, Cuenta cuenta) {
        Optional<Cuenta> existingCuenta = repository.findById(id);
        if (existingCuenta.isPresent()) {
            Cuenta c = existingCuenta.get();

            c.setLugar(cuenta.getLugar());
            c.setMonto(cuenta.getMonto());

            return repository.save(c);
        } else {

            throw new RuntimeException("Cuenta no encontrada con id: " + id);
        }
    }

    @Override
    public Cuenta depositar(Long id, Cuenta cuentaBody) {
        Cuenta cuentaDB = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuentaDB.setMonto(cuentaDB.getMonto().add(cuentaBody.getMonto()));
        Cuenta resultado = repository.save(cuentaDB);

        // Enviar mensaje asíncrono
        String mensaje = "Depósito de S/." + cuentaBody.getMonto() +
                " realizado con éxito en " + cuentaBody.getLugar() +
                ". Nuevo saldo: S/." + resultado.getMonto();

        rabbitTemplate.convertAndSend("TEST.EXCHANGE", "key-sms", mensaje);

        return resultado;
    }

    @Override
    public Cuenta retirar(Long id, Cuenta cuentaBody) {
        Cuenta cuentaDB = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        if (cuentaDB.getMonto().compareTo(cuentaBody.getMonto()) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        cuentaDB.setMonto(cuentaDB.getMonto().subtract(cuentaBody.getMonto()));
        Cuenta resultado = repository.save(cuentaDB);

        // Enviar mensaje asíncrono
        String mensaje = "Retiro de S/." + cuentaBody.getMonto() +
                " realizado con éxito en " + cuentaBody.getLugar() +
                ". Nuevo saldo: S/." + resultado.getMonto();

        rabbitTemplate.convertAndSend("TEST.EXCHANGE", "key-sms", mensaje);

        return resultado;
    }

    @Override
    public void delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Cuenta no encontrada con id: " + id);
        }
    }
}