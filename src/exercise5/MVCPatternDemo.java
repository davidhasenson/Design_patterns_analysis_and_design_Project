package exercise5;

public class MVCPatternDemo {
    void main(){

        StudentController studentController = new StudentController();

        studentController.setStudentName("TestName");
        studentController.setStudentRollNo("1234");
        getStudentFromDataBase(studentController);

        studentController.setStudentName("TestName1");
        studentController.setStudentRollNo("1254");
        getStudentFromDataBase(studentController);

        studentController.updateView();
    }

    public StudentController getStudentFromDataBase(StudentController s) {

        return s;
    }
}
