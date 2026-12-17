import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FuncionesArrayList {
    String ingresarDescripcion;
    int ingresarId;

    public void agregarTarea(Scanner scanner, List<Tarea> listaTarea){ //FUNCIONA BIEN
        System.out.println("-------------------\n" +
                           "   Agregar Tarea   \n" +
                           "-------------------");

        System.out.print("id:");
        ingresarId = Integer.parseInt(scanner.nextLine());
        System.out.print("descripcion:");
        ingresarDescripcion = scanner.nextLine();

        Tarea nuevaTarea = new Tarea(ingresarId, ingresarDescripcion);
        listaTarea.add(nuevaTarea);

    }
    public void editarTarea(Scanner scanner, List<Tarea> listaTarea){ //FUNCIONA BIEN
        System.out.println("-------------------\n" +
                           "    Editar Tarea   \n" +
                           "-------------------");
        System.out.println("Que tarea quiere editar?");
        System.out.print("Id:");
        ingresarId = Integer.parseInt(scanner.nextLine());
        int i = ingresarId;

        Tarea t = listaTarea.get(i-1);
        System.out.println(t.getId() + " - " +t.getDescripcion());
        System.out.print("Introduzca el cambio de tarea:");
        ingresarDescripcion = scanner.nextLine();

        t.setDescripcion(ingresarDescripcion);

        //AGREGAR CONDICION SI NO SE ENCUENTRA LA TAREA

    }
    public void eliminarTarea(Scanner scanner, List<Tarea> listaTarea){ //FALTA COMPLETAR
        System.out.println("-------------------\n" +
                           "   Eliminar Tarea  \n" +
                           "-------------------");

        System.out.println("Que tarea quiere eliminar?");
        System.out.print("Id:");
        ingresarId = Integer.parseInt(scanner.nextLine());
        int i = ingresarId;

        /*
        listaTarea.remove(t);
        t = null;
        System.out.println("Objeto eliminado");
         */

        boolean tareaBorrada = listaTarea.removeIf(t -> t.getId() == ingresarId);
        if (tareaBorrada) {
            System.out.println("Objeto eliminado.");
        } else {
            System.out.println("No se encontró.");
        }
    }
    public void marcarTarea(){ //FALTA COMPLETAR
        System.out.println("-------------------\n" +
                           "    Marcar Tarea   \n" +
                           "-------------------");
    }
    public  void listarTarea(List<Tarea> listaTarea){ //FUNCIONA BIEN
        System.out.println("-------------------\n" +
                           "  Lista de Tareas  \n" +
                           "-------------------");

        if (!listaTarea.isEmpty()){
            for (int i = 0; i < listaTarea.size(); i++) {
                Tarea t = listaTarea.get(i); //Crear la variable para obtener el objeto actual de i.
                System.out.println(t.getId() + " - " +t.getDescripcion());
            }
        } else {
            System.out.println("No se encontaron tareas");
        }
        /*
        for (int i = 0; i < listaTarea.size(); i++) {
            Tarea t = listaTarea.get(i); //Crear la variable para obtener el objeto actual de i.
            System.out.println(t.getId() + " - " +t.getDescripcion());
        }
         */

    }
}
