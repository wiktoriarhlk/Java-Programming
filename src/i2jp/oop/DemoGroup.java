// File: src/i2jp/oop/DemoGroup.java
// Author: Tomasz Orzechowski (Introduction to Java Programming - Lab. 5)
// Description:
//   Demonstrates creating groups, adding students, and preventing
//   duplicate group assignments through the shared GroupRegistry.

package i2jp.oop;

public class DemoGroup {
    public static void main(String[] args) {
        Group g1 = new Group("G1", "Java Monday");
        Student a = new Student("Anna", "Kowalska", "15.03.2003", Person.Gender.FEMALE, "S12345");
        Student b = new Student("Piotr", "Nowak", "02.09.2002", Person.Gender.MALE, "S99999");

        System.out.println(g1.addStudent(a) ? "Added Anna to G1" : "Failed Anna");
        System.out.println(g1.addStudent(b) ? "Added Piotr to G1" : "Failed Piotr");

        Group g2 = new Group("G2", "Java Friday");
        System.out.println(g2.addStudent(b)
                ? "Moved Piotr to G2"
                : "Move failed: Piotr already in group " + GroupRegistry.assignedGroup(b.getId()));
    }
}
