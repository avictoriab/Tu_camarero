/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tucamarero;

import javax.swing.JOptionPane;

/**
 *
 * @author juan
 */
public class Pago {
    
    String metodopago;
    String numerotarjeta;
    String fechavenciminto;
    String dia;
    String mes;
    String año;
    String codigo;
    String numreferencia;
    String banco;
    String cedula;
    
    public void Pago(){
        
        metodopago = (JOptionPane.showInputDialog(null, "Por favor indíquenos su metodo de pago","Pago",
                    JOptionPane.PLAIN_MESSAGE,null,new Object[]{"Selecciona","Tarjeta","Transferencia Bancaria",},"Pago")).toString();
    
        switch(metodopago){
            
            case "Tarjeta": 
                
                numerotarjeta = JOptionPane.showInputDialog(null, "Ingrese el num de su tarjeta");            
        while(ValidarNumero(numerotarjeta) == false){
            numerotarjeta = JOptionPane.showInputDialog("Por favor ingrese un numero de tarjeta válido");
        }
                 dia = (JOptionPane.showInputDialog(null, "Día","Fecha de Vencimiento de la Tarjeta",
                    JOptionPane.PLAIN_MESSAGE,null,new Object[]{"Selecciona","1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31",},"Fecha de Vencimiento")).toString();
                
                 mes = (JOptionPane.showInputDialog(null, "Mes","Fecha de Vencimiento de la Tarjeta",
                    JOptionPane.PLAIN_MESSAGE,null,new Object[]{"Selecciona","Enero","Febrero","Abril","Mayo","Junio","Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre",},"Fecha de Vencimiento")).toString();
                 
                 año = (JOptionPane.showInputDialog(null, "Año","Fecha de Vencimiento de la Tarjeta",
                    JOptionPane.PLAIN_MESSAGE,null,new Object[]{"Selecciona","2021","2022","2023","2024","2025","2026","2027","2028","2029","2030","2031","2032","2033","2034","2035",},"Pago")).toString();
                 
                 codigo = JOptionPane.showInputDialog(null, "Ingrese el código de su tarjeta");
                while(ValidarNumero(codigo) == false){
            codigo = JOptionPane.showInputDialog("Por favor ingrese un código válido");
        }
                JOptionPane.showMessageDialog(null, "Su pago está siendo procesado...");
                JOptionPane.showMessageDialog(null, "PAGO REALIZADO CON EXITO");
                JOptionPane.showMessageDialog(null, "DISFRUTE SU PEDIDO");
                
                break;
                
            case "Transferencia Bancaria":
                
                cedula = JOptionPane.showInputDialog("Ingrese la cedula del dueño(a) de la cuenta donde fue realizada la transferencia");
                while(ValidarCedula(cedula) == false){
            cedula = JOptionPane.showInputDialog("Por favor ingrese un número de cédula válido");
        }
                banco = (JOptionPane.showInputDialog(null, "Ingrese el banco desde donde fue realizada la transferencia","Banco",
                    JOptionPane.PLAIN_MESSAGE,null,new Object[]{"Selecciona","Banesco","Banco Occidental de Descuento BOD","Banco de Venezuela","Banco Mercantil","Banco Bicentenario","Banco Provincial","Banco del Tesoro",},"Pago")).toString();
                numreferencia = JOptionPane.showInputDialog("Ingrese el numero de referencia del comprobante");
                 while(ValidarNumero(numreferencia) == false){
            numreferencia = JOptionPane.showInputDialog("Por favor ingrese un número de referencia válido");
        }
                
                JOptionPane.showMessageDialog(null, "Su transferencia está siendo verificada...");
                JOptionPane.showMessageDialog(null, "PAGO REALIZADO CON EXITO");
                JOptionPane.showMessageDialog(null, "DISFRUTE SU PEDIDO");
        
    }
        
         
}
  
    
    public static boolean ValidarNumero(String numero){
        
        return numero.matches("[0-9]*");
    }
     public static boolean ValidarCedula(String cedula){
        
        return cedula.matches("[0-9]{8}");
    }
        }


   
