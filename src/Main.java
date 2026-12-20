import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Tarea> listaTareas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcionSeleccionada;

        FuncionesArrayList funcionesLista = new FuncionesArrayList();

        do {
            System.out.println("Lista de Tareas");

            System.out.println("1- Agregar tarea");
            System.out.println("2- Editar tarea");
            System.out.println("3- Eliminar tarea");
            System.out.println("4- Marcar tarea");
            System.out.println("5- Listar tareas");
            System.out.println("6- Salir");

            opcionSeleccionada = Integer.parseInt(scanner.nextLine()); //Para evitar el salto de linea del nextInt().

            switch (opcionSeleccionada){
                case 1:
                    funcionesLista.agregarTarea(scanner, listaTareas);
                    break;
                case 2:
                    funcionesLista.editarTarea(scanner, listaTareas);
                    break;
                case 3:
                    funcionesLista.eliminarTarea(scanner, listaTareas);
                    break;
                case 4:
                    funcionesLista.marcarTarea(scanner, listaTareas);
                    break;
                case 5:
                    funcionesLista.listarTarea(listaTareas);
                    break;
            }

        } while (opcionSeleccionada != 6);
    }
}