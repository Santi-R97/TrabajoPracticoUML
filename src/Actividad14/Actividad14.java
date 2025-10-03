// Nombre: Rodriguez Santiago
package Actividad14;

public class Actividad14 {

    public static void main(String[] args) {
        Proyecto p = new Proyecto("Corto Festival", 12);
        EditorVideo editor = new EditorVideo();

        // Dependencia de creacion: el Editor crea el Render dentro del método
        editor.exportar("MP4", p);
    }

}
