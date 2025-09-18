/*Samuel Rincon Rodriguez y Marco Rodriguez */
import java.util.Scanner;

public class Arreglo {
    public static void main(String[] args) {
        Usuario[] usuarios = new Usuario[30];
        boolean ACTIVO = true;
        Scanner datos = new Scanner(System.in);
        int totalUsuarios = 0;
        char opcion;
        int posEditar;
        int posBorrar;
        char subopcion;

        while (ACTIVO) {
            opcion = menu();
            switch (opcion) {
                case '1':
                    if (totalUsuarios < 30) {
                        System.out.println("Escriba el nombre de usuario:");
                        String nombre = datos.nextLine();

                        System.out.println("Escriba el salario del usuario:");
                        float salario = datos.nextFloat();
                        datos.nextLine();

                        System.out.println("Escriba el sexo del usuario (M/F):");
                        char sexo = datos.nextLine().charAt(0);

                        System.out.println("Escriba el cargo del usuario:");
                        String cargo = datos.nextLine();

                        usuarios[totalUsuarios] = new Usuario(nombre, salario, sexo, cargo);
                        totalUsuarios++;
                    } else {
                        System.out.println("No se pueden agregar más usuarios (máximo 30).");
                    }
                    break;

                case '2':
                    if (totalUsuarios == 0) {
                        System.out.println("No hay usuarios registrados.");
                    } else {
                        for (int i = 0; i < totalUsuarios; i++) {
                            System.out.println("\n Usuario #" + i);
                            System.out.println(usuarios[i]);
                        }
                    }
                    break;

                case '3':
                    if (totalUsuarios == 0) {
                        System.out.println("No hay usuarios para editar.");
                    } else {
                        System.out.println("Ingrese la posición del usuario a editar (0 - " + (totalUsuarios - 1) + "):");
                        posEditar = datos.nextInt();
                        datos.nextLine();

                        if (posEditar >= 0 && posEditar < totalUsuarios) {
                            subopcion = editar();
                            if (subopcion == '1') {
                                System.out.println("Nuevo nombre:");
                                usuarios[posEditar].setNombre(datos.nextLine());
                            } else if (subopcion == '2') {
                                System.out.println("Nuevo salario:");
                                usuarios[posEditar].setSalario(datos.nextFloat());
                                datos.nextLine();
                            } else if (subopcion == '3') {
                                System.out.println("Nuevo sexo (M/F):");
                                usuarios[posEditar].setSexo(datos.nextLine().charAt(0));
                            } else if (subopcion == '4') {
                                System.out.println("Nuevo cargo:");
                                usuarios[posEditar].setCargo(datos.nextLine());
                            } else {
                                System.out.println("Edición cancelada.");
                            }
                        } else {
                            System.out.println("Posición inválida.");
                        }
                    }
                    break;

                case '4':
                    if (totalUsuarios == 0) {
                        System.out.println("No hay usuarios para borrar.");
                    } else {
                        System.out.println("Ingrese la posición del usuario a borrar (0 - " + (totalUsuarios - 1) + "):");
                        posBorrar = datos.nextInt();
                        datos.nextLine();

                        if (posBorrar >= 0 && posBorrar < totalUsuarios) {
                            for (int i = posBorrar; i < totalUsuarios - 1; i++) {
                                usuarios[i] = usuarios[i + 1];
                            }
                            usuarios[totalUsuarios - 1] = null;
                            totalUsuarios--;
                            System.out.println("Usuario borrado.");
                        } else {
                            System.out.println("Posición inválida.");
                        }
                    }
                    break;

                case '5':
                    ACTIVO = false;
                    break;

                default:
                    System.out.println("Opción no reconocida.");
            }
        }

        datos.close();
    }

    public static char menu() {
        Scanner input = new Scanner(System.in);
        System.out.println("-----------------------");
        System.out.println("|       Menu          |");
        System.out.println("| 1 - Crear usuario   |");
        System.out.println("| 2 - Ver usuarios    |");
        System.out.println("| 3 - Editar usuario  |");
        System.out.println("| 4 - Borrar usuario  |");
        System.out.println("| 5 - Terminar        |");
        System.out.println("-----------------------");
        System.out.print("Opcion: ");
        String entrada = input.nextLine();
        return entrada.charAt(0);
    }

    public static char editar() {
        Scanner input = new Scanner(System.in);
        System.out.println("-----------------------");
        System.out.println("|   Editar usuario    |");
        System.out.println("| 1 - Nombre          |");
        System.out.println("| 2 - Salario         |");
        System.out.println("| 3 - Sexo            |");
        System.out.println("| 4 - Cargo           |");
        System.out.println("| 5 - Cancelar        |");
        System.out.println("-----------------------");
        System.out.print("Opcion: ");
        String entrada = input.nextLine();
        return entrada.charAt(0);
    }
}