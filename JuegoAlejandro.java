/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
  */
package juego.alejandro;

/**
 *
 * @author Pavilion
 */
import java.util.Scanner;

public class JuegoAlejandro {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Sayayin goku = new Sayayin("Goku", 1500, 450, 300, 720);
        Sayayin vegeta = new Sayayin("Vegeta", 1500, 430, 320, 700);
        Sayayin kidgohan = new Sayayin ("Kid Gohan", 1200, 300, 250, 400);
        Sayayin raditz = new Sayayin ("Raditz", 1400, 400, 350, 500);
        Sayayin nappa = new Sayayin ("Nappa", 1450, 390, 360, 510);
        Sayayin broly = new Sayayin ("Broly", 1550, 500, 350, 800);

        System.out.println("Jugador 1 elige tu personaje: ");
        System.out.println("1. Goku");
        System.out.println("2. Vegeta");
        System.out.println("3. Kid Gohan");
        System.out.println("4. Raditz");
        System.out.println("5. Nappa");
        System.out.println("6. Broly");
        
        System.out.print("Opcion: ");

        int turno1 = sc.nextInt();
        Guerrero jugador1 = null;
        
        
        switch (turno1){
            case 1:
                jugador1 = goku;
                break;
            
            case 2:
                jugador1 = vegeta;
                break;
                
            case 3:
                jugador1 = kidgohan;
                break;
                
            case 4: 
                jugador1 = raditz;
                break;
                
            case 5: 
                jugador1 = nappa;
                break;
                
            case 6:
                jugador1 = broly;
                break;
            
            default:
                System.out.println("Accion invalida");
                
        }
        
        System.out.println("");
        System.out.println("Jugador 2 elige tu personaje: ");
        System.out.println("1. Goku");
        System.out.println("2. Vegeta");
        System.out.println("3. Kid Gohan");
        System.out.println("4. Raditz");
        System.out.println("5. Nappa");
        System.out.println("6. Broly");
        
        System.out.print("Opcion: ");
        
        int turno2 = sc.nextInt();
        Guerrero jugador2 = null;
        
        switch (turno2) {
            case 1:
                jugador2 = goku;
                break;
                
            case 2:
                jugador2 = vegeta;
                break;
                
            case 3:
                jugador2 = kidgohan;
                break;
                
            case 4:
                jugador2 = raditz;
                break;
                
            case 5:
                jugador2 = nappa;
                break;
                
            case 6:
                jugador2 = broly;
                break;
                
            default:
                System.out.println("Accion invalida");
        } 
        
        if (jugador1 == null || jugador2 == null) {
            System.out.println("Seleccion invalida, reinicia el juego");
            return;
        }
        

        while (jugador1.getHp() > 0 && jugador2.getHp() > 0) {

            System.out.println("");
            System.out.println("Jugador 1 selecciona la accion a realizar: ");
            System.out.println("1. Ataque normal");
            System.out.println("2. Tecnica especial");
            System.out.println("3. Defenderse");
            System.out.println("4. Curarse");
            System.out.print("Opcion: ");
            
            int accion1 = sc.nextInt();
            
            // Si no hay energia se activa el ataque cuerpo a cuerpo obligatorio
            if (jugador1.getEnergia() <= 0) {
                System.out.println("Sin energia!!! Ataque cuerpo a cuerpo obligatorio...");
                jugador1.cuerpoACuerpo(jugador2);
                
            } 
            else {
                switch (accion1) {
                    case 1:
                        jugador1.atacar(jugador2);
                        break;
                    case 2:
                        jugador1.usarTecnica(jugador2);
                        break;
                    case 3:
                        jugador1.defender();
                        break;
                    case 4:
                        jugador1.curar();
                        break;
                    default:
                        System.out.println("Opcion invalida");
                }
                if (jugador2.getHp() <= 0) {
                    break;
                }
                
                System.out.println("");
                System.out.println("Jugador 2 elige la accion a realizar: ");
                System.out.println("1. Ataque normal");
                System.out.println("2. Tecnica especial");
                System.out.println("3. Defenderse");
                System.out.println("4. Curarse");
                System.out.print("Opcion: ");
                
                int accion2 = sc.nextInt();
                if (jugador2.getEnergia() <= 0) {
                    System.out.println("Sin energia!!! Araque cuerpo a cuerpo obligatorio...");
                    jugador2.cuerpoACuerpo(jugador1);
                }
                else {
                    switch (accion2) {
                    case 1:
                        jugador2.atacar(jugador1);
                        break;
                    
                    case 2:
                        jugador2.usarTecnica(jugador1);
                        break;
                    
                    case 3:
                        jugador2.defender();
                        break;
                    
                    case 4:
                        jugador2.curar();
                        break;
                    
                    default:
                        System.out.println("Accion invalida");
                    }
                }
            }
            System.out.println("");
            System.out.println("Estado actual:");
            jugador1.mostrarEstado();
            jugador2.mostrarEstado();
        }
        
      if (jugador1.getHp() > 0) {
            System.out.println("El jugador ganador es: " +jugador1.getNombre());
            }
        else {
            System.out.println("El jugador ganador es: "+jugador2.getNombre());
        }
    }
}