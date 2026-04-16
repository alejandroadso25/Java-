/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.alejandro;
 
/**
 *
 * @author Pavilion
 */
public class Sayayin extends Guerrero {

    private Tecnica tecnica;

    public Sayayin(String nombre, int hp, int atk, int def, int energia) {
        super(nombre, hp, atk, def, energia);

        // Técnica predeterminada según el nombre
        if (nombre.equalsIgnoreCase("Goku")) {
            tecnica = Tecnica.Kameha();
        } 
        else if (nombre.equalsIgnoreCase("Vegeta")) {
            tecnica = Tecnica.GalickHo();
        }
        else if (nombre.equalsIgnoreCase("Kid Gohan")) {
            tecnica = Tecnica.Masenko();
        }
        else if (nombre.equalsIgnoreCase("Raditz")) {
            tecnica = Tecnica.EnergiZ();
        }
        else if (nombre.equalsIgnoreCase("Nappa")) {
            tecnica = Tecnica.AlmaS();
        }
        else if (nombre.equalsIgnoreCase("Broly")) {
            tecnica = Tecnica.AtaqueL();
        }
    }
    
    public void usarTecnica(Guerrero enemigo) {
        
        if (nombre.equals("Broly")) {
            ataqueLegendario(enemigo);
            return;
        }

        if (energia >= tecnica.getCostoEnergia()) {
            int daño = tecnica.getDaño() - enemigo.getDef();
            if (daño < 1) {
                daño = 1;
            }
            enemigo.setHp(enemigo.getHp() - daño);
            energia -= tecnica.getCostoEnergia();

            System.out.println(nombre + " usa " + tecnica.getNombre());
            System.out.println("Danio causado: " + daño);
            System.out.println("Energia restante: " + energia);
        } 
        else {
            System.out.println("Sin energia!! Ataque cuerpo a cuerpo...");
            cuerpoACuerpo(enemigo);
        }
    }
    
    public void ataqueLegendario (Guerrero enemigo){
        if (energia >= tecnica.getCostoEnergia()) {
            int atac = (tecnica.getDaño()+150)- enemigo.getDef();
            if (atac < 0){
                atac = 1;
            }
            enemigo.setHp(enemigo.getHp()- atac);
            energia -= tecnica.getCostoEnergia();
            System.out.println(nombre + " usa ataque Legendario!!! " + tecnica.getNombre());
            System.out.println("Danio causado: " + atac);
            System.out.println("Energia restante: " + energia);
        }
        else {
            System.out.println("Broly se ha quedado sin energia, golpea sin piedad!!!");
            cuerpoACuerpo(enemigo);
        }
    }
}