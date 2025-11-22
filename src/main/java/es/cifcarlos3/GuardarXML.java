package es.cifcarlos3;

import tools.jackson.databind.SerializationFeature;
import tools.jackson.dataformat.xml.XmlMapper;

import java.io.*;
import java.util.ArrayList;



public class GuardarXML {

    public <T> void guardarXml(ArrayList<T> lista, File archivo){
        //Inicio del objeto XmlMaper /salida xml con formato / instancia final de XmlMapper
        var xmlMapper= XmlMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build();


        if(!archivo.exists()){
            try {
                System.out.println("Archivo no encontrado");
                archivo.createNewFile();
                System.out.println("Archivo " + archivo.getName() + " creado");
            } catch (IOException e) {}
        }

        //Guarda el archivo en un xml
        try(FileOutputStream fos = new FileOutputStream(archivo);){
            xmlMapper.writeValue(fos, lista);


        } catch (FileNotFoundException e) {
            System.out.println("No se encontro el archivo");
        } catch (IOException e) {
            System.out.println("No se encontro el archivo");
        }

    }

}
