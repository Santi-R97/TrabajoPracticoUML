// Nombre: Rodriguez Santiago Gabriel
package Actividad14;

public class EditorVideo {
    // Dependencia de creacion: crea un Render dentro del método y no lo guarda como atributo
    public void exportar(String formato, Proyecto proyecto) {
        if (proyecto == null || formato == null || formato.isBlank()) {
            System.out.println("No se puede exportar: datos inválidos.");
            return;
        }
        Render r = new Render(formato, proyecto); // creación interna
        System.out.println("Exportando proyecto '" + proyecto.getNombre()
                + "' (" + proyecto.getDuracionMin() + " min) a formato " + formato + "…");
        System.out.println("Render generado: " + r);
    }
}
