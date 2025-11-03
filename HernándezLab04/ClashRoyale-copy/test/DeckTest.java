package test;
import domain.*;


import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class DeckTest{
    /**
    * Debería calcular el elixir del mazo
    */
    @Test
    public void shouldCalculateTheElixirOfADeck(){                              
        Deck c = new Deck("Beatdown", "AGRESSIVE");
        c.addCard(new Card("P.E.K.K.A", "TROOP",7,4982));
        c.addCard(new Card("Hog Rider", "TROOP",4,1696));
        c.addCard(new Card("Baby Dragon", "TROOP",4,1526));
        try {
           assertEquals(3,c.elixir());
        } catch (ClashRoyaleException e){
            fail("Threw a exception");
        }    
    }    
    /**
     * Debería lanzar una excepción si el mazo no tiene cartas añadidas en él
     */
    
    @Test
    public void shouldThrowExceptionIfDeckHasNoCard(){
        Deck c = new Deck("Beatdown", "AGRESSIVE");
        try { 
           int elixir=c.elixir();
           fail("Did not throw exception");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.IMPOSSIBLE,e.getMessage());
        }    
    }    
    /**
     * Debería lanzar una excepción si el número de elixir en inválido
     */
    
    @Test
    public void shouldThrowExceptionIfThereIsErrorInElixir(){
        Deck c = new Deck("Beatdown", "AGRESSIVE");
        c.addCard(new Card("P.E.K.K.A", "TROOP",7,4982));
        c.addCard(new Card("Hog Rider", "TROOP",-4,1696));
        c.addCard(new Card("Baby Dragon", "TROOP",4,1526));
        try { 
           int elixir=c.elixir();
           fail("Did not throw exception");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.ELIXIR_ERROR,e.getMessage());
        }    
    }     
    /**
     * Debería lanzar una excepcion is no se conoce el elixir de una carta
     */
    @Test
    public void shouldThrowExceptionIfElixirIsNotKnown(){
        Deck c = new Deck("Beatdown", "AGRESSIVE");
        c.addCard(new Card("P.E.K.K.A", "TROOP",7,4982));
        c.addCard(new Card("Hog Rider", "TROOP",4,1696));
        c.addCard(new Card("Baby Dragon", "TROOP", null,1526));
        try { 
           int elixir=c.elixir();
           fail("Did not throw exception");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.ELIXIR_UNKNOWN,e.getMessage());
        }    
    }  
    
    //Pruebas para knownElixir()
    @Test
    public void shouldCalculateKnownElixirIgnoringErrors(){
        Deck c = new Deck("Control", "DEFENSIVE");
        c.addCard(new Card("P.E.K.K.A", "TROOP",7,4982));
        c.addCard(new Card("Hog Rider", "TROOP",-4,1696)); // Error: ignorar
        c.addCard(new Card("Baby Dragon", "TROOP",4,1526));
        c.addCard(new Card("Cannon", "BUILDING", null, 1176)); // Desconocido: ignorar
        try {
            assertEquals(5, c.knownElixir()); // (7+4)/2 = 5
        } catch (ClashRoyaleException e) {
            fail("Threw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void shouldThrowExceptionIfNoValidElixirValues(){
        Deck c = new Deck("Invalid", "BALANCED");
        c.addCard(new Card("Card1", "TROOP", -1, 1000)); // Error
        c.addCard(new Card("Card2", "TROOP", null, 1000)); // Desconocido
        try {
            int elixir = c.knownElixir();
            fail("Did not throw exception");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.IMPOSSIBLE, e.getMessage());
        }
    }
    
    //Pruebas para estimateElixir()
    @Test
    public void shouldEstimateElixirUsingMinStrategy(){
        Deck c = new Deck("Test", "BALANCED");
        c.addCard(new Card("Card1", "TROOP", 3, 1000));
        c.addCard(new Card("Card2", "TROOP", 6, 1000));
        c.addCard(new Card("Card3", "TROOP", null, 1000)); // Desconocido
        try {
            // Valores válidos: 3, 6. MIN=3, MAX=6, AVG=4
            // Con MIN: (3+6+3)/3 = 4
            assertEquals(4, c.estimateElixir("MIN", "MIN"));
        } catch (ClashRoyaleException e) {
            fail("Threw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void shouldEstimateElixirUsingMaxStrategy(){
        Deck c = new Deck("Test", "BALANCED");
        c.addCard(new Card("Card1", "TROOP", 3, 1000));
        c.addCard(new Card("Card2", "TROOP", 6, 1000));
        c.addCard(new Card("Card3", "TROOP", null, 1000)); // Desconocido
        try {
            // Con MAX: (3+6+6)/3 = 5
            assertEquals(5, c.estimateElixir("MAX", "MAX"));
        } catch (ClashRoyaleException e) {
            fail("Threw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void shouldEstimateElixirUsingAvgStrategy(){
        Deck c = new Deck("Test", "BALANCED");
        c.addCard(new Card("Card1", "TROOP", 2, 1000));
        c.addCard(new Card("Card2", "TROOP", 4, 1000));
        c.addCard(new Card("Card3", "TROOP", -1, 1000)); // Error
        try {
            // Valores válidos: 2, 4. AVG=3
            // Con AVG: (2+4+3)/3 = 3
            assertEquals(3, c.estimateElixir("AVG", "AVG"));
        } catch (ClashRoyaleException e) {
            fail("Threw exception: " + e.getMessage());
        }
    }
    
    //Pruebas para resistance()
    
    @Test
    public void shouldCalculateAverageResistance(){
        Deck c = new Deck("Tank", "DEFENSIVE");
        c.addCard(new Card("P.E.K.K.A", "TROOP", 7, 4982));
        c.addCard(new Card("Hog Rider", "TROOP", 4, 1696));
        c.addCard(new Card("Fireball", "SPELL", 4, 0)); // 0 = N/A, no contar
        try {
            // (4982 + 1696) / 2 = 3339
            assertEquals(3339, c.resistance());
        } catch (ClashRoyaleException e) {
            fail("Threw exception: " + e.getMessage());
        }
    }
    
    @Test
    public void shouldThrowExceptionIfNoValidResistance(){
        Deck c = new Deck("Spells", "AGRESSIVE");
        c.addCard(new Card("Fireball", "SPELL", 4, 0)); // N/A
        c.addCard(new Card("Zap", "SPELL", 2, 0)); // N/A
        try {
            int res = c.resistance();
            fail("Did not throw exception");
        } catch (ClashRoyaleException e) {
            assertEquals(ClashRoyaleException.IMPOSSIBLE, e.getMessage());
        }
    }

}