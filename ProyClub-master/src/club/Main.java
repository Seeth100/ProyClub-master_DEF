package club;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Club c = new Club();
        int op;

        do {
            System.out.println("\n1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio.");
            System.out.println("5. Aumentar fondos de la cuenta de un socio.");
            System.out.println("6. Consultar total de consumos (facturas pendientes) de un socio.");
            System.out.println("7. Consultar si se puede eliminar un socio.");
            System.out.println("8. Eliminar una persona autorizada de un socio.");
            System.out.println("9. Salir");
            System.out.print("Ingrese una opcion: ");
            op = leerEntero(sc);

            switch (op) {
                case 1: {
                    try {
                        System.out.print("Cédula: ");
                        String cedula = sc.next();
                        System.out.print("Nombre: ");
                        String nombre = sc.next();

                        Socio.Tipo tipo = leerTipo(sc);
                        c.afiliarSocio(cedula, nombre, tipo);

                        System.out.println("Socio afiliado correctamente.");
                    } catch (ClubException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 2: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();
                        System.out.print("Nombre del autorizado: ");
                        String nombreAut = sc.next();

                        c.agregarAutorizadoSocio(cedula, nombreAut);
                        System.out.println("Autorizado registrado correctamente.");
                    } catch (ClubException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 3: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();

                        ArrayList<Factura> facturas = c.darFacturasSocio(cedula);
                        if (facturas.isEmpty()) {
                            System.out.println("No hay facturas registradas para este socio.");
                            break;
                        }

                        System.out.println("Facturas pendientes:");
                        imprimirFacturas(facturas);

                        System.out.print("Índice de la factura a pagar: ");
                        int idx = leerEntero(sc);

                        c.pagarFacturaSocio(cedula, idx);
                        System.out.println("Factura pagada correctamente.");
                    } catch (ClubException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 4: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();

                        System.out.println("Autorizados (incluye al socio):");
                        ArrayList<String> autorizados = c.darAutorizadosSocio(cedula);
                        for (String a : autorizados) {
                            System.out.println("- " + a);
                        }

                        System.out.print("Nombre de quien realizó el consumo: ");
                        String nombreCliente = sc.next();
                        System.out.print("Concepto: ");
                        String concepto = sc.next();
                        System.out.print("Valor: ");
                        double valor = leerDouble(sc);

                        c.registrarConsumo(cedula, nombreCliente, concepto, valor);
                        System.out.println("Consumo registrado correctamente.");
                    } catch (ClubException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 5: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();
                        System.out.print("Valor a adicionar: ");
                        double valor = leerDouble(sc);

                        c.aumentarFondosSocio(cedula, valor);
                        System.out.println("Fondos aumentados correctamente.");
                    } catch (ClubException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 6: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();

                        double total = c.totalConsumosSocio(cedula);
                        System.out.println("Total de consumos (facturas pendientes): " + total);
                    } catch (ClubException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                } break;

                case 7: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();

                        boolean puede = c.sePuedeEliminarSocio(cedula);
                        System.out.println("¿Se puede eliminar el socio? " + puede);
                    } catch (ClubException e) {
                        System.out.println("No se puede eliminar: " + e.getMessage());
                    }
                } break;

                case 8: {
                    try {
                        System.out.print("Cédula del socio: ");
                        String cedula = sc.next();
                        System.out.print("Nombre del autorizado a eliminar: ");
                        String nombreAut = sc.next();

                        c.eliminarAutorizadoSocio(cedula, nombreAut);
                        System.out.println("Autorizado eliminado correctamente.");
                    } catch (ClubException e) {
                        System.out.println("No se pudo eliminar el autorizado: " + e.getMessage());
                    }
                } break;

                case 9:
                    System.out.println("Gracias.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 9);

        sc.close();
    }

    private static Socio.Tipo leerTipo(Scanner sc) {
        while (true) {
            System.out.print("Tipo de suscripción (1=VIP, 2=REGULAR): ");
            String t = sc.next();
            if ("1".equals(t)) return Socio.Tipo.VIP;
            if ("2".equals(t)) return Socio.Tipo.REGULAR;
            System.out.println("Opción inválida. Intente de nuevo.");
        }
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.next());
            } catch (Exception e) {
                System.out.print("Valor inválido. Ingrese un entero: ");
            }
        }
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.next());
            } catch (Exception e) {
                System.out.print("Valor inválido. Ingrese un número: ");
            }
        }
    }

    private static void imprimirFacturas(ArrayList<Factura> facturas) {
        for (int i = 0; i < facturas.size(); i++) {
            System.out.println(i + ": " + facturas.get(i));
        }
    }
}

