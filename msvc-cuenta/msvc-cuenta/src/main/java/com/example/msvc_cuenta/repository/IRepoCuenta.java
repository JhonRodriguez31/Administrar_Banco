package com.example.msvc_cuenta.repository;

import com.example.msvc_cuenta.model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRepoCuenta extends JpaRepository<Cuenta,Long> {
}
