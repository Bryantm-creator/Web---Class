package com.cibertec.main;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.cibertec.controlador.RegistroController;
import com.cibertec.model.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Registro {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("T1_LP2");
        EntityManager em = emf.createEntityManager();

        RegistroController controller = new RegistroController();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== REGISTRO DE INVENTARIO ===");

        List<Producto> productos = em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
        System.out.println("\n📦 Productos disponibles:");
        for (Producto p : productos) {
            System.out.println(p.getIdProducto() + " - " + p.getNombreProducto());
        }

        System.out.print("\nIngrese el ID del producto: ");
        Long idProd = sc.nextLong();
        sc.nextLine();

        Producto producto = em.find(Producto.class, idProd);
        if (producto == null) {
            System.out.println("❌ Producto no encontrado.");
            em.close();
            emf.close();
            sc.close();
            return;
        }

        System.out.print("Ingrese el costo de ingreso: ");
        BigDecimal costo = sc.nextBigDecimal();
        sc.nextLine();

        System.out.print("Ingrese el motivo del ingreso: ");
        String motivo = sc.nextLine();

        boolean exito = controller.guardarInventario(em, producto, costo, motivo);
        if (exito) {
            System.out.println("\n✅ Inventario registrado con éxito.");
        }

        em.close();
        emf.close();
        sc.close();
    }
}
