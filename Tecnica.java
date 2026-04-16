/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.alejandro;

/**
 *
 * @author Pavilion
 */
public class Tecnica {

    private String nombre;
    private int daño;
    private int costoEnergia;

    private Tecnica(String nombre, int daño, int costoEnergia) {
        this.nombre = nombre;
        this.daño = daño;
        this.costoEnergia = costoEnergia;
    }

    // Técnicas predeterminadas
    public static Tecnica Kameha() {
        return new Tecnica("Kamehameha", 800, 400);
    }

    public static Tecnica GalickHo() {
        return new Tecnica("Galick Ho", 810, 400);
    }
    
    public static Tecnica Masenko(){
        return new Tecnica ("Masenko", 500, 300);
    
    }
    
    public static Tecnica EnergiZ (){
        return new Tecnica ("AtaqueR", 520, 400);
    }
    
    public static Tecnica AlmaS (){
        return new Tecnica ("Alma Sayan", 550, 450);
    
    }
    
    public static Tecnica AtaqueL () {
        return new Tecnica ("Ataque legendario", 900, 500);
    }
    
   
    public String getNombre() {
        return nombre;
    }

    public int getDaño() {
        return daño;
    }

    public int getCostoEnergia() {
        return costoEnergia;
    }
} 