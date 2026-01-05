package club;

import java.util.ArrayList;

public class Socio {
    public enum Tipo {
        VIP,
        REGULAR
    }

    public final static double FONDOS_INICIALES_REGULARES = 50;
    public final static double FONDOS_INICIALES_VIP = 100;

    public final static double MONTO_MAXIMO_REGULARES = 1000;
    public final static double MONTO_MAXIMO_VIP = 5000;

    private String cedula;
    private String nombre;
    private double fondos;
    private Tipo tipoSubscripcion;
    private ArrayList<Factura> facturas;
    private ArrayList<String> autorizados;

    public Socio(String pCedula, String pNombre, Tipo pTipo) {
        cedula = pCedula;
        nombre = pNombre;
        tipoSubscripcion = pTipo;

        if (tipoSubscripcion == Tipo.VIP) {
            fondos = FONDOS_INICIALES_VIP;
        } else {
            fondos = FONDOS_INICIALES_REGULARES;
        }

        facturas = new ArrayList<>();
        autorizados = new ArrayList<>();
    }

    public String darNombre() {
        return nombre;
    }

    public String darCedula() {
        return cedula;
    }

    public double darFondos() {
        return fondos;
    }

    public Tipo darTipo() {
        return tipoSubscripcion;
    }

    public ArrayList<Factura> darFacturas() {
        return facturas;
    }

    public ArrayList<String> darAutorizados() {
        return autorizados;
    }

    private double totalFacturasPendientes() {
        double total = 0;
        for (Factura f : facturas) {
            total += f.darValor();
        }
        return total;
    }

    private double fondosDisponibles() {
        return fondos - totalFacturasPendientes();
    }

    private boolean existeAutorizado(String pNombreAutorizado) {
        for (String a : autorizados) {
            if (a.equals(pNombreAutorizado)) {
                return true;
            }
        }
        return false;
    }

    private boolean tieneFacturaAsociada(String pNombreAutorizado) {
        for (Factura factura : facturas) {
            if (factura.darNombre().equals(pNombreAutorizado)) {
                return true;
            }
        }
        return false;
    }

    public void aumentarFondos(double pFondos) throws ClubException {
        if (pFondos <= 0) {
            throw new ClubException("El valor a aumentar debe ser mayor que 0.");
        }

        if (tipoSubscripcion == Tipo.VIP && pFondos + fondos > MONTO_MAXIMO_VIP) {
            throw new ClubException("Con este monto se exceden los fondos máximos de un socio VIP.");
        }

        if (tipoSubscripcion == Tipo.REGULAR && pFondos + fondos > MONTO_MAXIMO_REGULARES) {
            throw new ClubException("Con este monto se exceden los fondos máximos de un socio regular.");
        }

        fondos += pFondos;
    }

    public void registrarConsumo(String pNombre, String pConcepto, double pValor) throws ClubException {
        boolean esSocio = pNombre != null && pNombre.equals(darNombre());
        boolean esAutorizado = pNombre != null && existeAutorizado(pNombre);

        if (!esSocio && !esAutorizado) {
            throw new ClubException("La persona no está autorizada para registrar consumos en esta cuenta.");
        }

        if (pConcepto == null || pConcepto.trim().isEmpty()) {
            throw new ClubException("Concepto inválido.");
        }

        if (pValor <= 0) {
            throw new ClubException("El valor del consumo debe ser mayor que 0.");
        }

        if (pValor > fondosDisponibles()) {
            throw new ClubException("El socio no posee fondos disponibles suficientes para este consumo.");
        }

        facturas.add(new Factura(pNombre, pConcepto, pValor));
    }

    public void agregarAutorizado(String pNombreAutorizado) throws ClubException {
        if (pNombreAutorizado == null || pNombreAutorizado.trim().isEmpty()) {
            throw new ClubException("Nombre inválido.");
        }

        if (pNombreAutorizado.equals(darNombre())) {
            throw new ClubException("No puede agregar el socio como autorizado.");
        }

        if (fondosDisponibles() <= 0) {
            throw new ClubException("El socio no tiene fondos disponibles para financiar un nuevo autorizado.");
        }

        if (existeAutorizado(pNombreAutorizado)) {
            throw new ClubException("El autorizado ya existe.");
        }

        autorizados.add(pNombreAutorizado);
    }

    public void eliminarAutorizado(String pNombreAutorizado) throws ClubException {
        if (pNombreAutorizado == null || pNombreAutorizado.trim().isEmpty()) {
            throw new ClubException("Nombre inválido.");
        }

        if (tieneFacturaAsociada(pNombreAutorizado)) {
            throw new ClubException(pNombreAutorizado + " tiene una factura sin pagar a su nombre.");
        }

        boolean removio = autorizados.remove(pNombreAutorizado);
        if (!removio) {
            throw new ClubException("El autorizado no existe.");
        }
    }

    public void pagarFactura(int pIndiceFactura) throws ClubException {
        if (pIndiceFactura < 0 || pIndiceFactura >= facturas.size()) {
            throw new ClubException("Índice de factura inválido.");
        }

        Factura factura = facturas.get(pIndiceFactura);

        if (factura.darValor() > fondos) {
            throw new ClubException("El socio no posee fondos suficientes para pagar esta factura.");
        }

        fondos -= factura.darValor();
        facturas.remove(pIndiceFactura);
    }

    @Override
    public String toString() {
        return cedula + " - " + nombre;
    }
}
