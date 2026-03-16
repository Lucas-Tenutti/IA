package com.sgp.util;


public class Validacoes {

   
    private Validacoes() {
        
    }

    
    public static boolean nomeValido(String nome) {
        
        return !(nome == null || nome.trim().isEmpty() || nome.matches(".*\\d+.*"));
    }

    
    public static String mensagemErroNome(String nome) {
        
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio!";
        
        } else if (nome.matches(".*\\d+.*")) {
            return "Erro: O nome não pode conter números!";
        }
       
        return "";
    }

    private Validacoes() {
        
    }

    
    public static boolean materialValido(String material) {
        
        return !(nome == null || material.trim().isEmpty() || material.matches(".*\\d+.*"));
    }

    
    public static String mensagemErroMaterial(String material) {
        
        if (material == null || material.trim().isEmpty()) {
            return "Erro: O material não pode estar vazio!";
        
        } else if (material.matches(".*\\d+.*")) {
            return "Erro: O material não pode conter números!";
        }
       
        return "";
    }

    private Validacoes() {
        
    }

    
    public static boolean corValido(String cor) {
        
        return !(cor == null || cor.trim().isEmpty() || cor.matches(".*\\d+.*"));
    }

    
    public static String mensagemErroCor(String cor) {
        
        if (cor == null || cor.trim().isEmpty()) {
            return "Erro: A cor não pode estar vazio!";
        
        } else if (cor.matches(".*\\d+.*")) {
            return "Erro: A cor não pode conter números!";
        }
       
        return "";
    }
}