package com.cibertec.main;

import java.io.Serializable;
import java.util.List;

import com.cibertec.controlador.ListadoController;
import com.cibertec.model.Inventario;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Listado implements Serializable {
	private static final long serialVersionUID = 1L;


    public static void main(String[] args) {

        // 1️⃣ Crear EntityManagerFactory y EntityManager
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("T1_LP2");
        EntityManager em = emf.createEntityManager();

        ListadoController controller = new ListadoController();

        try {
            List<Inventario> inventarios = controller.listarTodos(em);

            System.out.println("=== LISTADO DE INVENTARIOS ===\n");

            // 4️⃣ Mostrar cada inventario
            for (Inventario i : inventarios) {
                System.out.println("Número de inventario: " + i.getNroInventario());
                System.out.println("Fecha: " + i.getFecha());
                System.out.println("Producto: " + i.getProducto().getNombreProducto());
                System.out.println("ID Categoría: " + i.getProducto().getCategoria().getId_cate());
                System.out.println("Costo de ingreso: " + i.getCostoIngreso());
                System.out.println("-------------------------------");
            }

        } catch (Exception e) {
            System.out.println("❌ Error al listar inventarios: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }
}
