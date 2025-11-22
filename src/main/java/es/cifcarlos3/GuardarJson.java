package es.cifcarlos3;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.util.ArrayList;

public class GuardarJson {

    //Metodo que recibe una ArrayList y un archivo .json y guarda la arrayList en el.
    public  <T> void saveJson(ArrayList<T> lista, File archivo) {

        if(!archivo.exists()){
            try {
                archivo.createNewFile();
            } catch (IOException e) {
                System.out.println("Problema al crear el archivo" + archivo.getName() + " " + "error: " + e.getMessage());
            }
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(archivo)) {
            gson.toJson(lista, writer);
            System.out.println("- Lista guardada correctamente en: " + archivo.getName());
        } catch (IOException e) {
            System.out.println("ERROR al guardar JSON: " + e.getMessage());
        }
    }

    public <T> void cargarJson(ArrayList<T> lista, File archivo) {
        if(!archivo.exists()){
            try {
                archivo.createNewFile();
            } catch (IOException e) {}
        }
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileReader reader = new FileReader(archivo)) {
            lista = gson.fromJson(reader, lista.getClass());
            System.out.println("- Lista cargada correctamente de: " + archivo.getName());
        } catch (FileNotFoundException e) {
            System.out.println("ERROR al cargar JSON: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("ERROR al cargar JSON: " + e.getMessage());
        }
    }


}
