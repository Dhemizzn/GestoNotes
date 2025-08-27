package com.mycompany.gestonotes;
import java.io.IOException;
import java.nio.file.*;
import java.io.*;
import java.util.Scanner;
       
public class GestoNotes {
static Scanner sc = new Scanner(System.in);
static String url = "C:\\notas";
    public static void main(String[] args) {
        int opcion = 0;
        
        Path notas = Paths.get(url);
        
        try{
            Files.createDirectories(notas);
            System.out.println("El directorio de notas ha sido creado con exito");
            
        }catch(IOException e){
            System.err.println(e.toString() + "\n");
            e.printStackTrace();
        }
        
        while(opcion != 5){
            System.out.println("Menu");
            System.out.println("1)Crear nota y escribir");
            System.out.println("2)Listar notas");
            System.out.println("3)Imprimir nota");
            System.out.println("4)Eliminar nota");
            System.out.println("5)Salir");
            
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
                sc.nextLine(); // <- consume '\n'
            } else {
                System.out.println("Ingresa un número válido (1-5).");
                sc.nextLine(); // descarta entrada inválida
                continue;
            }
            
            switch (opcion) {
                case 1: {
                    System.out.println("Ingrese un nombre para la nota:");
                    String titulo = sc.nextLine().trim(); // permite espacios
                    Crear(titulo);
                    break;
                }
                case 2: {
                    Listar();
                    break;
                }
                case 3: {
                    System.out.println("Ingrese el nombre de la nota a imprimir:");
                    String titulo = sc.nextLine().trim();
                    Imprimir(titulo);
                    break;
                }
                case 4: {
                    System.out.println("Ingrese el nombre de la nota a eliminar:");
                    String titulo = sc.nextLine().trim();
                    Eliminar(titulo);
                    break;
                }
                case 5: {
                    System.out.println("Saliendo del programa...");
                    break;
                }
                default: {
                    System.out.println("Opción inválida");
                    break;
                }
            }
        }
        
        
    }
    
    static void Crear(String nombre){
        if (!nombre.endsWith(".txt")) nombre += ".txt";

        Path note = Paths.get(url,nombre);
        
        if(Files.notExists(note)){
        try{
            Files.createFile(note);
            System.out.println("La nota " + nombre + " ha sido creado con exito");
            
            try(PrintWriter out = new PrintWriter(
                                  new BufferedWriter(
                                  new FileWriter(note.toFile())))){
                while (true) {
                    String linea = sc.nextLine();
                    if (linea.isBlank()) break; // fin si está vacío
                    out.println(linea);
                }
            }
            
            System.out.println("Contenido guardado en " + nombre);
           
        }catch(IOException e){
            System.err.println(e.toString() + "\n");
            e.printStackTrace();
                }
        } else {
            System.out.println("La nota ya existe, use un nombre distinto o eliminelo");
        }
    }
    
    static void Eliminar(String nombre){
        if (!nombre.endsWith(".txt")) nombre += ".txt";
      
        Path note = Paths.get(url,nombre);
        
        if(Files.exists(note)){
        try{
            Files.delete(note);
            System.out.println("La nota " + nombre + " ha sido eliminada con exito");
        }catch(IOException e){
            System.err.println(e.toString() + "\n");
            e.printStackTrace();
                }
        }
    }
    
    static void Listar(){
        Path dir = Paths.get(url);
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(dir , "*.txt")){
            boolean vacio = true;
            for( Path d : ds){
                System.out.println(d.getFileName());
                vacio = false;  
                
            }
            
            if (vacio) System.out.println("(sin notas)");
            
            
        }catch(IOException e){
                System.err.println("Error I/O al listar: " + e.getMessage());
        }
    }
    
    static void Imprimir(String nombre){
    if (!nombre.endsWith(".txt")) nombre += ".txt";
    Path note = Paths.get(url, nombre);

    if (!Files.exists(note)) { System.out.println("No existe la nota."); return; }

    try (BufferedReader in = new BufferedReader(new FileReader(note.toFile()))) {
        String line;
        while ((line = in.readLine()) != null) System.out.println(line);
    } catch (IOException e) {
        System.err.println("Error I/O al imprimir: " + e.getMessage());
    }
}

    
}
