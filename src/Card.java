import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Card {
    private String suit;
    private String value;
    private String imageFileName;
    private BufferedImage image;
    private Rectangle hitbox;
    private boolean highlight;


    public Card(String suit, String value) {
        this.highlight = false;
        this.suit = suit;
        this.value = value;
        this.imageFileName = "card_"+suit+"_"+value+".png";
        this.image = readImage();
        this.hitbox = new Rectangle(-10, -10, image.getWidth(), image.getHeight());
    }
    public Card(String back)
    {
        if (back == "back") {

            this.highlight = false;
            this.suit = back;

            this.imageFileName = "card_"+suit+".png";
            this.image = readImage();
            this.hitbox = new Rectangle(-10, -10, image.getWidth(), image.getHeight());
        }
    }

    public Rectangle getHitbox() {
        return hitbox;
    }

    public boolean getHighlight() {
        return this.highlight;
    }

    public void flipHighlight() {
        this.highlight = !this.highlight;
    }

    public void setHitbox(Rectangle hitbox) {
        this.hitbox = hitbox;
    }

    public String getSuit() {
        return suit;
    }


    public String getValue() {
        return value;
    }
    public Integer getValueInt(){
        int returnVal =0;
        if(value == "A")
        {
        returnVal=  1;
        }
        if(value == "02")
        {
            returnVal= 2;
        }
        if(value == "03")
        {
            returnVal= 3;
        }
        if(value == "04")
        {
            returnVal= 4;
        }
        if(value == "05")
        {
            returnVal= 5;
        }
        if(value == "06")
        {
            returnVal= 6;
        }
        if(value == "07")
        {
            returnVal= 7;
        }
        if(value == "08")
        {
            returnVal= 8;
        }
        if(value == "09")
        {
            returnVal= 9;
        }
        if(value == "10")
        {
            returnVal= 10;
        }
        if(value == "J")
        {
            returnVal= 51;
        }
        if(value == "Q")
        {
            returnVal= 52;
        }
        if(value == "K")
        {
            returnVal= 53;
        }
        if(suit == "back")
        {
            returnVal = 100;
        }
        return returnVal;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public String toString() {
        return suit + " " + value;
    }


    public BufferedImage getImage() {
        return image;
    }

    public BufferedImage readImage() {
        try {
            BufferedImage image;
            image = ImageIO.read(new File("images/" + imageFileName));
            return image;
        }
        catch (IOException e) {
            System.out.println(e);
            return null;
        }
    }

}