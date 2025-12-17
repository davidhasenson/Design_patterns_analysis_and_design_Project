package exercise1;

public class SingletonPatternDemo {

    void main(){
        SingleObject sObj = SingleObject.getInstance();
        sObj.showMessage();
    }
}
