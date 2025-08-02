package university

import data.TeacherInfo

class UniversitySystem {
    private val students = mutableListOf<Student>()
    private val teachers = mutableListOf<TeacherInfo>()

    fun addStudent(student: Student){
        students.add(student)
    }

    fun addTeacher(teacher: TeacherInfo) {
        teachers.add(teacher)
    }

    fun showStudents(){
        println("Sagirdler:")
        students.forEach { student ->
            println(student.getInfo())
        }
    }

    fun showTeachers(){
        println("Muellimler:")
        teachers.forEach {
            println("Adi:${it.name}, Kecdiyi fenn:${it.subject}")
        }
    }

    fun filterStudent(predicate: (Student) -> Boolean): List<Student>{
        return students.filter(predicate)
    }
}