import java.time.LocalDate;

public class Tarea {
    private int id;
    private String descripcion;
    private boolean estado;
    private LocalDate fechaCreada;
    private LocalDate fechaModificada;

    public Tarea(int id, String descripcion){
        this.id = id;
        this.descripcion = descripcion;
        this.estado = false;
        this.fechaCreada = LocalDate.now();
    }

    public int getId() {
        return id;
    }
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getEstado() {
        return estado;
    }

    public void marcarTarea(){
        this.estado = true;
    }
    /*
    public void agregarTarea(){

    }
    public void editarTarea(){

    }
    public void eliminarTarea(){

    }
    public void marcarTarea(){

    }
    public void listarTarea(){

    }
    */
}
