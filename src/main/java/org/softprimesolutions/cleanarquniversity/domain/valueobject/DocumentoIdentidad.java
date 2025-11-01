package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value Object para Documento de Identidad
 * Valida documentos de identidad según las reglas de RENIEC Perú
 */
public class DocumentoIdentidad {

    // DNI: 8 dígitos numéricos exactos (RENIEC)
    private static final Pattern DNI_PATTERN = Pattern.compile("^\\d{8}$");

    // Carnet de Extranjería: 9 dígitos numéricos exactos (Migraciones Perú)
    private static final Pattern CARNET_EXTRANJERIA_PATTERN = Pattern.compile("^\\d{9}$");

    // Pasaporte peruano: 9 caracteres alfanuméricos (Letra + 8 dígitos o similar)
    private static final Pattern PASAPORTE_PATTERN = Pattern.compile("^[A-Z0-9]{9}$");

    private final String numero;
    private final TipoDocumento tipo;

    public DocumentoIdentidad(String numero, TipoDocumento tipo) {
        if (numero == null || numero.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de documento no puede ser nulo o vacío");
        }

        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de documento no puede ser nulo");
        }

        String trimmedNumero = numero.trim().toUpperCase();

        // Validar longitud máxima general
        if (trimmedNumero.length() > 15) {
            throw new IllegalArgumentException(
                "El número de documento no puede tener más de 15 caracteres: " + numero
            );
        }

        validarFormato(trimmedNumero, tipo);

        this.numero = trimmedNumero;
        this.tipo = tipo;
    }

    /**
     * Constructor alternativo que acepta el tipo de documento como String
     * Útil para DTOs que vienen de la capa de presentación
     */
    public DocumentoIdentidad(String tipoDocumentoStr, String numero) {
        this(numero, parseTipoDocumento(tipoDocumentoStr));
    }

    private static TipoDocumento parseTipoDocumento(String tipoStr) {
        if (tipoStr == null || tipoStr.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de documento no puede ser nulo o vacío");
        }

        String upperTipo = tipoStr.trim().toUpperCase();

        // Intentar por ID
        for (TipoDocumento tipo : TipoDocumento.values()) {
            if (tipo.getId().equals(tipoStr) || tipo.getSigla().equals(upperTipo) || tipo.name().equals(upperTipo)) {
                return tipo;
            }
        }

        throw new IllegalArgumentException("Tipo de documento no válido: " + tipoStr);
    }

    private void validarFormato(String numero, TipoDocumento tipo) {
        switch (tipo) {
            case DNI:
                if (!DNI_PATTERN.matcher(numero).matches()) {
                    throw new IllegalArgumentException(
                        "El DNI debe tener exactamente 8 dígitos numéricos (RENIEC). Valor recibido: " + numero
                    );
                }
                break;

            case CARNET_EXTRANJERIA:
                if (!CARNET_EXTRANJERIA_PATTERN.matcher(numero).matches()) {
                    throw new IllegalArgumentException(
                        "El Carnet de Extranjería debe tener exactamente 9 dígitos numéricos (Migraciones). Valor recibido: " + numero
                    );
                }
                break;

            case PASAPORTE:
                if (!PASAPORTE_PATTERN.matcher(numero).matches()) {
                    throw new IllegalArgumentException(
                        "El Pasaporte debe tener exactamente 9 caracteres alfanuméricos. Valor recibido: " + numero
                    );
                }
                break;

            default:
                throw new IllegalArgumentException("Tipo de documento no soportado: " + tipo);
        }
    }

    public String getNumero() {
        return numero;
    }

    public TipoDocumento getTipo() {
        return tipo;
    }

    public String getTipoDocumentoId() {
        return tipo.getId();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DocumentoIdentidad that = (DocumentoIdentidad) o;
        return Objects.equals(numero, that.numero) && tipo == that.tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero, tipo);
    }

    @Override
    public String toString() {
        return tipo.getSigla() + ": " + numero;
    }

    /**
     * Enumeración para los tipos de documento de identidad
     * Coincide con la tabla tipo_documento en la base de datos
     * Validaciones según normativa peruana (RENIEC, Migraciones)
     */
    public enum TipoDocumento {
        DNI("1", "DNI", "Documento Nacional de Identidad", "8 dígitos numéricos"),
        CARNET_EXTRANJERIA("2", "CE", "Carnet de Extranjería", "9 dígitos numéricos"),
        PASAPORTE("3", "PAS", "Pasaporte", "9 caracteres alfanuméricos");

        private final String id;
        private final String sigla;
        private final String descripcion;
        private final String formato;

        TipoDocumento(String id, String sigla, String descripcion, String formato) {
            this.id = id;
            this.sigla = sigla;
            this.descripcion = descripcion;
            this.formato = formato;
        }

        public String getId() {
            return id;
        }

        public String getSigla() {
            return sigla;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public String getFormato() {
            return formato;
        }

        public static TipoDocumento fromId(String id) {
            for (TipoDocumento tipo : values()) {
                if (tipo.id.equals(id)) {
                    return tipo;
                }
            }
            throw new IllegalArgumentException("ID de tipo de documento no válido: " + id);
        }

        public static TipoDocumento fromSigla(String sigla) {
            for (TipoDocumento tipo : values()) {
                if (tipo.sigla.equalsIgnoreCase(sigla)) {
                    return tipo;
                }
            }
            throw new IllegalArgumentException("Sigla de tipo de documento no válida: " + sigla);
        }
    }
}
