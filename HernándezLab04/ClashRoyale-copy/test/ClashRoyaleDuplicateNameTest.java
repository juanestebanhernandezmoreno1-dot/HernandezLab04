package test;
import domain.*;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Pruebas de Unidad para validación de nombres duplicados
 *
 * @author Juan Esteban Hernández Moreno
 * @version 02/11/2025
 */
public class ClashRoyaleDuplicateNameTest {
    
    private ClashRoyale clash;
    
    @Before
    public void setUp() {
        clash = new ClashRoyale();
    }
    
    // ========================================
    // PRUEBAS PARA CARTAS DUPLICADAS
    // ========================================
    
    /**
     * Debe lanzar excepción al intentar agregar carta con nombre exactamente igual
     */
    @Test
    public void shouldThrowExceptionWhenAddingDuplicateCard() throws Exception {
        try {
            clash.addCard("P.E.K.K.A", "TROOP", "7", "4982");
            fail("Debería lanzar ClashRoyaleException");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    /**
     * Debe detectar duplicado independiente de mayúsculas/minúsculas
     */
    @Test
    public void shouldDetectDuplicateCardCaseInsensitive() throws Exception {
        try {
            clash.addCard("hog rider", "TROOP", "4", "1696");
            fail("Debería detectar duplicado en minúsculas");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
        
        try {
            clash.addCard("HOG RIDER", "TROOP", "4", "1696");
            fail("Debería detectar duplicado en mayúsculas");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    /**
     * Debe detectar duplicado con espacios y puntos
     */
    @Test
    public void shouldDetectDuplicateWithSpecialCharacters() throws Exception {
        try {
            clash.addCard("P.E.K.K.A", "TROOP", "7", "4982");
            fail("Debería detectar duplicado con puntos");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    /**
     * No debe aumentar el número de elementos al rechazar duplicado
     */
    @Test
    public void shouldNotIncreaseCountWhenRejectingDuplicate() throws Exception {
        int initialCount = clash.numberThings();
        
        try {
            clash.addCard("Baby Dragon", "TROOP", "4", "1526");
            fail("Debería rechazar duplicado");
        } catch (ClashRoyaleException e) {
            // Esperado
        }
        
        assertEquals("El número de elementos no debe cambiar", 
                     initialCount, clash.numberThings());
    }
    
    /**
     * Debe permitir agregar carta con nombre nuevo
     */
    @Test
    public void shouldAllowAddingCardWithNewName() throws Exception {
        int initialCount = clash.numberThings();
        
        clash.addCard("Knight", "TROOP", "3", "1579");
        assertEquals("Debe aumentar el contador", 
                     initialCount + 1, clash.numberThings());
        assertNotNull("La carta debe existir", clash.consult("Knight"));
    }
    
    /**
     * Debe rechazar duplicado después de agregar carta nueva
     */
    @Test
    public void shouldRejectDuplicateAfterAddingNewCard() throws Exception {
        try {
            // Agregar carta nueva
            clash.addCard("Knight", "TROOP", "3", "1579");
            
            // Intentar agregar duplicado
            clash.addCard("Knight", "TROOP", "3", "1579");
            fail("Debería rechazar el duplicado");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    // ========================================
    // PRUEBAS PARA MAZOS DUPLICADOS
    // ========================================
    
    /**
     * Debe lanzar excepción al intentar agregar mazo con nombre duplicado
     */
    @Test
    public void shouldThrowExceptionWhenAddingDuplicateDeck() throws Exception {
        try {
            clash.addDeck("Beatdown", "DEFENSIVE", "Cannon\nFireball");
            fail("Debería lanzar ClashRoyaleException");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    /**
     * Debe detectar mazo duplicado independiente del caso
     */
    @Test
    public void shouldDetectDuplicateDeckCaseInsensitive() throws Exception {
        try {
            clash.addDeck("BEATDOWN", "DEFENSIVE", "Cannon\nFireball");
            fail("Debería detectar duplicado en mayúsculas");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
        
        try {
            clash.addDeck("beatdown", "DEFENSIVE", "Cannon\nFireball");
            fail("Debería detectar duplicado en minúsculas");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    /**
     * Debe permitir agregar mazo con nombre nuevo
     */
    @Test
    public void shouldAllowAddingDeckWithNewName() throws Exception {
        int initialCount = clash.numberThings();
        
        clash.addDeck("FastCycle", "AGRESSIVE", "Hog Rider\nFireball");
        assertEquals("Debe aumentar el contador", 
                     initialCount + 1, clash.numberThings());
        assertNotNull("El mazo debe existir", clash.consult("FastCycle"));
    }
    
    /**
     * No debe aumentar el contador al rechazar mazo duplicado
     */
    @Test
    public void shouldNotIncreaseCountWhenRejectingDuplicateDeck() throws Exception {
        int initialCount = clash.numberThings();
        
        try {
            clash.addDeck("Control", "AGRESSIVE", "P.E.K.K.A\nHog Rider");
            fail("Debería rechazar duplicado");
        } catch (ClashRoyaleException e) {
            // Esperado
        }
        
        assertEquals("El número de elementos no debe cambiar", 
                     initialCount, clash.numberThings());
    }
    
    // ========================================
    // PRUEBAS CRUZADAS (Carta vs Mazo)
    // ========================================
    
    /**
     * Debe rechazar mazo con nombre de carta existente
     */
    @Test
    public void shouldRejectDeckWithExistingCardName() throws Exception {
        try {
            clash.addDeck("Fireball", "AGRESSIVE", "Hog Rider\nCannon");
            fail("No debe permitir mazo con nombre de carta existente");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    /**
     * Debe rechazar carta con nombre de mazo existente
     */
    @Test
    public void shouldRejectCardWithExistingDeckName() throws Exception {
        try {
            clash.addCard("Beatdown", "TROOP", "5", "2000");
            fail("No debe permitir carta con nombre de mazo existente");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.DUPLICATE_NAME, e.getMessage());
        }
    }
    
    // ========================================
    // PRUEBAS DE SECUENCIA
    // ========================================
    
    /**
     * Debe manejar correctamente múltiples intentos de agregar duplicados
     */
    @Test
    public void shouldHandleMultipleDuplicateAttempts() throws Exception {
        int initialCount = clash.numberThings();
        int rejectedCount = 0;
        
        // Intentar agregar varios duplicados
        try {
            clash.addCard("P.E.K.K.A", "TROOP", "7", "5000");
        } catch (ClashRoyaleException e) {
            rejectedCount++;
        }
        
        try {
            clash.addCard("Hog Rider", "TROOP", "4", "1700");
        } catch (ClashRoyaleException e) {
            rejectedCount++;
        }
        
        try {
            clash.addDeck("Control", "BALANCED", "Fireball");
        } catch (ClashRoyaleException e) {
            rejectedCount++;
        }
        
        assertEquals("Deben rechazarse todos los duplicados", 3, rejectedCount);
        assertEquals("El contador no debe cambiar", 
                     initialCount, clash.numberThings());
    }
    
    /**
     * Debe permitir agregar elementos válidos entre rechazos de duplicados
     */
    @Test
    public void shouldAllowValidAdditionsBetweenDuplicateRejections() throws Exception {
        int initialCount = clash.numberThings();
        
        // Intentar duplicado
        try {
            clash.addCard("P.E.K.K.A", "TROOP", "7", "5000");
            fail("Debería rechazar");
        } catch (ClashRoyaleException e) {
            // Esperado
        }
        
        // Agregar válido
        clash.addCard("Wizard", "TROOP", "5", "720");
        
        // Intentar duplicado del recién agregado
        try {
            clash.addCard("Wizard", "TROOP", "5", "720");
            fail("Debería rechazar duplicado del nuevo");
        } catch (ClashRoyaleException e) {
            // Esperado
        }
        
        // Verificar que solo se agregó uno
        assertEquals("Solo debe haberse agregado un elemento", 
                     initialCount + 1, clash.numberThings());
    }
    
    /**
     * Debe mantener la integridad de consult() después de rechazar duplicados
     */
    @Test
    public void shouldMaintainConsultIntegrityAfterRejectingDuplicates() throws Exception {
        // Verificar que P.E.K.K.A existe
        Thing originalPekka = clash.consult("P.E.K.K.A");
        assertNotNull("P.E.K.K.A debe existir", originalPekka);
        
        // Intentar agregar duplicado
        try {
            clash.addCard("P.E.K.K.A", "TROOP", "10", "9999");
            fail("Debería rechazar duplicado");
        } catch (ClashRoyaleException e) {
            // Esperado
        }
        
        // Verificar que el original no cambió
        Thing pekkaAfter = clash.consult("P.E.K.K.A");
        assertNotNull("P.E.K.K.A debe seguir existiendo", pekkaAfter);
        assertSame("Debe ser la misma instancia", originalPekka, pekkaAfter);
    }
}