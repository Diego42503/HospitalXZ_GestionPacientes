package modelo;

public class Paciente {
    // 1. ATRIBUTOS PRIVADOS (encapsulamiento)
    private String idDocumento;
    private String nombreCompleto;
    private String tipoSangre;
    private String telefono;
    private String alergias;

    // 2. CONSTRUCTOR (usa los setters para validar desde el inicio)
    public Paciente(String idDocumento, String nombreCompleto, String tipoSangre, String telefono, String alergias) {
        this.setIdDocumento(idDocumento);
        this.setNombreCompleto(nombreCompleto);
        this.setTipoSangre(tipoSangre);
        this.setTelefono(telefono);
        this.setAlergias(alergias);
    }

    // 3. GETTERS (solo lectura pública)
    public String getIdDocumento() { return idDocumento; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getTipoSangre() { return tipoSangre; }
    public String getTelefono() { return telefono; }
    public String getAlergias() { return alergias; }

    // 4. SETTERS CON VALIDACIÓN (aquí evitas datos corruptos)
    public void setIdDocumento(String idDocumento) {
        if (idDocumento == null || idDocumento.trim().isEmpty()) {
            throw new IllegalArgumentException(" El ID es obligatorio");
        }
        this.idDocumento = idDocumento.trim();
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().length() < 3) {
            throw new IllegalArgumentException(" El nombre debe tener al menos 3 letras");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public void setTipoSangre(String tipoSangre) {
        String t = tipoSangre.trim().toUpperCase();
        if (!t.matches("(A|B|AB|O)[+-]")) {
            throw new IllegalArgumentException(" Tipo de sangre inválido. Ej: O+, AB-");
        }
        this.tipoSangre = t;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("\\d{9}")) {
            throw new IllegalArgumentException(" Teléfono debe tener 9 dígitos numéricos");
        }
        this.telefono = telefono.trim();
    }

    public void setAlergias(String alergias) {
        this.alergias = (alergias == null || alergias.trim().isEmpty()) ? "Ninguna" : alergias.trim();
    }

    @Override
    public String toString() {
        return "ID: " + idDocumento + " | Nombre: " + nombreCompleto + 
               " | Sangre: " + tipoSangre + " | Tel: " + telefono + " | Alergias: " + alergias;
    }
}