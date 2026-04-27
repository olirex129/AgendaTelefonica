/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.agendatelefonica.clases;

/**
 *
 * @author olive
 */
public class Telefono {
    private int numero;
    private String tipo;
    //Los siguientes atributos se crean a partir de relaciones del diagrama 
    private Persona unaPersona;//es la relacion de la persona
    private OperadoraTelefonica unaOperadora;//es la relacion de la operadora telefonica

    public Telefono(int numero, String tipo, Persona unaPersona, OperadoraTelefonica unaOperadora) {
        this.numero = numero;
        this.tipo = tipo;
        this.unaPersona = unaPersona;
        this.unaOperadora = unaOperadora;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setUnaPersona(Persona unaPersona) {
        this.unaPersona = unaPersona;
    }

    public void setUnaOperadora(OperadoraTelefonica unaOperadora) {
        this.unaOperadora = unaOperadora;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public Persona getUnaPersona() {
        return unaPersona;
    }

    public OperadoraTelefonica getUnaOperadora() {
        return unaOperadora;
    }
    //metodo tostring()
    @Override
    public String toString(){
        
        String resultado = "Datos del telefono: \n";
        resultado += "numero de telefono: " + numero + "\n";
        resultado += "tipo de telefono: " + tipo + "\n";
        resultado += "persona " + unaPersona + "\n";
        resultado += "operadora" + unaOperadora + "\n";
        
        return resultado; 
    }

}