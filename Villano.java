/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.alejandro;

/**
 *
 * @author Pavilion
 */
public class Villano {
    protected String nombre;
    protected String tipe;
    protected int hp;
    protected int atk;
    protected int def;
    protected int eng;
 

    public Villano(String nombre, String tipe, int hp, int atk, int def, int eng) {
        this.nombre = nombre;
        this.tipe = tipe;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.eng = eng;   
    }
    
    
    public String getNombre () {
        return nombre;
    }
    
    public String getTipe () {
        return tipe;
    }
    
    public int hp () {
        return hp;
    }
    
    public void setHp (int hp) {
        this.hp = hp;
    }
    
    public int getDef () {
        return def;
    }
    
    public void setDef (int def) {
        this.def = def;
    }
    
    public int getEng () {
        return eng;
    }
    
    public void setEng (int eng) {
        this.eng = eng;
    }
    
    public void Atacar (Guerrero enemigo) {
        int ataque = (int) (Math.random()*(200 - 170 + 1)+170);
        
        if (ataque < 0) {
            ataque = 0;
        }
        enemigo.hp -= ataque;
        System.out.println(nombre + " ataco a " + enemigo.nombre);
        System.out.println("Danio causado: " + ataque);
    }
    
    
     
    
}
