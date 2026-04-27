/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;
import java.util.Date;
import ec.edu.ups.agendatelefonica.clases.OperadoraTelefonica;
import ec.edu.ups.agendatelefonica.clases.Persona;
import ec.edu.ups.agendatelefonica.clases.Telefono;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
/**
 *
 * @author olive
 */
public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Date fechaDeNacimientoUno = new Date(2000,0,15);
        //creo un objeto persona
        Persona personaUno = new Persona("010102","Pedrito Perez",fechaDeNacimientoUno);
        //creo un objeto operadora
        OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1,"claro");
        //creo un objeto telefono que contiene el objeto persona y el objeto operadora
        Telefono telefonoUno = new Telefono(99539543,"movil",personaUno,operadoraUno);
        
        System.out.println("Datos del telefono uno " + telefonoUno.toString());
        
        // Listas de Listas en Java
        // operadora
        int menu = 0;
        while(menu!=4){
            System.out.println("Menu\n" + "1.Registrar contactos datos personales \n" + "2.Registrar operadoras \n" + "3.Registrar telefonos (sin funcionar) \n" + "4.Salir");
            System.out.println("Ingrese lo que quiere hacer: ");
            menu = entrada.nextInt();
            String continuar = "N";
            if(menu==1){
                //persona-contacto
                ArrayList<Persona> personas = new ArrayList();
        continuar = "N";
        do{
            System.out.println("Ingresa el numero de cedula del contacto: ");
            String cedula = entrada.next();
            System.out.println("Ingresa el nombre del contacto: ");
            String nombre = entrada.next();//no usar nextline
            System.out.println("Ingresa la fecha de nacimiento del contacto: ");
            System.out.println("año: ");
            int año = (entrada.nextInt()-1900);
            System.out.println("mes: ");
            int mes = (entrada.nextInt()-1);
            System.out.println("dia: ");
            int dia = entrada.nextInt();
            Date fechaDeNacimiento = new Date(año,mes,dia);
            
            Persona persona = new Persona();
            persona.setCedula(cedula);
            persona.setNombre(nombre);
            persona.setFechaNacimiento(fechaDeNacimiento); 
            personas.add(persona);
            
            
            
            
            System.out.println("Desea ingreasar otro contacto? (S/N)");
            continuar = entrada.next();
        } while(continuar.equalsIgnoreCase("S"));
        for(Persona personita : personas){
            
            System.out.println(personita);
        }
            }
            else if(menu==2){
                
        //operadora    
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
        
        continuar = "N";
        do{
            System.out.println("Ingresa el codigo de la operadora: ");
            int codigo = entrada.nextInt();
            System.out.println("Ingresa el nonmbre de la operadora: ");
            
            String nombre = entrada.next();//no usar nextline
            
            OperadoraTelefonica operadora = new OperadoraTelefonica();
            operadora.setCodigo(codigo);
            operadora.setNombre(nombre);
            operadoras.add(operadora);
            
            
            
            
            System.out.println("Desea ingreasar otra operadora? (S/N)");
            continuar = entrada.next();
        } while(continuar.equalsIgnoreCase("S"));//equalsIngoreCase es para comparar un objeto 
                                                 //el String es un objeto no se pueden comparar con =
        for(OperadoraTelefonica operadorita : operadoras){
            //Es para guardar en la operadorita
            System.out.println(operadorita);
        }
            }
       
        }
        /*
        Menu
        1. Registrar contactos datos personales (implementar)
        2. Registrar operadoras (implementar)
        3. Registrar telefonos (no implementar)
        4. Salir
        
        Subir a GitHub (enlace publicado en Teams)
        */
        
        
        
        /*
        System.out.println("Informacion de la persona");
        System.out.println("Cedula: " + telefonoUno.getUnaPersona().getCedula());
        System.out.println("Nombre: " + telefonoUno.getUnaPersona().getNombre());
        System.out.println("Fecha nacimiento: " + telefonoUno.getUnaPersona().getFechaNacimiento());
        System.out.println("Edad: " + telefonoUno.getUnaPersona().calcularEdad(fechaDeNacimientoUno));
        
        System.out.println("Numero de telefono : " + telefonoUno.getNumero());
        System.out.println("Tipo: " + telefonoUno.getTipo());
        
        System.out.println("Informacion de la operadora");
        System.out.println("Codigo: " + telefonoUno.getUnaOperadora().getCodigo());
        System.out.println("Nombre de la operadora contratada: " + telefonoUno.getUnaOperadora().getNombre());
        
        //por alguna razon en fecha de nacimiento esta todo mal y su edad tambien
*/
    }
        
}
   


