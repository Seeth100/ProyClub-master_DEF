package club;

import java.util.ArrayList;

public class Club {
    public final static int MAXIMO_VIP = 3;

    private ArrayList<Socio> socios;

    public Club() {
        socios = new ArrayList<>();
    }

    public ArrayList<Socio> darSocios() {
        return socios;
    }

    public void afiliarSocio(String pCedula, String pNombre, Socio.Tipo pTipo) throws ClubException {
        if (pCedula == null || pCedula.trim().isEmpty()) {
            throw new ClubException("Cédula inválida.");
        }
        if (pNombre == null || pNombre.trim().isEmpty()) {
            throw new ClubException("Nombre inválido.");
        }

        if (pTipo == Socio.Tipo.VIP && contarSociosVIP() >= MAXIMO_VIP) {
            throw new ClubException("El club no acepta más socios VIP.");
        }

        if (buscarSocio(pCedula) != null) {
            throw new ClubException("Ya existe un socio con esa cédula.");
        }

        socios.add(new Socio(pCedula, pNombre, pTipo));
    }

    public Socio buscarSocio(String pCedulaSocio) {
        for (Socio s : socios) {
            if (s.darCedula().equals(pCedulaSocio)) {
                return s;
            }
        }
        return null;
    }

    public int contarSociosVIP() {
        int conteo = 0;
        for (Socio socio : socios) {
            if (socio.darTipo() == Socio.Tipo.VIP) {
                conteo++;
            }
        }
        return conteo;
    }

    public ArrayList<String> darAutorizadosSocio(String pCedulaSocio) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }

        ArrayList<String> autorizados = new ArrayList<>();
        // Incluye al socio + sus autorizados
        autorizados.add(s.darNombre());
        autorizados.addAll(s.darAutorizados());
        return autorizados;
    }

    public void agregarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }
        s.agregarAutorizado(pNombreAutorizado);
    }

    public void eliminarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }
        s.eliminarAutorizado(pNombreAutorizado);
    }

    public void registrarConsumo(String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }
        s.registrarConsumo(pNombreCliente, pConcepto, pValor);
    }

    public ArrayList<Factura> darFacturasSocio(String pCedulaSocio) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }
        return s.darFacturas();
    }

    public void pagarFacturaSocio(String pCedulaSocio, int pFacturaIndice) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }
        s.pagarFactura(pFacturaIndice);
    }

    public void aumentarFondosSocio(String pCedulaSocio, double pValor) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("El socio no existe.");
        }
        s.aumentarFondos(pValor);
    }

    public double totalConsumosSocio(String pCedulaSocio) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new ClubException("No existe socio con la cédula: " + pCedulaSocio);
        }

        double total = 0;
        for (Factura f : s.darFacturas()) {
            total += f.darValor();
        }
        return total;
    }

    public boolean sePuedeEliminarSocio(String pCedulaSocio) throws ClubException {
        Socio s = buscarSocio(pCedulaSocio);

        if (s == null) {
            throw new ClubException("No existe un socio con la cédula recibida.");
        }

        if (s.darTipo() == Socio.Tipo.VIP) {
            throw new ClubException("No se pueden eliminar socios de tipo VIP.");
        }

        if (!s.darFacturas().isEmpty()) {
            throw new ClubException("No se puede eliminar el socio: tiene facturas pendientes de pago.");
        }

        if (s.darAutorizados().size() > 1) {
            throw new ClubException("No se puede eliminar el socio: tiene más de un autorizado.");
        }

        return true;
    }
}

