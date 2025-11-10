
package com.mycompany.sistemaurgenciashospitalarias.clases;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPago;

public class Factura {
    // atribut
    public int codigo;
    public double valorTotal;
    public String rucCliente;
    public TipoPago tipoPago;
     // constructor
    public Factura(int codigo, Atencion atencion, TipoPago tipoPago) {
        this.codigo = codigo;
        this.valorTotal = atencion.total;
        this.tipoPago = tipoPago;
    }
    // metodo emitir o imprimir
    public void emitirComprobante() {
        System.out.println("factura Nro " + this.codigo + " ruc " + this.rucCliente);
        System.out.println("total: " + this.valorTotal + " pago: " + this.tipoPago);
    }
}