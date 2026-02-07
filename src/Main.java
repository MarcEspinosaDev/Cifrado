import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Dime la palabra que quieres cifrar");
        String palabra = scanner.nextLine();

        String palabraCifrada = cifrado(palabra);
        System.out.println("Palabra cifrada: "+palabraCifrada);

        String palabraDescifrada = descifrado(palabraCifrada);
        System.out.println("Palabra descifrada: "+palabraDescifrada);
    }

    private static String descifrado(String palabraCifrada) {
        String[] palabraPartida = palabraCifrada.split("-");
        int numeroClave = Integer.parseInt(palabraPartida[0]);

        String alfabeto = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder palabraInvertida = new StringBuilder();

        for (int i = 1; i < palabraPartida.length; i++) {
            int valCifrado = Integer.parseInt(palabraPartida[i]);
            int posicion = valCifrado - numeroClave;
            char letra = alfabeto.charAt(posicion - 1);
            palabraInvertida.append(letra);
        }
        String palabraResultado = new StringBuilder(palabraInvertida).reverse().toString();

        return palabraResultado;
    }

    private static String cifrado(String palabra) {
        String palabraToLowerCase = palabra.toLowerCase().replaceAll("[^a-z]", "");
        String palabraInvertida = new StringBuilder(palabraToLowerCase).reverse().toString();
        int numeroRandom = (int) (Math.random()* 33);

        String alfabeto = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder cifrado = new StringBuilder(numeroRandom + "");

        for (char c : palabraInvertida.toCharArray()){
            int pos = alfabeto.indexOf(c) + 1;
            int val = pos + numeroRandom;
            cifrado.append("-").append(val);
        }

        return cifrado.toString();
    }
}