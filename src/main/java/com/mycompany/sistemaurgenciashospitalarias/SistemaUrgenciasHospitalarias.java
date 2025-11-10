
package com.mycompany.sistemaurgenciashospitalarias;

import com.mycompany.sistemaurgenciashospitalarias.clases.Atencion;
import com.mycompany.sistemaurgenciashospitalarias.clases.Factura;
import com.mycompany.sistemaurgenciashospitalarias.clases.ItemAtencion;
import com.mycompany.sistemaurgenciashospitalarias.clases.Paciente;
import com.mycompany.sistemaurgenciashospitalarias.clases.Seguro;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoEstadoAtencion;
//import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoInsumo;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPago;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoPrioridad;
import com.mycompany.sistemaurgenciashospitalarias.enumeraciones.TipoProcedimiento;



public class SistemaUrgenciasHospitalarias {

    public static void main(String[] args) {
           System.out.println(" HOLA");

        System.out.println("");
                // Objetos para el Paciente Uno
        Paciente pacienteUno = new Paciente(1, "Paulo", "García", "123456789", "Av. Siempre Viva 123");
        Seguro seguroUno = new Seguro( 0.70);
        Atencion atencionUno = new Atencion(101);
        System.out.println("Paciente " + pacienteUno.nombre + " REGISTRADO. Estado: " + atencionUno.estado);
        atencionUno.cambiarEstado(TipoEstadoAtencion.EN_TRIAJE);
        atencionUno.asignarPrioridad(TipoPrioridad.ROJO);
        atencionUno.anadirObservacion("dolor irradiado, sudoración");
        System.out.println("Triaje finalizado. Prioridad: " + atencionUno.prioridad);
        atencionUno.cambiarEstado(TipoEstadoAtencion.EN_ATENCION);
        ItemAtencion itemUnoECG = new ItemAtencion(501, "ECG", 50.0, TipoProcedimiento.ECG);
        ItemAtencion itemDosEnzimas = new ItemAtencion(502, "Enzimas Cardíacas", 80.0, TipoProcedimiento.LABORATORIO);
        atencionUno.agregarItem(itemUnoECG);
        atencionUno.agregarItem(itemDosEnzimas);
        System.out.println("Procedimientos solicitados. Total actual: " + atencionUno.total); // (Debe dar 130.0)
        atencionUno.agregarIndicacion("alergia a penicilina");
        atencionUno.ordenarMedicacion("Morfina 2mg IV");
        System.out.println("Probando Regla 3 (no cambiar dosis):");
        atencionUno.ordenarMedicacion("Aspirina 300mg"); // Debe fallar
        
        // Fin de la atención
        itemUnoECG.resultados = "Ritmo sinusal, sin elevación ST.";
        itemDosEnzimas.resultados = "Troponinas elevadas.";
        atencionUno.cambiarEstado(TipoEstadoAtencion.LISTA_PARA_ALTA);
        System.out.println("Atención lista para alta.");

        // Facturación (Factura Uno)
        atencionUno.aplicarCobertura(seguroUno);
        
        Factura facturaUno = new Factura(2001, atencionUno, TipoPago.TARJETA);
        facturaUno.emitirComprobante();
        
        System.out.println("Estado final: " + atencionUno.estado);

        System.out.println("");
         System.out.println("");
          System.out.println("");
    }
}
