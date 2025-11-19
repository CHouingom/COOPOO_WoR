import java.util.ArrayList;

/**
 * Décrivez votre classe World ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class World
{
    private ArrayList<Robot> listRobots;
    final static int MAX_POSITION = 11;
    final static int MIN_POSITION = 0;
    /**
     * Constructeur d'objets de classe World
     */
    public World()
    {
        listRobots = new ArrayList<Robot>();
    }
    
    public void affListRobots(){
        for (Robot r : listRobots){
            System.out.println(r.affRobot());
        }
    }
    
    public boolean noCollisionOk(int x, int y) {
        // verifier si les coordonnées 
        System.out.println("Coors : "+x+" "+y);
        if (x > MAX_POSITION || x < MIN_POSITION || y > MAX_POSITION || y < MIN_POSITION){
            return false;
        }
        for (Robot r : listRobots){
            if (r.getX() == x && r.getY() == y) {
                return false;
            }
        }
        return true;
    }
    
    public void addRobotDisco(){
        Robot newR = new RobotDisco();
        
        listRobots.add(newR);
    }
    /**
    public void addRobotMultiplicateur(){
        Robot newR = new RobotMulti();
        listRobots.add(newR);
    }
    
    public void addRobotPapi(){
        Robot newR = new RobotPapi();
        listRobots.add(newR);
    }
    public void addRobotCavalier(){
        Robot newR = new RobotCavalier();
        listRobots.add(newR);
    }
    public void addRobotCavalier(){
        Robot newR = new RobotLinér();
        listRobots.add(newR);
    }
    **/
    public void tour(){
        // pour chaque robot, move()
        for (Robot r : listRobots) {
            r.move();
        }
    }
}


