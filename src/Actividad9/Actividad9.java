// Nombre: Rodriguez Santiago Gabriel
package Actividad9;

import java.time.LocalDate;
import java.time.LocalTime;

public class Actividad9 {

    public static void main(String[] args) {
        Paciente p = new Paciente("Sofia Ramos", "OSDE");
        Profesional prof = new Profesional("Dr. Juan Pérez", "Cardiología");

        CitaMedica cita = new CitaMedica(
                LocalDate.of(2025, 10, 7),
                LocalTime.of(9, 15),
                p, prof
        );

        System.out.println(cita);
        System.out.println("Paciente de la cita: " + cita.getPaciente());
        System.out.println("Profesional de la cita: " + cita.getProfesional());
    }

}
