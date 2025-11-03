package test;
import domain.*;


import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Pruebas de ingeniería reversa para Adicionar y Listar
 *
 * @author  Juan Esteban Hernández Moreno
 * @version 02/11/2025
 */
public class ClashRoyaleAdicionarTest
{
    private ClashRoyale clash;
    
    @Before
    public void setUp() {
        clash = new ClashRoyale();
    }
    
    // ========================================
    // PRUEBAS PARA ADICIONAR CARTAS
    // ========================================
    
    @Test
    public void shouldAddNewCard() throws ClashRoyaleException {
        int initialSize = clash.numberThings();
        
        // Adicionar Knight
        clash.addCard("Knight", "TROOP", "3", "1579");
        
        // Verificar que se adicionó
        assertEquals(initialSize + 1, clash.numberThings());
        assertNotNull(clash.consult("Knight"));
    }
    
    @Test
    public void shouldAddCardWithCorrectData() throws ClashRoyaleException {
        clash.addCard("Knight", "TROOP", "3", "1579");
        
        Thing knight = clash.consult("Knight");
        assertNotNull(knight);
        assertEquals("Knight", knight.name());
        assertEquals("TROOP", knight.type());
    }
    
    @Test
    public void shouldAddCardToThingsList() throws ClashRoyaleException {
        clash.addCard("Knight", "TROOP", "3", "1579");
        
        String list = clash.toString();
        assertTrue(list.contains("Knight"));
    }
    
    // ========================================
    // PRUEBAS PARA ADICIONAR MAZOS
    // ========================================
    
    @Test
    public void shouldAddNewDeck() throws ClashRoyaleException {
        int initialSize = clash.numberThings();
        
        // Adicionar NoMercy con cartas existentes
        clash.addDeck("NoMercy", "DEFENSIVE", "Baby Dragon\nCannon");
        
        // Verificar que se adicionó
        assertEquals(initialSize + 1, clash.numberThings());
        assertNotNull(clash.consult("NoMercy"));
    }
    
    @Test
    public void shouldAddDeckWithCorrectCards() throws ClashRoyaleException {
        clash.addDeck("NoMercy", "DEFENSIVE", "Baby Dragon\nCannon");
        
        Thing noMercy = clash.consult("NoMercy");
        assertNotNull(noMercy);
        
        // Verificar que es un Deck
        assertTrue(noMercy instanceof Deck);
    }
    
    @Test
    public void shouldAddDeckToThingsList() throws ClashRoyaleException {
        clash.addDeck("NoMercy", "DEFENSIVE", "Baby Dragon\nCannon");
        
        String list = clash.toString();
        assertTrue(list.contains("NoMercy"));
        assertTrue(list.contains("DEFENSIVE"));
    }
    
    // ========================================
    // PRUEBAS PARA CONSULTAR
    // ========================================
    
    @Test
    public void shouldConsultExistingCard() {
        Thing pekka = clash.consult("P.E.K.K.A");
        
        assertNotNull(pekka);
        assertEquals("P.E.K.K.A", pekka.name());
    }
    
    @Test
    public void shouldConsultCaseInsensitive() {
        Thing pekka1 = clash.consult("P.E.K.K.A");
        Thing pekka2 = clash.consult("pekka");
        Thing pekka3 = clash.consult("PEKKA");
        
        assertNotNull(pekka1);
        assertNotNull(pekka2);
        assertNotNull(pekka3);
    }
    
    @Test
    public void shouldReturnNullForNonExistent() {
        Thing notFound = clash.consult("NonExistent");
        assertNull(notFound);
    }
    
    // ========================================
    // PRUEBAS PARA LISTAR
    // ========================================
    
    @Test
    public void shouldListAllThings() {
        String list = clash.toString();
        
        // Verificar que contiene las cartas iniciales
        assertTrue(list.contains("P.E.K.K.A"));
        assertTrue(list.contains("Hog Rider"));
        assertTrue(list.contains("Baby Dragon"));
        assertTrue(list.contains("Cannon"));
        assertTrue(list.contains("Fireball"));
        
        // Verificar que contiene los mazos iniciales
        assertTrue(list.contains("Beatdown"));
        assertTrue(list.contains("Control"));
    }
    
    @Test
    public void shouldCountThingsCorrectly() {
        int count = clash.numberThings();
        
        // 5 cartas iniciales + 2 mazos iniciales = 7
        assertEquals(7, count);
    }
    
    @Test
    public void shouldListIncludeNewItems() throws ClashRoyaleException {
        clash.addCard("Knight", "TROOP", "3", "1579");
        
        String list = clash.toString();
        assertTrue(list.contains("Knight"));
        
        // Ahora son 8 elementos
        assertEquals(8, clash.numberThings());
    }
}
