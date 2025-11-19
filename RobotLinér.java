
/**
 * Décrivez votre classe RobotLinér ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class RobotLinér extends Robot
{
    // variables d'instance - remplacez l'exemple qui suit par le vôtre
    private int direction;
    /**
     * Constructeur d'objets de classe RobotLinér
     */
    public RobotLinér(int direction)
    {
        super();
        canvasRobot = new CanvasRobot ("PURPLE");
        canvasRobot.drawRobot(x,y);
        this.direction = direction;
    }

    /**
     * Un exemple de méthode - remplacez ce commentaire par le vôtre
     *
     * @param  y   le paramètre de la méthode
     * @return     la somme de x et de y
     */
    
    public void move() {

        switch(direction) {
            
            case 0:
               if ( x == MAX_POSITION){
                   direction = 1;
                   x--;
               }
                x++;
                break;
            case 1:
                if (x == MIN_POSITION){
                    direction = 0;
                    x++;
                }
                x--;
                break;
            case 2:
                if (y == MAX_POSITION){
                    direction = 3;
                    y--;
                }
                y++;
                break;
            case 3:
                if (y == MIN_POSITION){
                    direction = 2;
                    y++;
                }
                y--;
                break;
        }
        canvasRobot.drawRobot(x,y);
        }
            
    private int getDirection()
    {
        return(direction);
    }
    public int getX()
    {
        return(x);
    }
    public int getY(){
        return(y);
    }
    }


