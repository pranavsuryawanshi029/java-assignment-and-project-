// Q12. Package 'Sun' with classes Stars and Planet (see the Sun/ folder).
//      Class Satellite calls all methods of the package classes.
//
// Compile (from the project root):  javac Sun/*.java Assignment12.java
// Run:                              java Assignment12
import Sun.Stars;
import Sun.Planet;

class Satellite {
    void display() {
        Stars star = new Stars();
        Planet planet = new Planet();

        star.showName();
        star.showTemperature();
        planet.showName();
        planet.showOrbit();
        System.out.println("Satellite: The Moon orbits the Earth.");
    }
}

public class Assignment12 {
    public static void main(String[] args) {
        Satellite s = new Satellite();
        s.display();
    }
}
