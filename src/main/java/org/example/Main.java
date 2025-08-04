package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B[31m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String pupura="\u001B[35m";
        String negro="\u001B[30m";

        System.out.println(pupura+"***FABRICA DE LICORES DE ANTIOQUIA\uD83C\uDF7B***");
        System.out.println("****************");


        Scanner leerDato = new Scanner(System.in);

        System.out.println(amarillo+"bienvenido");
        System.out.println(negro+"ingresar usuario\uD83D\uDC69\u200D\uD83D\uDCBB:");
        String nombreUsuario=leerDato.nextLine();

        System.out.println(negro+"ingresar contraseña\uD83D\uDCCC:");
        String contraseñaUsuario=leerDato.nextLine();

        System.out.println("el usuario ingresado fue\uD83D\uDC69\u200D\uD83D\uDCBB: "+nombreUsuario
        System.out.println("la contraseña ingresada fue\uD83D\uDC69\u200D\uD83D\uDCBB: "+contraseñaUsuario);



    }}
