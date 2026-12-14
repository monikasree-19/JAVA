
class Student {

    // Data members
    private int rollNo = 101;
    String name = "Monika";          // Default
    public double mark = 95.5;

    // Methods
    private void displayRollNo() {
        System.out.println("Roll Number: " + rollNo);
    }

    void displayName() {             // Default
        System.out.println("Name: " + name);
    }

    public void displayMark() {
        System.out.println("Mark: " + mark);
    }
  //public void privatedisplay(){
    //displayRollNo();
  }

class Main{
    public static void main(String[] args) {

        Student s = new Student();

        
        s.displayName();
        s.displayMark();
        s.displayRollNo();
    }
}
