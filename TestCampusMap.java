/**
 * TestCampusMap.java
 * 
 */
public class TestCampusMap {
    public static void main(String[] args) {
        System.out.println("=== Creating University Campus Map ===\n");

        // Create a new campus map
        CampusMap campus = new CampusMap("Springfield University");

        // Add buildings to the campus 
        System.out.println("--- Adding Buildings ---");
        
        // Science Hall
        MyRectangle scienceHall = new MyRectangle(400, 600, 600, 400);
        campus.addBuilding(scienceHall);
        
        // Library 
        MyRectangle library = new MyRectangle(100, 300, 300, 100);
        campus.addBuilding(library);
        
        // Lecture Rooms 
        MyRectangle lectureRoom1 = new MyRectangle(700, 800, 800, 700);
        MyRectangle lectureRoom2 = new MyRectangle(820, 800, 920, 700);
        MyRectangle lectureRoom3 = new MyRectangle(700, 680, 800, 580);
        MyRectangle lectureRoom4 = new MyRectangle(820, 680, 920, 580);
        MyRectangle lectureRoom5 = new MyRectangle(760, 560, 860, 460);
        
        campus.addBuilding(lectureRoom1);
        campus.addBuilding(lectureRoom2);
        campus.addBuilding(lectureRoom3);
        campus.addBuilding(lectureRoom4);
        campus.addBuilding(lectureRoom5);
        
        System.out.println();

        // Add central fountain
        System.out.println("--- Adding Fountains ---");
        MyCircle centralFountain = new MyCircle(500, 500, 30);
        campus.addFountain(centralFountain);
        
        // Add smaller fountains
        MyCircle fountain2 = new MyCircle(200, 200, 15);
        MyCircle fountain3 = new MyCircle(800, 750, 20);
        campus.addFountain(fountain2);
        campus.addFountain(fountain3);
        
        System.out.println();

        // Add walkways connecting buildings
        System.out.println("--- Adding Walkways ---");
        
        // Connect Science Hall to Library
        campus.addWalkway(scienceHall, library);
        
        // Connect Science Hall to each lecture room
        campus.addWalkway(scienceHall, lectureRoom1);
        campus.addWalkway(scienceHall, lectureRoom2);
        campus.addWalkway(scienceHall, lectureRoom3);
        campus.addWalkway(scienceHall, lectureRoom4);
        campus.addWalkway(scienceHall, lectureRoom5);
        
        // Connect Library to lecture rooms
        campus.addWalkway(library, lectureRoom1);
        campus.addWalkway(library, lectureRoom5);
        
        // Connect lecture rooms to each other 
        campus.addWalkway(lectureRoom1, lectureRoom2);
        campus.addWalkway(lectureRoom3, lectureRoom4);
        campus.addWalkway(lectureRoom1, lectureRoom3);
        campus.addWalkway(lectureRoom5, lectureRoom3);
        
        System.out.println();

        // Display campus summary
        campus.printCampusSummary();

    
        System.out.println("--- Testing Calculation Methods ---");
        System.out.println("Total Walkway Length: " + 
                         String.format("%.2f", campus.calculateTotalWalkwayLength()) + " meters");
        System.out.println("Total Fountain Area: " + 
                         String.format("%.2f", campus.calculateTotalFountainArea()) + " square meters");
        System.out.println("Total Building Area: " + 
                         String.format("%.2f", campus.calculateTotalBuildingArea()) + " square meters");
        System.out.println();

      
        System.out.println("--- Testing Walkway Existence ---");
        System.out.println("Is there a walkway from Science Hall to Library? " + 
                         campus.isWalkwayFromTo(scienceHall, library));
        System.out.println("Is there a walkway from Library to Science Hall? " + 
                         campus.isWalkwayFromTo(library, scienceHall));
        System.out.println("Is there a walkway from Lecture Room 1 to Lecture Room 2? " + 
                         campus.isWalkwayFromTo(lectureRoom1, lectureRoom2));
        System.out.println("Is there a walkway from Lecture Room 2 to Lecture Room 4? " + 
                         campus.isWalkwayFromTo(lectureRoom2, lectureRoom4));
        System.out.println();

        // Test error handling - try to add walkway to non-existent building
        System.out.println("--- Testing Error Handling ---");
        MyRectangle nonExistentBuilding = new MyRectangle(50, 50, 80, 20);
        campus.addWalkway(scienceHall, nonExistentBuilding);
        System.out.println();

        // List all components
        campus.listBuildings();
        campus.listWalkways();
        campus.listFountains();

       
        System.out.println("\n--- Campus Statistics ---");
        System.out.println("Number of Buildings: " + campus.getBuildingCount());
        System.out.println("Number of Walkways: " + campus.getWalkwayCount());
        System.out.println("Number of Fountains: " + campus.getFountainCount());
        System.out.println("Average Walkway Length: " + 
                         String.format("%.2f", campus.calculateTotalWalkwayLength() / 
                         campus.getWalkwayCount()) + " meters");
        System.out.println("Average Building Area: " + 
                         String.format("%.2f", campus.calculateTotalBuildingArea() / 
                         campus.getBuildingCount()) + " square meters");

        System.out.println("\n=== Campus Map Testing Completed Successfully! ===");
    }
}
