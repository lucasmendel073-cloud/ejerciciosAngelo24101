package multiplicacion;

import java.io.StringWriter;

public class tigreguapo {
    public static void main(String[] args){
        String parte1 = "Nunca mates una mosca en la cabeza de un tigre";
        String parte2 = "  una mosca";
        String parte3=  "  en la cabeza";
        String parte4= "  de un tigre";
        String fraseCompleta = parte1 + parte2 + parte3 + parte4;
        String fraseMinusculas = fraseCompleta.toLowerCase() ;
        String[]palabras=parte1.split(" ");
        for (String palabra : palabras) {
            if (palabra.equals("mosca")) {
                System.out.println(palabra);
                System.out.println(fraseMinusculas);
                System.out.println(fraseCompleta);

            }

        }
        System.out.println(parte1.length());
    }}
