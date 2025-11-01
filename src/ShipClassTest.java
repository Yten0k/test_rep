import static org.junit.jupiter.api.Assertions.*;

class ShipClassTest {

    boolean CorrectColculation(Object object, Object meaning){
        return object.equals(meaning);
    }

    @org.junit.jupiter.api.Test
    void buildShip() {
        ShipClass ship = new ShipClass(3,1,1);
        System.out.println( CorrectColculation(ship.buildShip(1,2),true));
        System.out.println(CorrectColculation(ship.buildShip(2,2),false));
        System.out.println(CorrectColculation(ship.buildShip(1,3),true));
    }

    @org.junit.jupiter.api.Test
    void postShip() {
    }
}