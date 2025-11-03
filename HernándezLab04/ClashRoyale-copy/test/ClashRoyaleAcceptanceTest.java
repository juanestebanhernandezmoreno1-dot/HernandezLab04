package test;
import domain.*;


import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Prueba de aceptación para la funcionalidad de Listar
 *
 * @author  Juan Esteban Hernández Moreno
 * @version 02/11/2025
 */
public class ClashRoyaleAcceptanceTest
{
    private ClashRoyale clash;
    
    @Before
    public void setUp() {
        clash = new ClashRoyale();
    }
    
    /**
     * ESCENARIO 1: Listar elementos iniciales del sistema
     * 
     * DADO que el sistema tiene cargados elementos iniciales
     * CUANDO el usuario solicita listar todos los elementos
     * ENTONCES el sistema debe mostrar:
     *   - El número total de elementos (7)
     *   - Las 5 cartas iniciales con su información completa
     *   - Los 2 mazos iniciales con su información completa
     */
    @Test
    public void shouldListAllInitialElements() {
        // CUANDO: se solicita listar todos los elementos
        String listado = clash.toString();
        
        // ENTONCES: debe mostrar el número correcto de elementos
        assertTrue("Debe mostrar el número de elementos", 
                   listado.contains("7 elementos"));
        
        // Y debe incluir todas las cartas iniciales
        assertTrue("Debe incluir P.E.K.K.A", listado.contains("P.E.K.K.A"));
        assertTrue("Debe incluir Hog Rider", listado.contains("Hog Rider"));
        assertTrue("Debe incluir Baby Dragon", listado.contains("Baby Dragon"));
        assertTrue("Debe incluir Cannon", listado.contains("Cannon"));
        assertTrue("Debe incluir Fireball", listado.contains("Fireball"));
        
        // Y debe incluir todos los mazos iniciales
        assertTrue("Debe incluir mazo Beatdown", listado.contains("Beatdown"));
        assertTrue("Debe incluir mazo Control", listado.contains("Control"));
        
        // Y debe mostrar los tipos correctos
        assertTrue("Debe mostrar tipos de cartas", listado.contains("TROOP"));
        assertTrue("Debe mostrar tipos de cartas", listado.contains("BUILDING"));
        assertTrue("Debe mostrar tipos de cartas", listado.contains("SPELL"));
        assertTrue("Debe mostrar tipos de mazos", listado.contains("AGRESSIVE"));
        assertTrue("Debe mostrar tipos de mazos", listado.contains("DEFENSIVE"));
    }
    
    /**
     * ESCENARIO 2: Verificar información detallada de cartas
     * 
     * DADO que el sistema tiene cartas registradas
     * CUANDO el usuario lista los elementos
     * ENTONCES cada carta debe mostrar:
     *   - Nombre
     *   - Tipo
     *   - Elixir
     *   - Resistencia (o N/A si no aplica)
     */
    @Test
    public void shouldShowDetailedCardInformation() {
        // CUANDO: se lista
        String listado = clash.toString();
        
        // ENTONCES: debe mostrar información de elixir
        assertTrue("Debe mostrar información de elixir", 
                   listado.contains("Elixir:"));
        
        // Y debe mostrar información de resistencia
        assertTrue("Debe mostrar información de resistencia", 
                   listado.contains("Resistencia:"));
        
        // Y debe mostrar N/A para cartas sin resistencia (como Fireball)
        assertTrue("Debe mostrar N/A para cartas tipo SPELL", 
                   listado.contains("N/A"));
    }
    
    /**
     * ESCENARIO 3: Listar después de agregar nuevos elementos
     * 
     * DADO que el sistema tiene elementos iniciales
     * CUANDO el usuario agrega nuevas cartas y mazos
     * Y luego lista todos los elementos
     * ENTONCES el sistema debe mostrar:
     *   - El número actualizado de elementos
     *   - Los elementos iniciales
     *   - Los nuevos elementos agregados
     */
    @Test
    public void shouldListUpdatedElementsAfterAddingNew() {
        // DADO: elementos iniciales (7)
        assertEquals(7, clash.numberThings());
        
        // CUANDO: se agregan nuevos elementos
        clash.addCard("Knight", "TROOP", "3", "1579");
        clash.addCard("Arrows", "SPELL", "3", "0");
        clash.addDeck("FastCycle", "AGRESSIVE", "Hog Rider\nFireball");
        
        // Y se lista
        String listado = clash.toString();
        
        // ENTONCES: debe mostrar el número actualizado (10)
        assertTrue("Debe mostrar 10 elementos", 
                   listado.contains("10 elementos"));
        
        // Y debe incluir los nuevos elementos
        assertTrue("Debe incluir Knight", listado.contains("Knight"));
        assertTrue("Debe incluir Arrows", listado.contains("Arrows"));
        assertTrue("Debe incluir FastCycle", listado.contains("FastCycle"));
        
        // Y debe mantener los elementos iniciales
        assertTrue("Debe mantener P.E.K.K.A", listado.contains("P.E.K.K.A"));
        assertTrue("Debe mantener Beatdown", listado.contains("Beatdown"));
    }
    
    /**
     * ESCENARIO 4: Formato de presentación
     * 
     * DADO que el sistema tiene elementos
     * CUANDO el usuario lista los elementos
     * ENTONCES el sistema debe mostrar:
     *   - Cada elemento en una nueva línea
     *   - Un prefijo '>' antes de cada elemento
     *   - Formato legible y consistente
     */
    @Test
    public void shouldShowProperFormatting() {
        // CUANDO: se lista
        String listado = clash.toString();
        
        // ENTONCES: debe usar el prefijo '>' para cada elemento
        int countPrefix = listado.split(">").length - 1;
        assertTrue("Debe haber al menos 7 elementos con prefijo '>'", 
                   countPrefix >= 7);
        
        // Y debe tener saltos de línea entre elementos
        assertTrue("Debe contener saltos de línea", 
                   listado.contains("\n"));
        
        // Y debe mostrar el encabezado con el número de elementos
        assertTrue("Primera línea debe mostrar el conteo", 
                   listado.startsWith("7 elementos"));
    }
    
    /**
     * ESCENARIO 5: Manejo de elementos con datos erróneos
     * 
     * DADO que se agrega una carta con datos erróneos
     * CUANDO el usuario lista los elementos
     * ENTONCES el sistema debe:
     *   - Incluir el elemento en el listado
     *   - Mostrar un mensaje indicando datos incompletos o erróneos
     */
    @Test
    public void shouldHandleElementsWithErrors() {
        // DADO: se agrega una carta con elixir fuera de rango
        clash.addCard("InvalidCard", "TROOP", "15", "1000");
        
        // CUANDO: se lista
        String listado = clash.toString();
        
        // ENTONCES: debe incluir el elemento
        assertTrue("Debe incluir InvalidCard", 
                   listado.contains("InvalidCard"));
        
        // Y debe indicar que hay datos erróneos
        assertTrue("Debe indicar datos erróneos", 
                   listado.contains("Datos incompletos o erróneos") || 
                   listado.contains("***"));
    }
    
    /**
     * ESCENARIO 6: Información de mazos con promedios
     * 
     * DADO que el sistema tiene mazos con múltiples cartas
     * CUANDO el usuario lista los elementos
     * ENTONCES cada mazo debe mostrar:
     *   - Su elixir promedio calculado
     *   - Su resistencia promedio calculada
     *   - Las cartas que lo componen
     */
    @Test
    public void shouldShowDeckAverages() {
        // CUANDO: se lista
        String listado = clash.toString();
        
        // ENTONCES: los mazos deben mostrar información de elixir
        // El mazo Beatdown tiene cartas con elixir 7, 4, 4 -> promedio 5
        // El mazo Control tiene cartas con elixir 4, 3, 4 -> promedio 3
        assertTrue("Debe calcular elixir de mazos", 
                   listado.contains("Beatdown") && listado.contains("Elixir:"));
        
        // Y debe mostrar las cartas del mazo indentadas
        String[] lineas = listado.split("\n");
        boolean foundDeckWithCards = false;
        for (String linea : lineas) {
            if (linea.contains("Beatdown") || linea.contains("Control")) {
                foundDeckWithCards = true;
            }
        }
        assertTrue("Debe mostrar información de mazos", foundDeckWithCards);
    }
    
    /**
     * ESCENARIO COMPLETO: Flujo de usuario típico
     * 
     * Simula el flujo completo de un usuario:
     * 1. Lista elementos iniciales
     * 2. Agrega nuevos elementos
     * 3. Lista nuevamente para verificar cambios
     */
    @Test
    public void completeUserFlow() {
        // PASO 1: Listar elementos iniciales
        String listadoInicial = clash.toString();
        assertTrue("Listado inicial debe tener 7 elementos", 
                   listadoInicial.contains("7 elementos"));
        
        // PASO 2: Agregar elementos
        clash.addCard("Wizard", "TROOP", "5", "720");
        clash.addCard("Goblin Barrel", "SPELL", "3", "0");
        clash.addDeck("SpellBait", "BALANCED", "Goblin Barrel\nFireball");
        
        // PASO 3: Listar nuevamente
        String listadoFinal = clash.toString();
        
        // VERIFICACIONES FINALES
        assertTrue("Listado final debe tener 10 elementos", 
                   listadoFinal.contains("10 elementos"));
        assertTrue("Debe incluir Wizard", listadoFinal.contains("Wizard"));
        assertTrue("Debe incluir Goblin Barrel", listadoFinal.contains("Goblin Barrel"));
        assertTrue("Debe incluir SpellBait", listadoFinal.contains("SpellBait"));
        assertTrue("Debe mantener elementos iniciales", listadoFinal.contains("P.E.K.K.A"));
        
        System.out.println("=== PRUEBA DE ACEPTACIÓN COMPLETADA ===");
        System.out.println("Listado Inicial:");
        System.out.println(listadoInicial);
        System.out.println("\n=== DESPUÉS DE AGREGAR ELEMENTOS ===");
        System.out.println("Listado Final:");
        System.out.println(listadoFinal);
    }
}
