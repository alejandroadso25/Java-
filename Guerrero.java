/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.alejandro;

/**
 *
 * @author Pavilion
 */
public abstract class Guerrero {

    protected String nombre;
    protected int hp;
    protected int atk;
    protected int def;
    protected int energia;

    public Guerrero(String nombre, int hp, int atk, int def, int energia) {
        this.nombre = nombre;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.energia = energia;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHp() {
        return hp;
    }
    
    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getDef() {
        return def;
    }

    public int getEnergia() {
        return energia;
    }
 

    // Ataque normal
    public void atacar(Guerrero enemigo) {
        
        int daño = (int)(Math.random() * (100 - 50 + 1)) + 50;
        if (daño < 0) {
            daño = 0;
        }
        enemigo.hp -= daño;
        System.out.println(nombre + " ataca a " + enemigo.nombre);
        System.out.println("Danio causado: " + daño);
    }

    // Defender (cuesta 50 energía)
    public void defender() {
        if (energia >= 50) {
            int aumentoDefensa =(int)(Math.random() * (150 - 100 + 1)) + 100;
        
        def = Math.min(def + aumentoDefensa, 600);
        energia -= 50;
        System.out.println(nombre + " se defiende!");
        System.out.println("Aumento de defensa: " + aumentoDefensa);
        System.out.println("Nueva defensa: " + def);
        System.out.println("Energia restante: " + energia);
        } 
        else {
            System.out.println("No tienes energia suficiente!");
    }
}

    // Curar (cuesta 100 energía)
    public void curar() {
        if (energia >= 100) {
            int cura = 200;
            hp += cura;
            energia -= 100;
            System.out.println("Energia restante: " + energia);
            System.out.println(nombre+" Se curo: " + cura +" de vida");
        } 
        else { 
            System.out.println("No tienes energia suficiente!");
        }
    }
 
    // Ataque cuerpo a cuerpo (más fuerte)
    public void cuerpoACuerpo(Guerrero enemigo) {
        int daño = (int)(Math.random() * (400 - 350 + 1)) + 350; 
        enemigo.hp -= daño;
        System.out.println(nombre + " ataca cuerpo a cuerpo!");
        System.out.println("Danio cuerpo a cuerpo: " + daño);
    }
    
    //Sstado de personajes
    public void mostrarEstado() {
        System.out.println(nombre +" | HP: " + hp + " | ATK: " + atk + " | DEF: " + def + " | Energia: " + energia);
    }
    
    //Clase abstracta 
    public abstract void usarTecnica (Guerrero enemigo);
    
}