import java.util.*;

public class MySort {
    //静态内部类
    static class Student{
        private int id;
        private int age;
        private String name;

        Student(int id,int age,String name){
            this.id=id;
            this.age=age;
            this.name=name;
        }

        public int getAge() {
            return age;
        }
        public String getName() {
            return name;
        }
        public int getId() {
            return id;
        }
    }

    public static void main(String[] args) {
            Student A = new Student(1,10,"A");
            Student B = new Student(2,20,"B");
            Student C = new Student(3,15,"C");

            List<Student> list = new ArrayList<>();
            list.add(A);
            list.add(B);
            list.add(C);

            list.sort(new Comparator<Student>(){
                @Override
                public int compare(Student a,Student b){
                    return a.getId()-b.getId();
                }
            });

            for(Student s: list){
                System.out.println(s.getName()+":"+s.getAge());
            }
    }
}
