package chapter14.treeset;

public class Student implements Comparable<Student> {

    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }



    @Override
    public String toString() {
        return name + " " + score;
    }


    @Override
    public int compareTo(Student other) {
       
        // return Integer.compare(this.score, other.score); 오름차순 
        return Integer.compare(this.score, other.score)*-1;  // 내림차순
        
       
    }
}