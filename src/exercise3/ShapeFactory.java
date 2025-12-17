package exercise3;

public class ShapeFactory {

    public void getShape(){
        new Circle().draw();
        new Square().draw();
        new Rectangle().draw();

    }
}
