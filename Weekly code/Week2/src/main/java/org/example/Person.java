package org.example;

public class Person {
    public String name;
    public int age;
    public static int count = 0;
    public static int max = 67;

    public static void main(String[] args){
        Person p = new Person();
        p.name = new String("Alice");
        p.age = 19;
        count +=1;

        Person p2 = new Person();
        count ++;
        p2.name = "Bob";
        p2.age = 20;

        System.out.println(p.name);
        System.out.println(p.age);
        System.out.println(p);
        System.out.println(p2);
        System.out.println(count);
        System.out.println(p.equals(p2));
        System.out.println(p == p2);
    }

    @Override
    public String toString(){
        return name + "(age: " + age + ")";
    }

    @Override
    public boolean equals(Object o){
        if (!(o instanceof Person)){
            return false;
        }

        Person other = (Person) o;
        return this.name.equals(other.name) && this.age == other.age;

    }

}
