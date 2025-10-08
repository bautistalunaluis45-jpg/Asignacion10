/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bibliotecajpa;

/**
 *
 * @author luisb
 */
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Credencial;

public class TestPersistencia {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BibliotecaPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Crear credencial con usuario asociado
            Credencial credencial = new Credencial(
                "luisbautista", 
                "claveSegura123", 
                "Luis Bautista", 
                "luis.bautista@ejemplo.com"
            );

            // Persistir credencial (usuario se guarda automáticamente por cascade)
            em.persist(credencial);

            em.getTransaction().commit();
            System.out.println("✅ Credencial y usuario guardados exitosamente.");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("❌ Error al guardar los datos:");
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
