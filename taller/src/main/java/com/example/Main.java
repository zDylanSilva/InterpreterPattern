package com.example;

import com.example.Expressions.*;

public class Main {

    public static void main(String[] args) {
        
    
        Expression validacionContrato = Main.buildValidationTree();

        // Casos de prueba
        String clausulaValida = "El arrendatario pagará la renta mensual.";
        String clausulaProhibida = "El inquilino abonará el canon mensual, pero podrá subarrendar el espacio.";
        String clausulaIncompleta = "El arrendatario pagará la renta.";

       
        System.out.println("Caso 1: "+ clausulaValida +"\n" + " (Esperado: true) -> " + validacionContrato.interpret(clausulaValida.toLowerCase()));
        System.out.println("Caso 2: "+ clausulaProhibida +"\n" + " (Esperado: false) -> " + validacionContrato.interpret(clausulaProhibida.toLowerCase()));
        System.out.println("Caso 3: "+ clausulaIncompleta +"\n" + " (Esperado: false) -> " + validacionContrato.interpret(clausulaIncompleta.toLowerCase()));
    }

  
    public static Expression buildValidationTree() {
        
        // 1. Regla de Sujeto: Arrendatario o Inquilino 
        Expression arrendatario = new TerminalExpression("arrendatario");
        Expression inquilino = new TerminalExpression("inquilino");
        Expression sujeto = new OrExpression(arrendatario, inquilino);
    
        // 2. Regla de Acción: Pagará o Abonará 
        Expression pagara = new TerminalExpression("pagará");
        Expression abonara = new TerminalExpression("abonará");
        Expression accion = new OrExpression(pagara, abonara);
    
        // 3. Regla de Complemento 1 (Objeto): Renta o Canon
        Expression renta = new TerminalExpression("renta");
        Expression canon = new TerminalExpression("canon");
        Expression comp1 = new OrExpression(renta, canon);
    
        // 4. Regla de Complemento 2 (Tiempo): Mensual o Anticipado
        Expression mensual = new TerminalExpression("mensual");
        Expression anticipado = new TerminalExpression("anticipado");
        Expression comp2 = new OrExpression(mensual, anticipado);
    
        // 5. Regla NOT: Invalida si contiene palabras prohibidas 
        Expression subarrendar = new TerminalExpression("subarrendar");
        Expression noSubarrendar = new NotExpression(subarrendar);
    
        // 6. Construcción del Árbol Lógico (Sujeto AND Acción AND Comp1 AND Comp2 AND Not) 
        Expression validacionBase1 = new AndExpression(sujeto, accion);
        Expression validacionBase2 = new AndExpression(comp1, comp2);
        Expression validacionTotal = new AndExpression(validacionBase1, validacionBase2);
    
        return new AndExpression(validacionTotal, noSubarrendar);
    }
}
