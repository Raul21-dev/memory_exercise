package co.edu.uptc;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static List<Integer> numeros = new ArrayList<Integer>();
    public static void main(String[] args) {
        memInfo("1. INICIO (Antes del bucle)");
        pause();
        show2();
        memInfo("DESPUES DEL BUCLE (Sin GC)");
        System.out.println("\nsolicitando recoleccion de basura (System.gc())...");
        System.gc();
        memInfo("DESPUES DEL GARBAJE COLLECTOR ");
        
    }
    public static void memInfo(String etapa){
        final long MEGABYTE = 1024 * 1024;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() / MEGABYTE;
        long totalMemory = runtime.totalMemory() / MEGABYTE;
        long freeMemory = runtime.freeMemory() / MEGABYTE;
        long usedMemory = totalMemory - freeMemory;

        System.out.println("-----------------------------");
        System.out.println("REPORTE: " + etapa);
        System.out.println("-----------------------------");
        System.out.println("Memoria maxima (max): " + (maxMemory==Long.MAX_VALUE?"Sin limite":maxMemory));
        System.out.println("Memoria total (total): " + (totalMemory + " MB"));
        System.out.println("Memoria usada (used): " + (usedMemory + " MB"));
        System.out.println("Memoria libre (free): " + (freeMemory + " MB\n"));
    }
    public static void pause(){
        System.out.println("Presiona **Enter** para continuar...");
        try{
            System.in.read();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void show1(){
        for(int i = 1; i <10000000; i++){
            System.out.println("i = "+ i);
        }
    }
    public static void show2(){
        for(int i = 1; i <1_000_000; i++){
            numeros.add(i);
        }
    }
}