package Ejercicios241025;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class Ejercicioa3 {
public static void main (String[] args){

    LocalDateTime fecha = LocalDateTime.now(ZoneId.of("Australia/Sydney"));
    System.out.println("fecha:"+fecha);
}
}
