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
        Tarea t = listaTarea.get(ingresarId-1);
        boolean tareaEncontrada = t.getId() == ingresarId;
        if (tareaEncontrada){

            System.out.println(t.getId() + " - " +t.getDescripcion());
            System.out.print("Introduzca el cambio de tarea:");
            ingresarDescripcion = scanner.nextLine();

            t.setDescripcion(ingresarDescripcion);
        }else {
            System.out.println("No se encontró.");
        }

    }
    public void eliminarTarea(Scanner scanner, List<Tarea> listaTarea){ //FALTA COMPLETAR
        System.out.println("-------------------\n" +
                           "   Eliminar Tarea  \n" +
                           "-------------------");

        System.out.println("Que tarea quiere eliminar?");
        System.out.print("Id:");
        ingresarId = Integer.parseInt(scanner.nextLine());

        boolean tareaBorrada = listaTarea.removeIf(t -> t.getId() == ingresarId);
        if (tareaBorrada) {
            System.out.println("Objeto eliminado.");
        } else {
            System.out.println("No se encontró.");
        }
    }
    public void marcarTarea(Scanner scanner, List<Tarea> listaTarea){ //FALTA COMPLETAR
        System.out.println("-------------------\n" +
                           "    Marcar Tarea   \n" +
                           "-------------------");

        Tarea t;

        if (listaTarea.isEmpty()){
            System.out.println("No se encontaron tareas");

        } else if (!listaTarea.isEmpty()) {
            System.out.println("Que tarea quiere marcar?");
            System.out.print("Id:");
            ingresarId = Integer.parseInt(scanner.nextLine());

            t = listaTarea.get(ingresarId - 1);
            if (!t.getEstado()){
                t.marcarTarea();
                System.out.println("Se marcó la tarea");
            }
        }


    }
    public  void listarTarea(List<Tarea> listaTarea){ //FUNCIONA BIEN
        System.out.println("-------------------\n" +
                           "  Lista de Tareas  \n" +
                           "-------------------");

        if (!listaTarea.isEmpty()){
            for (int i = 0; i < listaTarea.size(); i++) {
                Tarea t = listaTarea.get(i); //Crear la variable para obtener el objeto actual de i.
                System.out.println(t.getId() + " - " +t.getDescripcion()+ " - " +t.getEstado());
            }
        } else {
            System.out.println("No se encontaron tareas");
        }

    }
}
