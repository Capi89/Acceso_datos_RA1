package es.cifcarlos3;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class Alumnos implements Serializable {
    private String nombre;
    private String apellidos;
    private int edad;
    private transient LocalDate fechaRegistro = LocalDate.now();

}


