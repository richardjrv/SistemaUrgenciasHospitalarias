
package com.mycompany.sistemaurgenciashospitalarias;

import com.mycompany.sistemaurgenciashospitalarias.clases.Atencion;
import com.mycompany.sistemaurgenciashospitalarias.clases.Factura;
import com.mycompany.sistemaurgenciashospitalarias.clases.ItemAtencion;
import com.mycompany.sistemaurgenciashospitalarias.clases.Paciente;
import com.mycompany.sistemaurgenciashospitalarias.clases.Seguro;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoEstadoAtencion;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPago;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPrioridad;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoProcedimiento;



public class SistemaUrgenciasHospitalarias {

    public static void main(String[] args) {   
         System.out.println(" HOLA");
    System.out.println(" Escenario 1: Paciente Uno Paulo");
    
    // Objetos para el Paciente Uno
    Paciente pacienteUno = new Paciente(1, "Paulo", "Garcia", "123456789", "Av. Siempre Viva 123");
    Seguro seguroUno = new Seguro(0.70);
    Atencion atencionUno = new Atencion(101);
    System.out.println("Paciente " + pacienteUno.nombre + " REGISTRADO. Estado: " + atencionUno.estado);
    
    // Triaje
    atencionUno.cambiarEstado(TipoEstadoAtencion.EN_TRIAJE);
    atencionUno.asignarPrioridad(TipoPrioridad.ROJO);
    atencionUno.anadirObservacion("dolor irradiado, sudoracion");
    System.out.println("Triaje finalizado. Prioridad: " + atencionUno.prioridad);
    
    // Procedimientos (Items Uno y Dos) - ANTES de cambiar a EN_ATENCION
    ItemAtencion itemUnoECG = new ItemAtencion(501, "ECG", 50.0, TipoProcedimiento.ECG);
    ItemAtencion itemDosEnzimas = new ItemAtencion(502, "Enzimas Cardiacas", 80.0, TipoProcedimiento.LABORATORIO);
    
    atencionUno.agregarItem(itemUnoECG);
    atencionUno.agregarItem(itemDosEnzimas);
    System.out.println("Procedimientos solicitados. Total actual: " + atencionUno.total); 
    
    // AHORA SÍ cambiar a EN_ATENCION
    atencionUno.cambiarEstado(TipoEstadoAtencion.EN_ATENCION);
    
    // Indicación y Medicación
    atencionUno.agregarIndicacion("alergia a penicilina");
    atencionUno.ordenarMedicacion("Morfina 2mg IV");
    
    System.out.println("Probando Regla 3 (no cambiar dosis):");
    atencionUno.ordenarMedicacion("Aspirina 300mg");
    
    // Fin de la atención
    itemUnoECG.resultados = "Ritmo sinusal, sin elevacion ST.";
    itemDosEnzimas.resultados = "Troponinas elevadas.";
    atencionUno.cambiarEstado(TipoEstadoAtencion.LISTA_PARA_ALTA);
    System.out.println("Atencion lista para alta.");
    
    // Facturación (Factura Uno)
    atencionUno.aplicarCobertura(seguroUno);
    
    Factura facturaUno = new Factura(2001, atencionUno, TipoPago.TARJETA);
    facturaUno.emitirComprobante();
    
    // Uso del nuevo método para el resultado final
    atencionUno.imprimirDetalles();
    
    System.out.println("");
         
    }
}
