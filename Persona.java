package exameninterfaz;

import java.util.ArrayList;
import java.util.List;

public class Persona {
    private String nombre;
    private String documento;
    private String telefono;
    private String correo;
    private String ciudad;
    private List<String> transacciones;

    public Persona(String nombre, String documento, String telefono, String correo, String ciudad, List<String> transacciones) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.ciudad = ciudad;
        this.transacciones = (transacciones != null) ? new ArrayList<>(transacciones) : new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public List<String> getTransacciones() { return transacciones; }

    public String toDetalles() {
        return "Nombre: " + nombre + "\n"
             + "Documento: " + documento + "\n"
             + "Teléfono: " + telefono + "\n"
             + "Correo: " + correo + "\n"
             + "Ciudad: " + ciudad;
    }

    public String toResumen() {
        int totalMovimientos = transacciones.size();
        return "Cliente: " + nombre + "\n"
             + "ID: " + documento + "\n"
             + "Ubicación: " + ciudad + "\n"
             + "Movimientos: " + totalMovimientos;
    }

    public String toHistorialTexto() {
        if (transacciones.isEmpty()) {
            return "Sin transacciones registradas.";
        }
        StringBuilder sb = new StringBuilder();
        for (String tx : transacciones) {
            sb.append("• ").append(tx).append("\n\n");
        }
        return sb.toString().trim();
    }

    @Override
    public String toString() {
        return "- " + nombre;
    }
}
