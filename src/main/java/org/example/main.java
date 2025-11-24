package org.example;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumpleRepo repo = new cumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println(Constantes.MENU_TITULO);
            System.out.println(Constantes.MENU_OPCION_1);
            System.out.println(Constantes.MENU_OPCION_2);
            System.out.println(Constantes.MENU_OPCION_3);
            System.out.println(Constantes.MENU_OPCION_4);
            System.out.println(Constantes.MENU_OPCION_5);
            System.out.println(Constantes.MENU_OPCION_6);

            String opcion = sc.nextLine();

            switch (opcion) {
                case Constantes.OPCION_LISTAR:
                    for (cumpleAgenda c : repo.GetLista()) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case Constantes.OPCION_BUSCAR_DIA:
                    System.out.print(Constantes.INPUT_DIA);
                    int dia = Integer.parseInt(sc.nextLine());
                    for (cumpleAgenda c : repo.BuscarPorDia(dia)) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case Constantes.OPCION_BUSCAR_NOMBRE:
                    System.out.print(Constantes.INPUT_NOMBRE);
                    cumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
                    if (c != null) System.out.println(c.GetNombre());
                    break;

                case "4":
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Día: ");
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print("Mes: ");
                    int m = Integer.parseInt(sc.nextLine());
                    repo.AddCumple(new cumpleAgenda(nombre, d, m));
                    break;

                case "5":
                    System.out.print("Eliminar nombre: ");
                    repo.EliminarPorNombre(sc.nextLine());
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
