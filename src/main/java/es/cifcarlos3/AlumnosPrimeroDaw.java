package es.cifcarlos3;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.*;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlumnosPrimeroDaw extends Alumnos implements Serializable {

    private  transient ArrayList<AlumnosPrimeroDaw> listaPrimeroDaw = new ArrayList<>();

    transient File archivo = new File("daw1.csv");


    public void leerArchivo() throws IOException {
        if(!archivo.exists()){
            System.out.println("No se encontro el archivo");
            archivo.createNewFile();
            System.out.println("El archivo con la lista de alumnos de SegundoDam se ha creado");
        }
        //Lee linea a linea
        try(BufferedReader bf = new BufferedReader(new FileReader(archivo))){
            String linea;

            while((linea = bf.readLine()) !=null){
                //Partimos la linea por comas
                String[] partes = linea.split(";");

                if(partes.length <5){
                    continue;
                }

                for (int i = 0; i<partes.length; i++){
                    //Elimina espacios en blanco
                    partes[i] = partes[i].trim();
                }

                String apellidos = partes[1];
                String nombre = partes[2];
                String ciudad = partes[3];
                int edad = Integer.parseInt(partes[4]);

                if(ciudad.equalsIgnoreCase("Cartagena")){
                    //Crea el alumno
                    AlumnosPrimeroDaw alumno = new AlumnosPrimeroDaw();
                    alumno.setNombre(nombre);
                    alumno.setApellidos(apellidos);
                    alumno.setEdad(edad);

                    listaPrimeroDaw.add(alumno);
                }
            }

        }
        catch (IOException e){
            System.out.println("No se encontro el archivo"+ e.getMessage() );
        }
    }


    public void mostrarAlumnos(){
        for (AlumnosPrimeroDaw a : listaPrimeroDaw) {
            System.out.println(a.getNombre() + " " +
                    a.getApellidos() + " - " +
                    a.getEdad() + " años");

        }
    }






}
