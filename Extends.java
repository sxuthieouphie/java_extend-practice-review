class Extends {

    static class Person{

        String name;
        int age;

        Person(String name, int age){       //constructor
            this.name = name;
            this.age = age;
        }

        void display(){
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        }
    }

    static class Student extends Person{
        String section;

            Student(String name, int age, String section){      //student constructor + the additional section variable
                super(name,age);
                this.section = section;
            }

            @Override 
            void display(){
                super.display();
                System.out.println("Section: " + section);
            }
    }

    public static void main(String[] args) {
        
        Student s1 = new Student("Lucia", 23, "Section A");
        Student s2 = new Student("Jason", 25, "Section C");
        s1.display();
        s2.display();
        
    }
}