package es.cifcarlos3;

import java.io.File;
import java.io.IOException;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        //Archivos para serializar
        File archivoPrimeroDaw = new File("primeroDaw.dat");
        File archivoSegundoDam = new File("segundoDam.dat");


        AlumnosSegundoDam dam = new AlumnosSegundoDam();
        AlumnosPrimeroDaw daw = new AlumnosPrimeroDaw();
        dam.leerArchivo();
        daw.leerArchivo();

        System.out.println("-----------------------------");
        System.out.println("Alumnos segundo dam");
        System.out.println("-----------------------------");
        dam.mostrarAlumnos();
        System.out.println("-----------------------------");
        System.out.println("Alumnos Primero daw");
        System.out.println("-----------------------------");
        daw.mostrarAlumnos();
        System.out.println("-----------------------------");


        Serializar serializar = new Serializar();
        serializar.guardarSerializa(dam.getListaSegundoDam(), archivoSegundoDam);
        serializar.guardarSerializa(daw.getListaPrimeroDaw(), archivoPrimeroDaw);



        GuardarJson jSon = new GuardarJson();
        File primeroDawJson = new File("primeroDaw.json");
        jSon.saveJson(daw.getListaPrimeroDaw(), primeroDawJson);


        File archivoXmlDaw = new File("primeroDaw.xml");
        File archivoXmlDam = new File("segundoDam.xml");
        GuardarXML xml = new GuardarXML();
        xml.guardarXml(daw.getListaPrimeroDaw(), archivoXmlDaw);
        xml.guardarXml(dam.getListaSegundoDam(), archivoXmlDam);


    }

}
