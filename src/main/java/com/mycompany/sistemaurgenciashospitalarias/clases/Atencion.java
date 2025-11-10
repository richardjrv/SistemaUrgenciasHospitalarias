
package com.mycompany.sistemaurgenciashospitalarias.clases;

import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoEstadoAtencion;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPrioridad;

public class Atencion {
      // atributos
    public int codigo;
    public TipoEstadoAtencion estado;
    public Seguro seguro;
    public TipoPrioridad prioridad; 
    public String observacion; 
    public String indicacion; 
    public String medicacion;
    public String motivoCancelacion;
    public double total;
    public boolean coberturaAplicada;
    public ItemAtencion[] items;
    public int contadorItems;

    // Constructor

    public Atencion(int codigo) {
        this.codigo = codigo;
        this.estado = TipoEstadoAtencion.REGISTRADA; 
        this.items = new ItemAtencion[50];
        this.contadorItems = 0;
        this.total = 0.0;
        this.coberturaAplicada = false;
    }
    
    // metodo de imprimir
    public void imprimirDetalles() {
        System.out.println("------------------------------------");
        System.out.println("CODIGO DE ATENCION: " + this.codigo);
        System.out.println("ESTADO ACTUAL: " + this.estado);
        if (this.prioridad != null) {
            System.out.println("PRIORIDAD: " + this.prioridad);
        }
        if (this.medicacion != null) {
            System.out.println("MEDICACION: " + this.medicacion);
        }
        System.out.println("TOTAL SIN COBERTURA: " + (this.total / (this.coberturaAplicada ? (1 - this.seguro.porcentajeCobertura) : 1)));
        System.out.println("TOTAL FINAL: " + this.total);
        System.out.println("COBERTURA APLICADA: " + (this.coberturaAplicada ? "SI (" + (this.seguro.porcentajeCobertura * 100) + "%)" : "NO"));
        if (this.motivoCancelacion != null) {
            System.out.println("MOTIVO CANCELACION: " + this.motivoCancelacion);
        }
    }
    // metodos
    public void cambiarEstado(TipoEstadoAtencion nuevoEstado) {
        if (nuevoEstado == TipoEstadoAtencion.ALTA_EMITIDA) {
            if (this.estado == TipoEstadoAtencion.LISTA_PARA_ALTA) {
                this.estado = nuevoEstado;
            } else {
                System.out.println("error el estado previo no es LISTA_PARA_ALTA.");
            }
        } 
        else if (nuevoEstado == TipoEstadoAtencion.CANCELADA) {
             System.out.println("error Usar cancelarAtencion y anadir motivo");
        }
        else {
            this.estado = nuevoEstado;
        } 
    }
    public boolean cancelarAtencion(String motivo) {
        if (motivo == null || motivo.length() == 0) {
            System.out.println(" anadir motivo obligatorio");
            return false;
        }
        if (this.estado == TipoEstadoAtencion.REGISTRADA || this.estado == TipoEstadoAtencion.EN_TRIAJE) {
            this.estado = TipoEstadoAtencion.CANCELADA;
            this.motivoCancelacion = motivo;
            return true;
        } else {
            System.out.println("  no se puede cancelar una atencion en estado " + this.estado);
            return false;
        }
    }

    public void ordenarMedicacion(String nuevaMedicacion) {

        if (this.estado == TipoEstadoAtencion.EN_ATENCION && this.medicacion != null) {
            System.out.println(" error " + "   no se puede cambiar dosis en EnAtencion"); 
        } else {
            this.medicacion = nuevaMedicacion;
        }
    }

    public void agregarIndicacion(String nuevaIndicacion) {
         if (this.estado == TipoEstadoAtencion.EN_ATENCION && this.indicacion != null) {
             System.out.println("  no se puede cambiar indicaciones en EnAtencion.");
         } else {
             this.indicacion = nuevaIndicacion;
         }
    }
    
    public void aplicarCobertura(Seguro seguro) {
       if (this.coberturaAplicada == true) {
        System.out.println("   La cobertura ya fue aplicada ");
        return;
    }  
    if (seguro != null) {
        this.seguro = seguro; 
        double descuento = this.total * seguro.porcentajeCobertura;
        this.total = this.total - descuento;
        this.coberturaAplicada = true;
        System.out.println("  Cobertura aplicada el total: " + this.total);
    }
    }
    
    public boolean agregarItem(ItemAtencion item) {
        if (this.estado == TipoEstadoAtencion.EN_ATENCION && item.tipoProcedimiento != null) {
            System.out.println(" no se puede anadir procedimientos en EnAtencion.");
            return false;
        }
        if (this.contadorItems < this.items.length) {
            this.items[this.contadorItems] = item;
            this.contadorItems++;
            recalcularTotal();
            return true;
        } else {
            System.out.println("  error no hay como agregar item");
            return false;
        }
    }

    public boolean eliminarItem(ItemAtencion item) {
        if (this.estado == TipoEstadoAtencion.EN_ATENCION || this.estado == TipoEstadoAtencion.LISTA_PARA_ALTA) {
            System.out.println(" no se puede eliminar items en este estado.");
            return false;
        }
        
        int indiceEncontrado = -1;
        for (int i = 0; i < this.contadorItems; i++) {
            if (this.items[i] == item) { 
                indiceEncontrado = i;
                break;
            }
        }
        if (indiceEncontrado != -1) {
            for (int i = indiceEncontrado; i < this.contadorItems - 1; i++) {
                this.items[i] = this.items[i + 1];
            }
            this.items[this.contadorItems - 1] = null;
            this.contadorItems--; 
            recalcularTotal();
            return true;
        }
        return false;
    }
    //metodo muestra el calculo total
    public void recalcularTotal() {
        double nuevoTotal = 0.0;
        for (int i = 0; i < this.contadorItems; i++) {
            nuevoTotal = nuevoTotal + this.items[i].costo;
        }
        this.total = nuevoTotal;
    }
   // metodo muestra asugnar prioridad
    public void asignarPrioridad(TipoPrioridad p) {
  if (this.estado == TipoEstadoAtencion.EN_TRIAJE) {
        this.prioridad = p;
    } else {
        System.out.println(" prioridad solo debe asignarse en EN_TRIAJE.");
    }
    }
     // metodo  muestra añadir obsservacion
    public void anadirObservacion(String obs) {
        this.observacion = obs;
    }
}
