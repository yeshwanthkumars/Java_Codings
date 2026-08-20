package com.yesh.java.equalshashcode;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Person{

    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Person(String name) {
        this.name = name;
    }

    public String toString(){
        return "Person: "+getName();
    }

    public boolean equals(Object o){
        if(o==null || getClass() != o.getClass()){
            return false;
        }
        if(o==this){
            return true;
        }


        Person p = (Person) o;
        //return Objects.equals(p.name,this.name);
        return p.name == this.name;

    }

    public int hashCode(){
        return Objects.hashCode(name);
    }
}

public class HashCodeEquals {


    public static void main(String args[]){

        Person s1 = new Person("Yeshwanth");
        Person s2 = new Person("Yeshwanth");

        Set<Person> person = new HashSet<>();
        person.add(s1);
        person.add(s2);

        System.out.println(person);

        System.out.println(s1.equals(s2));

        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(person.size());
    }
}