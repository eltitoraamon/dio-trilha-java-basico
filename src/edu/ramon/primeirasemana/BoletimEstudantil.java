package edu.ramon.primeirasemana;

public class BoletimEstudantil {
public static void main (String [] args){
    int mediaFinal = 75;
        if (mediaFinal<6)
            System.out.println("-----------------------\n");
            System.out.println("O ALUNO FOI: REPROVADO");
        else if (mediaFinal == 6)
            System.out.println("-----------------------\n");
            System.out.println("O ALUNO FOI: PROVA MINERVA");
        else
            System.out.println("-----------------------\n");
            System.out.println("O ALUNO FOI: APROVADO");


    }
}
