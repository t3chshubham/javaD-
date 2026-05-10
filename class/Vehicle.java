// An interface class contains behaviours that a concrete class implements. Write Java code to do the following with respect to interface and concrete classes:

// a. Create an interface class called Vehicle with the following method:

// speed() which returns the speed of the vehicle

// b. Create a concrete class called Car which is a type of Vehicle with the following properties:

// attribute distance and time
// a constructor which takes parameters to set the distance and time
// speed() method which returns the speed of the car (which is distance/time)

// c. Create a main method to create a Car object and call its speed() method. State what would be the speed for your object.



public interface Vehicle {
    float speed();
}