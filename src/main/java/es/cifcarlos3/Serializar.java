package es.cifcarlos3;


import java.io.*;
import java.util.ArrayList;


public class Serializar {
    File archivoPrimeroDaw = new File("primeroDaw.dat");
    File archivoSegundoDam = new File("segundoDam.dat");

    //Serializa dandole por parametros una lista y un archivo.
    public void guardarSerializa(ArrayList<?> lista, File archivo) throws IOException {


        try {
            if (!archivo.exists()) {
                archivo.createNewFile();
            }

            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {

                out.writeObject(lista);
                System.out.println("- Listas Serializadas");

            }
        }
        catch (Exception e){
            System.out.println("ERROR al serializar"+ e.getMessage() );
        }

    }
    //Metodo que recupera la lista de alumnos del archivo binario
    public ArrayList<?> recuperarSerializable(File archivo) {

        if (!archivo.exists()) {
            System.out.println("El archivo no existe: " + archivo.getName());
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {

            return (ArrayList<?>) in.readObject();

        } catch (Exception e) {
            System.out.println("Problema al deserializar: " + e.getMessage());
            return new ArrayList<>();
        }
    }

}
