package edu.fagner.primeirasemana;

public class BoletimEstudantil {
    public static void main(String[] args) {
        int mediaFinal = 6;

        if (mediaFinal >= 7) {
            System.out.println("APROVADO");
        } else if (mediaFinal >= 5 && mediaFinal < 7) {
            System.out.println("PROVA MINERVA");
        } else {
            System.out.println("REPROVADO");
        }
    }
}