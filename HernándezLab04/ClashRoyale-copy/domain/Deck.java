package domain;  
 
import java.util.ArrayList;

public class Deck extends Thing{
   
    private ArrayList<Card> cards;
    
    /**
     * Constructs a new deck
     * @param name
     * @param type
     */
    public Deck(String name, String type){
        super(name, type);
        cards= new ArrayList<Card>();
    }


     /**
     * Add a new Card
     * @param c
     */   
    public void addCard(Card c){
        cards.add(c);
    }
       
    /**
     * Calcula el elixir promedio del mazo
     */
    
    
    @Override
    public int elixir() throws ClashRoyaleException{
        if (cards.isEmpty()) {
            throw new ClashRoyaleException(ClashRoyaleException.IMPOSSIBLE);
        }
        
        int el = 0;
        int numCards = 0;
        
        for (Card c : cards){
            el += c.elixir();
            numCards += 1;
        }
        return el/numCards;
    }
    

    /**
    * Calculate the average elixir of the cards in the deck considering only the cards with valid values
    * @return
    * @throws ClashRoyaleException IMPOSSIBLE, If there are no valid values
    */
    public int knownElixir() throws ClashRoyaleException{
        int el = 0;
        int numValidCards = 0;

        for (Card c : cards){
            try {
                // Intentamos obtener el elixir
                el += c.elixir();
                numValidCards++;
            } catch (ClashRoyaleException e) {
                // Si hay error o valor desconocido, se ignora esta carta
                // y continuamos con la siguiente
            }
        }
        
        // Si no hay ninguna carta con valor válido, se lanza la excepción
        if (numValidCards == 0) {
            throw new ClashRoyaleException(ClashRoyaleException.IMPOSSIBLE);
        }
        
        return el / numValidCards;
        
    }    
    
    /**
     * Calcular el elixir promedio de la baraja o Deck
     * 
     * @param unknown Strategy for unknown values: "MIN", "MAX", or "AVG"
     * @return El valor promedio estimado de elixir
     * @throws ClashRoyaleException IMPOSSIBLE, si no hay valores válidos para calcular
    */
    public int estimateElixir(String unknown, String error) throws ClashRoyaleException{
        // Primero, obtenemos los valores válidos para calcular MIN, MAX y AVG
        ArrayList<Integer> validValues = new ArrayList<>();
        
        for (Card c : cards) {
            try {
                validValues.add(c.elixir());
            } catch (ClashRoyaleException e) {
                // Ignoramos por ahora, los procesaremos después
            }
        }
        
        // Si no hay valores válidos, no se puede estimar
        if (validValues.isEmpty()) {
            throw new ClashRoyaleException(ClashRoyaleException.IMPOSSIBLE);
        }
        
        // Calculamos MIN, MAX y AVG de los valores válidos
        int min = validValues.get(0);
        int max = validValues.get(0);
        int sum = 0;
        
        for (int val : validValues) {
            if (val < min) min = val;
            if (val > max) max = val;
            sum += val;
        }
        int avg = sum / validValues.size();
        
        // Ahora recorremos de nuevo todas las cartas para calcular el elixir estimado
        int totalElixir = 0;
        
        for (Card c : cards) {
            try {
                // Si es válido, usamos el valor real
                totalElixir += c.elixir();
            } catch (ClashRoyaleException e) {
                // Determinamos si es error o desconocido
                String errorMsg = e.getMessage();
                int replacement;
                
                if (errorMsg.equals(ClashRoyaleException.ELIXIR_UNKNOWN)) {
                    // Valor desconocido (null)
                    replacement = getReplacementValue(unknown, min, max, avg);
                } else {
                    // Valor con error (fuera de rango)
                    replacement = getReplacementValue(error, min, max, avg);
                }
                
                totalElixir += replacement;
            }
        }
        
        return totalElixir / cards.size();
    } 
    
    /**
     * Método privado para hallar el valor de reemplazo 
     */
    private int getReplacementValue(String strategy, int min, int max, int avg) {
        switch (strategy.toUpperCase()) {
            case "MIN":
                return min;
            case "MAX":
                return max;
            case "AVG":
                return avg;
            default:
                return avg; // Por defecto usamos promedio
        }
    }
    
    /**
     * Calcula el promedio de resistencia de las cartas en la baraja o Deck
     * Solo se consideran cartas con valores de resistencia válidos
     * @return el promedio de resistencia
     * @throws ClashRoyaleException IMPOSSIBLE, si hay cartas con valores de resistencia inválidos
     */
    @Override
    public int resistance() throws ClashRoyaleException{
       int totalResistance = 0;
        int numValidCards = 0;
        
        for (Card c : cards) {
            try {
                int res = c.resistance();
                // Solo contamos si la resistencia no es 0 (N/A)
                if (res != 0) {
                    totalResistance += res;
                    numValidCards++;
                }
            } catch (ClashRoyaleException e) {
                // Ignoramos cartas con resistencia desconocida o con error
            }
        }
        
        if (numValidCards == 0) {
            throw new ClashRoyaleException(ClashRoyaleException.IMPOSSIBLE);
        }
        
        return totalResistance / numValidCards;
    }  
    
    
    @Override
    public String data() throws ClashRoyaleException{
        StringBuffer answer=new StringBuffer();
        answer.append(name+": "+type+". Elixir:" +elixir()+"   Resistencia:"+resistance());
        for(Card c: cards) {
            answer.append("\n\t"+c.data());
        }
        return answer.toString();
    } 
    

}
