package com.yolpactli;

import com.yolpactli.excepciones.DatoInvalidoException;
import com.yolpactli.modelo.*;
import com.yolpactli.modelo.enums.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Punto de entrada del proyecto YOLPACTLI.
 *
 * Este Main funciona con listas EN MEMORIA (no requiere conexion a MySQL)
 * para que el menu se pueda correr y probar de inmediato, sin depender
 * de tener la base de datos configurada. Cuando el equipo conecte
 * ConexionBD, los mismos objetos que aqui se crean se pueden guardar
 * con los DAO de la carpeta "dao" (ver AlumnoDAO.insertar(alumno), etc.).
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    // "Base de datos" en memoria, solo para poder correr el menu sin MySQL
    private static final List<Usuario> usuarios = new ArrayList<>();
    private static final List<RegistroEmocional> registrosEmocionales = new ArrayList<>();
    private static final List<RegistroHabitos> registrosHabitos = new ArrayList<>();
    private static final List<Objetivo> objetivos = new ArrayList<>();

    private static int contadorId = 1;

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("   YOLPACTLI - Bienestar Estudiantil");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Elige una opcion: ");

            // MANEJO DE ERRORES: cada opcion se ejecuta dentro de un try-catch
            // para que un dato invalido no tumbe el programa completo.
            try {
                switch (opcion) {
                    case 1:
                        registrarAlumno();
                        break;
                    case 2:
                        registrarMaestroTutor();
                        break;
                    case 3:
                        registrarAdministrador();
                        break;
                    case 4:
                        listarUsuarios();
                        break;
                    case 5:
                        registrarEmocion();
                        break;
                    case 6:
                        verHistorialEmocional();
                        break;
                    case 7:
                        registrarHabito();
                        break;
                    case 8:
                        crearObjetivo();
                        break;
                    case 9:
                        listarObjetivos();
                        break;
                    case 0:
                        salir = true;
                        System.out.println("Hasta luego.");
                        break;
                    default:
                        System.out.println("Opcion no valida, intenta de nuevo.");
                }
            } catch (DatoInvalidoException | IllegalArgumentException e) {
                // Excepciones de validacion lanzadas por los setters del modelo
                System.out.println("ERROR DE VALIDACION: " + e.getMessage());
            } catch (Exception e) {
                // Cualquier otro error inesperado (no se cae el programa)
                System.out.println("Ocurrio un error inesperado: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void mostrarMenu() {
        System.out.println("---- MENU PRINCIPAL ----");
        System.out.println("1. Registrar alumno");
        System.out.println("2. Registrar maestro tutor");
        System.out.println("3. Registrar administrador");
        System.out.println("4. Listar usuarios registrados");
        System.out.println("5. Registrar emocion de un alumno");
        System.out.println("6. Ver historial emocional de un alumno");
        System.out.println("7. Registrar habito de un alumno");
        System.out.println("8. Crear objetivo para un alumno");
        System.out.println("9. Listar objetivos de un alumno");
        System.out.println("0. Salir");
    }

    // ---------------- Usuarios (demuestra HERENCIA + POLIMORFISMO) ----------------

    private static void registrarAlumno() {
        System.out.println("--- Registrar alumno ---");
        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");
        String correo = leerTexto("Correo: ");
        String password = leerTexto("Password (min. 8 caracteres): ");
        String matricula = leerTexto("Matricula: ");
        String carrera = leerTexto("Carrera: ");
        int cuatrimestre = leerEntero("Cuatrimestre (1-12): ");

        // El constructor de Alumno llama a los setters de Alumno, Usuario y Persona;
        // si algun dato es invalido, aqui se lanza la excepcion que atrapa el catch de main().
        Alumno alumno = new Alumno(nombre, apellidos, correo, password, matricula, carrera, cuatrimestre);
        alumno.setId(contadorId++);
        alumno.setVerificado(true);
        usuarios.add(alumno);

        System.out.println("Alumno registrado correctamente:");
        System.out.println(alumno); // usa toString() -> llama a los getters
    }

    private static void registrarMaestroTutor() {
        System.out.println("--- Registrar maestro tutor ---");
        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");
        String correo = leerTexto("Correo: ");
        String password = leerTexto("Password (min. 8 caracteres): ");
        String numeroEmpleado = leerTexto("Numero de empleado: ");
        String departamento = leerTexto("Departamento: ");

        MaestroTutor maestro = new MaestroTutor(nombre, apellidos, correo, password, numeroEmpleado, departamento);
        maestro.setId(contadorId++);
        maestro.setVerificado(true);
        usuarios.add(maestro);

        System.out.println("Maestro tutor registrado correctamente:");
        System.out.println(maestro);
    }

    private static void registrarAdministrador() {
        System.out.println("--- Registrar administrador ---");
        String nombre = leerTexto("Nombre: ");
        String apellidos = leerTexto("Apellidos: ");
        String correo = leerTexto("Correo: ");
        String password = leerTexto("Password (min. 8 caracteres): ");

        Administrador admin = new Administrador(nombre, apellidos, correo, password);
        admin.setId(contadorId++);
        admin.setVerificado(true);
        usuarios.add(admin);

        System.out.println("Administrador registrado correctamente:");
        System.out.println(admin);
    }

    private static void listarUsuarios() {
        System.out.println("--- Usuarios registrados (" + usuarios.size() + ") ---");
        if (usuarios.isEmpty()) {
            System.out.println("Aun no hay usuarios registrados.");
            return;
        }
        // POLIMORFISMO: cada elemento es un Usuario (Alumno, MaestroTutor o Administrador),
        // pero toString() y getDescripcionRol() ejecutan la version de CADA subclase.
        for (Usuario u : usuarios) {
            System.out.println("- " + u);
            System.out.println("  Rol detallado: " + u.getDescripcionRol());
        }
    }

    // ---------------- Bienestar (registros del alumno) ----------------

    private static void registrarEmocion() {
        System.out.println("--- Registrar emocion ---");
        int idAlumno = leerEntero("Id del alumno: ");
        System.out.println("Animo disponible: MUY_FELIZ, FELIZ, NEUTRAL, TRISTE, MUY_TRISTE");
        Animo animo = Animo.valueOf(leerTexto("Animo: ").toUpperCase());
        int estres = leerEntero("Nivel de estres (1-10): ");
        int ansiedad = leerEntero("Nivel de ansiedad (1-10): ");
        int motivacion = leerEntero("Nivel de motivacion (1-10): ");
        int energia = leerEntero("Nivel de energia (1-10): ");

        RegistroEmocional r = new RegistroEmocional(idAlumno, animo, estres, ansiedad, motivacion, energia);
        r.setIdRegistro(contadorId++);
        registrosEmocionales.add(r);

        System.out.println("Registro guardado:");
        System.out.println(r);
    }

    private static void verHistorialEmocional() {
        int idAlumno = leerEntero("Id del alumno: ");
        System.out.println("--- Historial emocional del alumno " + idAlumno + " ---");
        boolean encontrado = false;
        for (RegistroEmocional r : registrosEmocionales) {
            if (r.getIdAlumno() == idAlumno) {
                System.out.println(r);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Este alumno no tiene registros todavia.");
        }
    }

    private static void registrarHabito() {
        System.out.println("--- Registrar habitos del dia ---");
        int idAlumno = leerEntero("Id del alumno: ");
        double horasSueno = leerDouble("Horas de sueno: ");
        double aguaLitros = leerDouble("Litros de agua: ");
        int comidas = leerEntero("Numero de comidas: ");

        RegistroHabitos h = new RegistroHabitos(idAlumno, horasSueno, aguaLitros, comidas, LocalDate.now());
        h.setIdHabito(contadorId++);
        registrosHabitos.add(h);

        System.out.println("Habito guardado:");
        System.out.println(h);
    }

    private static void crearObjetivo() {
        System.out.println("--- Crear objetivo ---");
        int idAlumno = leerEntero("Id del alumno: ");
        String titulo = leerTexto("Titulo del objetivo: ");
        System.out.println("Categorias: SUENO, HIDRATACION, EJERCICIO, ESTUDIO, ESTRES, MEDITACION");
        CategoriaObjetivo categoria = CategoriaObjetivo.valueOf(leerTexto("Categoria: ").toUpperCase());

        Objetivo o = new Objetivo(idAlumno, titulo, LocalDate.now(), categoria);
        o.setIdObjetivo(contadorId++);
        objetivos.add(o);

        System.out.println("Objetivo creado:");
        System.out.println(o);
    }

    private static void listarObjetivos() {
        int idAlumno = leerEntero("Id del alumno: ");
        System.out.println("--- Objetivos del alumno " + idAlumno + " ---");
        boolean encontrado = false;
        for (Objetivo o : objetivos) {
            if (o.getIdAlumno() == idAlumno) {
                System.out.println(o);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Este alumno no tiene objetivos todavia.");
        }
    }

    // ---------------- Utilidades de lectura de consola (con manejo de errores) ----------------

    private static String leerTexto(String etiqueta) {
        System.out.print(etiqueta);
        return sc.nextLine();
    }

    private static int leerEntero(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            try {
                int valor = Integer.parseInt(sc.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Por favor escribe un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor escribe un numero valido (ej. 7.5).");
            }
        }
    }
}
