
package com.mycompany.sistemaurgenciashospitalarias.clases;

import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoInsumo;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoProcedimiento;


public class ItemAtencion {
    // atributos
    public int codigo;
    public String descripcion;
    public double costo;
    public TipoProcedimiento tipoProcedimiento;
    public TipoInsumo tipoInsumo; 
    public String resultados; 

    // Constructor para Procedimientos
    public ItemAtencion(int codigo, String descripcion, double costo, TipoProcedimiento tipoProcedimiento) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.costo = costo;
        this.tipoProcedimiento = tipoProcedimiento;
        this.tipoInsumo = null;
        this.resultados = null;
    }
    
    // Constructor para Insumos
    public ItemAtencion(int codigo, String descripcion, double costo, TipoInsumo tipoInsumo) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.costo = costo;
        this.tipoInsumo = tipoInsumo;
        this.tipoProcedimiento = null;
        this.resultados = null;
    }
}
