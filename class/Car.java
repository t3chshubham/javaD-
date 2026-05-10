public class Car implements Vehicle{
    private float distance;
    private float time;
    
    //parameterized constructor
    public Car(float distance, float time){
       this.distance=distance;
       this.time=time;
    }

    //setter and getter methods

    //define the method asked by the question
    //method override
    public float speed(){
        float s=distance/time;
        return s;
    }

}