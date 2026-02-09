import java.util.ArrayList;

/**
 * CampusMap.java
 */
public class CampusMap {
    private ArrayList<MyRectangle> buildings;
    private ArrayList<MyLine> walkways;
    private ArrayList<MyCircle> fountains;
    private String campusName;

    /**
     * Constructor for CampusMap
     * @param campusName 
     */
    public CampusMap(String campusName) {
        this.campusName = campusName;
        this.buildings = new ArrayList<>();
        this.walkways = new ArrayList<>();
        this.fountains = new ArrayList<>();
    }

    /**
     * Adds a building to the campus
     * @param building 
     */
    public void addBuilding(MyRectangle building) {
        buildings.add(building);
        System.out.println("Building added: " + building);
    }

    /**
     * Adds a walkway between two buildings
     * @param from 
     * @param to
     */
    public void addWalkway(MyRectangle from, MyRectangle to) {
        if (!buildings.contains(from)) {
            System.out.println("Error: Starting building not found in campus!");
            return;
        }
        if (!buildings.contains(to)) {
            System.out.println("Error: Ending building not found in campus!");
            return;
        }

        // Create a walkway connecting the centers of the two buildings
        MyPoint centerFrom = from.getCenter();
        MyPoint centerTo = to.getCenter();
        MyLine walkway = new MyLine(centerFrom, centerTo);
        walkways.add(walkway);
        System.out.println("Walkway added from " + centerFrom + " to " + centerTo);
    }

    /**
     * Adds a fountain to the campus
     * @param fountain 
     */
    public void addFountain(MyCircle fountain) {
        fountains.add(fountain);
        System.out.println("Fountain added: " + fountain);
    }

    /**
     * Calculates the total length of all walkways
     * @return 
     */
    public double calculateTotalWalkwayLength() {
        double totalLength = 0.0;
        for (MyLine walkway : walkways) {
            totalLength += walkway.getLength();
        }
        return totalLength;
    }

    /**
     * Calculates the total area of all fountains
     * @return 
     */
    public double calculateTotalFountainArea() {
        double totalArea = 0.0;
        for (MyCircle fountain : fountains) {
            totalArea += fountain.getArea();
        }
        return totalArea;
    }

    /**
     * Checks if a walkway exists between two buildings
     * @param fromBuilding 
     * @param toBuilding 
     * @return 
     */
    public boolean isWalkwayFromTo(MyRectangle fromBuilding, MyRectangle toBuilding) {
        
        if (!buildings.contains(fromBuilding) || !buildings.contains(toBuilding)) {
            return false;
        }

        MyPoint centerFrom = fromBuilding.getCenter();
        MyPoint centerTo = toBuilding.getCenter();

       
        for (MyLine walkway : walkways) {
            MyPoint begin = walkway.getBegin();
            MyPoint end = walkway.getEnd();
            
           
            if ((begin.getX() == centerFrom.getX() && begin.getY() == centerFrom.getY() &&
                 end.getX() == centerTo.getX() && end.getY() == centerTo.getY()) ||
                (begin.getX() == centerTo.getX() && begin.getY() == centerTo.getY() &&
                 end.getX() == centerFrom.getX() && end.getY() == centerFrom.getY())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the number of buildings on campus
     * @return 
     */
    public int getBuildingCount() {
        return buildings.size();
    }

    /**
     * Gets the number of walkways on campus
     * @return 
     */
    public int getWalkwayCount() {
        return walkways.size();
    }

    /**
     * Gets the number of fountains on campus
     * @return 
     */
    public int getFountainCount() {
        return fountains.size();
    }

    /**
     * Calculates the total area of all buildings
     * @return 
     */
    public double calculateTotalBuildingArea() {
        double totalArea = 0.0;
        for (MyRectangle building : buildings) {
            totalArea += building.getArea();
        }
        return totalArea;
    }

    /**
     * Prints a summary of the campus
     */
    public void printCampusSummary() {
        System.out.println("\n========================================");
        System.out.println("CAMPUS MAP SUMMARY: " + campusName);
        System.out.println("========================================");
        System.out.println("Buildings: " + buildings.size());
        System.out.println("Walkways: " + walkways.size());
        System.out.println("Fountains: " + fountains.size());
        System.out.println("Total Building Area: " + String.format("%.2f", calculateTotalBuildingArea()) + " sq m");
        System.out.println("Total Walkway Length: " + String.format("%.2f", calculateTotalWalkwayLength()) + " m");
        System.out.println("Total Fountain Area: " + String.format("%.2f", calculateTotalFountainArea()) + " sq m");
        System.out.println("========================================\n");
    }

    /**
     * Lists all buildings on campus
     */
    public void listBuildings() {
        System.out.println("\nBuildings on campus:");
        for (int i = 0; i < buildings.size(); i++) {
            System.out.println((i + 1) + ". " + buildings.get(i));
        }
    }

    /**
     * Lists all walkways on campus
     */
    public void listWalkways() {
        System.out.println("\nWalkways on campus:");
        for (int i = 0; i < walkways.size(); i++) {
            MyLine walkway = walkways.get(i);
            System.out.println((i + 1) + ". " + walkway + 
                             " (Length: " + String.format("%.2f", walkway.getLength()) + " m)");
        }
    }

    /**
     * Lists all fountains on campus
     */
    public void listFountains() {
        System.out.println("\nFountains on campus:");
        for (int i = 0; i < fountains.size(); i++) {
            MyCircle fountain = fountains.get(i);
            System.out.println((i + 1) + ". " + fountain + 
                             " (Area: " + String.format("%.2f", fountain.getArea()) + " sq m)");
        }
    }

    /**
     * Gets the campus name
     * @return 
     */
    public String getCampusName() {
        return campusName;
    }
}
