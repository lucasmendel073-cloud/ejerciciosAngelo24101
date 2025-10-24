package Ejercicios241025;

import java.sql.SQLOutput;
import java.time.LocalDate;

public class Ejerciciob1 {
    public static void main(String[] args){
        LocalDate fecha = LocalDate.now();
        System.out.println("Fecha actual:"+fecha);
        LocalDate inicioCurso = LocalDate.of(2025, 10, 20);

        // Sumar 10 días
        LocalDate fechaFinal = inicioCurso.plusDays(10);
        System.out.println("fechaFinal+10 dias:"+fechaFinal);


    }
}

