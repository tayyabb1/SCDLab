public class Main {

    public static void main(String[] args){

        Students s1 = new Students();
        Students s2 = new Students();

        s1.name = "Tayyab Khokhar";
        s1.rollNumber = 302;
        

        s2.name = "Danish chughtai";
        s2.rollNumber = 751;

        s1.displayInfo();
        s2.displayInfo();

    }
}