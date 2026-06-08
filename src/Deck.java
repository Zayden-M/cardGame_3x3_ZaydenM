import java.util.ArrayList;


public class Deck {
    ArrayList<Card>cardDeck = new ArrayList<>();
    Card back = new Card("back");


    public Deck()
    {
        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 13; j++)
            {
                String[] val = {"A", "02", "03", "04", "05", "06", "07", "08", "09", "10", "J", "Q", "K"};
                String cardVal = val[j];
                String[] val1 = {"clubs", "diamonds", "hearts", "spades"};
                String cardSuit = val1[i];

                cardDeck.add(new Card(cardSuit, cardVal)) ;

            }

        }


    }
public void deckReset()
{
    cardDeck.clear();
    for (int i = 0; i < 4; i++)
{
    for (int j = 0; j < 13; j++)
    {
        String[] val = {"A", "02", "03", "04", "05", "06", "07", "08", "09", "10", "J", "Q", "K"};
        String cardVal = val[j];
        String[] val1 = {"clubs", "diamonds", "hearts", "spades"};
        String cardSuit = val1[i];

        cardDeck.add(new Card(cardSuit, cardVal)) ;

    }

}
}
    public ArrayList<Card> getDeck() {
        return cardDeck;
    }
     public Card getRandomCard()
     {

        int rand = (int) (Math.random() * cardDeck.size()-1);
      Card temp = cardDeck.get(rand);
      cardDeck.remove(rand);
        return temp;

     }
     public Card getBack()
     {int rand = (int) (Math.random() * cardDeck.size()-1);
         cardDeck.remove(rand);
         return back;
     }
}
