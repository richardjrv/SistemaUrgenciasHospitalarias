
package com.mycompany.sistemaurgenciashospitalarias.clases;


public class Paciente {
    // atributoss
    public int idPaciente;
    public String nombre;
    public String apellido;
    public String ruc;
    public String direccion;
    
    // CONSTRUCTOR

    public Paciente(int idPaciente, String nombre, String apellido, String ruc, String direccion) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.ruc = ruc;
        this.direccion = direccion;
    }
   
}
