package club;

public class Factura {
    private String nombre;
    private String concepto;
    private double valor;

    public Factura(String pNombre, String pConcepto, double pValor) {
        nombre = pNombre;
        concepto = pConcepto;
        valor = pValor;
    }

    public String darNombre() {
        return nombre;
    }

    public String darConcepto() {
        return concepto;
    }

    public double darValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Factura{nombre='" + nombre + "', concepto='" + concepto + "', valor=" + valor + "}";
    }
}
