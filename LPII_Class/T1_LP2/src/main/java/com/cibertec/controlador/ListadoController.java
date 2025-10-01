package com.cibertec.controlador;

import java.util.List;

import com.cibertec.model.Inventario;

import jakarta.persistence.EntityManager;

public class ListadoController {
	public List<Inventario> listarTodos(EntityManager em) {
        return em.createQuery("SELECT i FROM Inventario i", Inventario.class)
                 .getResultList();
}
}