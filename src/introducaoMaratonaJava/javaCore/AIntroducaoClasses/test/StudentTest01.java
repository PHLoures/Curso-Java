package introducaoMaratonaJava.javaCore.AIntroducaoClasses.test;

import introducaoMaratonaJava.javaCore.AIntroducaoClasses.dominio.Student;

public class StudentTest01 {
    public static void main() {
        Student student = new Student();
        student.name = "Pedro";
        student.age = 20;
        student.sexo = 'M';

        System.out.println(student.name);
        System.out.println(student.age);
        System.out.println(student.sexo);
    }
}
