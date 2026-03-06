import java.util.*;

void main() {

    Scanner teclado = new Scanner(System.in);
    ArrayList<Personaje> lstPersonajes = new ArrayList<>();
    int opc;
    String nombreB;

    do {

        System.out.println("""
                Menu
                    1. Mostrar estado inicial
                    2. Crear personajes
                    3. Buscar
                    4. Ganar experiencia
                    5. Subir nivel
                    6. Aplicar daño
                    7. Curar
                    8. Mostrar estado final
                    9. Salir
                """);

        opc = teclado.nextInt();

        switch (opc) {

            case 1:

                for (Personaje p : lstPersonajes) {
                    System.out.println(p.mostrarEstado());
                }

                break;

            case 2:

                System.out.print("Nombre: ");
                String nombre = teclado.next();

                System.out.print("Nivel: ");
                int nivel = teclado.nextInt();

                System.out.print("Experiencia: ");
                int experiencia = teclado.nextInt();

                System.out.print("Vida: ");
                int vida = teclado.nextInt();

                System.out.print("¿Está vivo? (true/false): ");
                boolean vivo = teclado.nextBoolean();

                Personaje per = new Personaje(nombre, nivel, experiencia, vida, vivo);
                lstPersonajes.add(per);

                System.out.println("Personaje creado.");
                break;

            case 3:

                System.out.println("Ingrese nombre a buscar:");
                nombreB = teclado.next();

                Personaje personaje = null;

                for (Personaje p : lstPersonajes) {
                    if (p.getNombre().equalsIgnoreCase(nombreB)) {
                        personaje = p;
                    }
                }

                if (personaje != null)
                    System.out.println(personaje.mostrarEstado());

                break;

            case 4:

                System.out.println("Ingrese nombre:");
                nombreB = teclado.next();

                for (Personaje p : lstPersonajes) {

                    if (p.getNombre().equalsIgnoreCase(nombreB)) {

                        System.out.println("Antes:");
                        System.out.println(p.mostrarEstado());

                        p.ganarExperiencia();

                        System.out.println("Después:");
                        System.out.println(p.mostrarEstado());
                    }
                }

                break;

            case 5:

                System.out.println("Ingrese nombre:");
                nombreB = teclado.next();

                for (Personaje p : lstPersonajes) {

                    if (p.getNombre().equalsIgnoreCase(nombreB)) {

                        System.out.println("Antes:");
                        System.out.println(p.mostrarEstado());

                        p.subirNivel();

                        System.out.println("Después:");
                        System.out.println(p.mostrarEstado());
                    }
                }

                break;

            case 6:

                System.out.println("Ingrese nombre:");
                nombreB = teclado.next();

                for (Personaje p : lstPersonajes) {

                    if (p.getNombre().equalsIgnoreCase(nombreB)) {

                        System.out.println("Antes:");
                        System.out.println(p.mostrarEstado());

                        p.recibirDanio();

                        System.out.println("Después:");
                        System.out.println(p.mostrarEstado());
                    }
                }

                break;

            case 7:

                System.out.println("Ingrese nombre:");
                nombreB = teclado.next();

                for (Personaje p : lstPersonajes) {

                    if (p.getNombre().equalsIgnoreCase(nombreB)) {

                        System.out.println("Antes:");
                        System.out.println(p.mostrarEstado());

                        p.curarse();

                        System.out.println("Después:");
                        System.out.println(p.mostrarEstado());
                    }
                }

                break;

            case 8:

                for (Personaje p : lstPersonajes) {
                    System.out.println(p.mostrarEstado());
                }

                break;

            case 9:

                System.out.println("Saliendo...");
                break;

            default:
                System.out.println("Opción incorrecta");
        }

    } while (opc != 9);

}
