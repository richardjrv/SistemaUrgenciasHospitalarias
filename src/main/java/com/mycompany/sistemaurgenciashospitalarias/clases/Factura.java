
package com.mycompany.sistemaurgenciashospitalarias.clases;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPago;

public class Factura {
    public int codigo;
    public double valorTotal;
    public String rucCliente;
    public TipoPago tipoPago;

    public Factura(int codigo, Atencion atencion, TipoPago tipoPago) {
        this.codigo = codigo;
        this.valorTotal = atencion.total;
        this.tipoPago = tipoPago;
    }

    public void emitirComprobante() {
        System.out.println("Factura Nro " + this.codigo + " ruc " + this.rucCliente);
        System.out.println("Total: " + this.valorTotal + " pago: " + this.tipoPago);
    }
}