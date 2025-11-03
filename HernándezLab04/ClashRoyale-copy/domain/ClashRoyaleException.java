package domain;


/**
 * Clase que maneja las excepciones
 *
 * @author Juan Hernández
 * @version 10/24/2025
 */
public class ClashRoyaleException extends Exception{
    public static final String ELIXIR_ERROR = "El elixir de la carta debe ser un número positivo";
    public static final String ELIXIR_UNKNOWN = "El elixir de la carta no puede ser nulo";
    public static final String RESISTANCE_UNKNOWN = "Se deben especificar los HitPoints";
    public static final String RESISTANCE_ERROR = "Los HitPoints no pueden ser mayores a 5000";
    public static final String IMPOSSIBLE = "El deck no tiene cartas";
    public static final String DUPLICATE_NAME = "El nombre esta duplicado";
    public static final String INVALID_NUMERIC_FORMAT = "Los valores de Elixir y Resistencia deben ser números enteros válidos";
    
    public ClashRoyaleException(String message){
        super(message);
    }
    
}
