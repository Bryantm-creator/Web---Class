package com.cibertec.controlador;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.cibertec.model.Inventario;
import com.cibertec.model.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class RegistroController {
    public boolean guardarInventario(EntityManager em, Producto producto, BigDecimal costo, String motivo) {
        Inventario inv = new Inventario();
        inv.setProducto(producto);
        inv.setCostoIngreso(costo);
        inv.setMotivoIngreso(motivo);
        inv.setFecha(LocalDateTime.now()); 

        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(inv);
            tx.commit();
            return true; 
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("❌ Error al registrar inventario: " + e.getMessage());
            return false; 
        }
    }
}
