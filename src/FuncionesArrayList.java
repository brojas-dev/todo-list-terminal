
import java.util.List;
import java.util.Scanner;

public class FuncionesArrayList {
    String ingresarDescripcion;
    int ingresarId;

    public void agregarTarea(Scanner scanner, List<Tarea> listaTarea){
        System.out.println("-------------------\n" +
                           "   Agregar Tarea   \n" +
                           "-------------------");

        System.out.println("0- Volver al menú principal");
        ingresarId = Funciones.leerEntero(scanner, "Ingrese id:");

        if (ingresarId == 0){
            return;
        }

        System.out.print("descripcion:");
        ingresarDescripcion = Funciones.leerString(scanner, "Ingrese descripción:");

        Tarea nuevaTarea = new Tarea(ingresarId, ingresarDescripcion);
        listaTarea.add(nuevaTarea);

    }
    public void editarTarea(Scanner scanner, List<Tarea> listaTarea){
        System.out.println("-------------------\n" +
                           "    Editar Tarea   \n" +
                           "-------------------");

        if (listaTarea.isEmpty()){
            System.out.println("No se encontaron tareas");

        } else{
            System.out.println("Que tarea quiere editar?");
            System.out.println("0- Volver al menú principal");
            ingresarId = Funciones.leerEntero(scanner, "Ingrese id:");

            if (ingresarId == 0){
                return;
            }

            if (ingresarId > 0 && ingresarId <= listaTarea.size()){
                Tarea t = listaTarea.get(ingresarId-1);
                System.out.println(t.getId() + " - " +t.getDescripcion());
                System.out.print("Introduzca el cambio de tarea:");
                ingresarDescripcion = Funciones.leerString(scanner, "Ingrese descripción:");

                t.setDescripcion(ingresarDescripcion);
            } else {
                System.out.println("No se encontró.");
            }


        }

    }
    public void eliminarTarea(Scanner scanner, List<Tarea> listaTarea){
        System.out.println("-------------------\n" +
                           "   Eliminar Tarea  \n" +
                           "-------------------");

        if (listaTarea.isEmpty()){
            System.out.println("No se encontaron tareas");

        } else {
            System.out.println("Que tarea quiere eliminar?");
            System.out.println("0- Volver al menú principal");
            ingresarId = Funciones.leerEntero(scanner, "Ingrese id:");
            if (ingresarId == 0){
                return;
            }
            if (ingresarId > 0 && ingresarId <= listaTarea.size()){
                boolean tareaBorrada = listaTarea.removeIf(t -> t.getId() == ingresarId);
                if (tareaBorrada) {
                    System.out.println("Objeto eliminado.");
                } else {
                    System.out.println("No se encontró.");
                }

            } else {
                System.out.println("Ingrese un id válido");
            }

        }

    }
    public void marcarTarea(Scanner scanner, List<Tarea> listaTarea){
        System.out.println("-------------------\n" +
                           "    Marcar Tarea   \n" +
                           "-------------------");

        if (listaTarea.isEmpty()){
            System.out.println("No se encontaron tareas");

        } else {
            System.out.println("Que tarea quiere marcar?");
            System.out.println("0- Volver al menú principal");
            ingresarId = Funciones.leerEntero(scanner, "Ingrese id:");

            if (ingresarId == 0){
                return;
            }

            Tarea t = listaTarea.get(ingresarId - 1);
            if (!t.getEstado()){
                t.marcarTarea();
                System.out.println("Se marcó la tarea");
            }
        }


    }
    public void listarTarea(List<Tarea> listaTarea){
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
