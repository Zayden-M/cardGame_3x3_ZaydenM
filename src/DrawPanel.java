import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Point;
import java.awt.Font;
import java.util.ArrayList;

class DrawPanel extends JPanel implements MouseListener {

    private Deck d;
    private Card[][] cards;
    private Rectangle replace;
    private Rectangle reset;
    private boolean answer11Check = true;
    private int start = 43;
    public ArrayList<Integer>currentNine = new ArrayList<>(9);



    public DrawPanel() {

        cards = new Card[3][3];
        d = new Deck();
        replace = new Rectangle (300, 25, 150,40);
        reset = new Rectangle(300, 150, 150 ,40);
        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {
                cards[r][c] = d.getRandomCard();
            }
        }
        this.addMouseListener(this);


    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int x = 50;
        int y = 10;

        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {
                g.drawImage(cards[r][c].getImage(), x, y, null);
                Rectangle cardHitBox = new Rectangle(x, y, cards[r][c].getImage().getWidth(), cards[r][c].getImage().getHeight());
                cards[r][c].setHitbox(cardHitBox);
                if (cards[r][c].getHighlight()) {
                    g.drawRect(x, y, (int)cardHitBox.getWidth(), (int)cardHitBox.getHeight());
                }
                x += 80;
            }
            y += 100;
            x = 50;
        }
        Font buttonFonts = new Font("Serif", Font.BOLD, 20);
        g.drawRect(replace.x, replace.y, replace.width, replace.height);
        g.drawRect(reset.x, reset.y, reset.width, reset.height);
        g.drawString("Reset Deck" , 285+ 40, 27 +150 );
        g.drawString("Replace Cards" , 285+ 30, 25 +25 );
        setFont(buttonFonts);


        g.drawString("Number of cards left: " + (d.getDeck().size()), x, y + 100);
        g.drawString("Current deck value: " + (currentNine.toString()), x, y + 50);
        if(d.getDeck().size()==0)
        {
            g.drawString("YOU AWESOUM WIN YAY " , x, y );
        }

        if(!answer11Check) {
            g.drawString("YOU SUCK YOU FAILED " , x, y );
        }


    }

    public void mousePressed(MouseEvent e) {

        Point p = e.getPoint();
        int button = e.getButton();
        int tempAdd=0;
        int tempVal=0;
if(button>0){
    currentNine.clear();
    for (int r = 0; r < cards.length; r++) {
        for (int c = 0; c < cards.length; c++) {

            currentNine.add(cards[r][c].getValueInt());
        }

    }
    int tempyF=0;
    for (int r = 0; r < cards.length; r++) {
        for (int c = 0; c <cards.length ; c++) {

            if((currentNine.contains(11-cards[r][c].getValueInt()))||(currentNine.contains(51) && currentNine.contains(52) && currentNine.contains(53)))
            {
                tempyF++;

            }
            if(tempyF>0)
            {
                answer11Check =true;

            }
            else
            {
                answer11Check =false;
            }

        }
    } tempyF = 0;
int tempy = 0;


        }
        if(p.getX() > reset.x && p.getX() < reset.x + reset.width && p.getY() > reset.y && p.getY() < reset.y + reset.height) {
            d.deckReset();
            answer11Check =true;
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c < cards.length; c++) {
                    cards[r][c] =d.getRandomCard();

                }
            }
        }

if(button==1 && p.getX()>replace.x&& p.getX()< replace.x+ replace.width && p.getY()>replace.y&& p.getY()< replace.y+ replace.height) {

    for (int r = 0; r < cards.length; r++) {
        for (int c = 0; c < cards.length; c++) {
            if (cards[r][c].getHighlight()) {

                    tempVal += cards[r][c].getValueInt();
            }

        }
    }




    int checkAdd = 0;
    if (tempVal == 11) {
        for (int ro = 0; ro < cards.length; ro++) {
            for (int co = 0; co < cards.length; co++) {
                if (cards[ro][co].getHighlight()) {
                    checkAdd++;
                }

            }
        }

        if (checkAdd == 2) {
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c < cards.length; c++) {

                     if (cards[r][c].getHighlight() && d.getDeck().size() <9)
                    {
                        cards[r][c].flipHighlight();

                        cards[r][c] = d.getBack();


                    }
                   else if (cards[r][c].getHighlight()&&d.getDeck().size() > 9) {
                        cards[r][c].flipHighlight();
                        cards[r][c] = d.getRandomCard();


                    }

                }
            }
            currentNine.clear();
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c < cards.length; c++) {

                    currentNine.add(cards[r][c].getValueInt());
                }

            }
            int tempyF=0;
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c <cards.length ; c++) {

                    if((currentNine.contains(11-cards[r][c].getValueInt()))||(currentNine.contains(51) && currentNine.contains(52) && currentNine.contains(53)))
                    {
                        tempyF++;

                    }
                    if(tempyF>0)
                    {
                        answer11Check =true;

                    }
                    else
                    {
                        answer11Check =false;
                    }

                }
            } tempyF = 0;
        }
    }

        if (tempVal == 156) {
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c < cards.length; c++) {

                    if (cards[r][c].getHighlight() && d.getDeck().size() < 9)
                    {
                        cards[r][c].flipHighlight();
                        cards[r][c] = d.getBack();


                    }
                    else if (cards[r][c].getHighlight()&&d.getDeck().size() > 9) {
                        cards[r][c].flipHighlight();
                        cards[r][c] = d.getRandomCard();




                    }


                }
            }
            currentNine.clear();
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c < cards.length; c++) {

                    currentNine.add(cards[r][c].getValueInt());
                }

            }
            int tempyF=0;
            for (int r = 0; r < cards.length; r++) {
                for (int c = 0; c <cards.length ; c++) {

                    if((currentNine.contains(11-cards[r][c].getValueInt()))||(currentNine.contains(51) && currentNine.contains(52) && currentNine.contains(53)))
                    {
                        tempyF++;

                    }

                    if(tempyF>0)
                    {
                        answer11Check =true;

                    }
                    else
                    {
                        answer11Check =false;
                    }

                }
            }tempyF = 0;

        }
}



        for (int r = 0; r < cards.length; r++) {
            for (int c = 0; c < cards.length; c++) {
                if (d.getDeck().size() != 0 && button == 1) {
                    if (cards[r][c].getHitbox().contains(p) ) {
                        cards[r][c] = d.getRandomCard();

                    }
                }
                if (button == 3 && cards[r][c].getHitbox().contains(p)) {
                    cards[r][c].flipHighlight();




                }
            }
        }



    }

    public void mouseReleased(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) { }
    public void mouseExited(MouseEvent e) { }
    public void mouseClicked(MouseEvent e) { }
}