import data.TeacherInfo
import university.Student
import university.UniversitySystem

fun main() {
    task92()
}

/*
* 92.Person ümumi classı yaradın name və age olsun getİnfo funksiyası olsun.
* Student və Teacher class-ları ondan törənsin, Student classında əlavə olaraq faculty olsun,
* Teacher classında isə subject olsun. University system classı yaradın student teacher add
* eləmək və onları list şəklində göstərmək və filterləmək funksiyaları olsun(high-order).
* Admin kimi login olsun ekranda hansı prosesi yerinə yetirmək olarsa sıra ilə görünsün,
* bir də çıxış etmək olsun seçilən prosesi yerinə yetirsin.
*/

fun task92() {
    val universitySystem = UniversitySystem()
    println("Username-i daxil edin:")
    val username = readln()
    println("Password-u daxil edin:")
    val password = readln()

    when {
        username == "admin" && password == "1234" -> {
            login(universitySystem)
        }

        username != "admin" && password == "1234" -> {
            println("Istifadeci adi sehvdir!")
        }

        username == "admin" && password != "1234" -> {
            println("Parol sehvdir")
        }

        else -> {
            println("Melumatlar sehvdir")
        }
    }
}

fun login(universitySystem: UniversitySystem) {
    println("Giris ugurludur!")

    while (true) {
        println(
            """
                Secim edin:
                1. Sagird elave et
                2. Muellim elave et
                3. Sagirdleri goster
                4. Muellimleri goster
                5. Yasi 15-den boyuk sagirdleri goster
                6. Cixis et
            """.trimIndent()
        )

        val choice = readln().toInt()
        when (choice) {
            1 -> {
                println("Sagirdin adi:")
                val name = readln()
                println("Sagirdin yasi:")
                val age = readln().toInt()
                println("Sagirdin fakultesi:")
                val faculty = readln()

                val student = Student(name, age, faculty)
                universitySystem.addStudent(student)
            }

            2 -> {
                println("Muellimin adi:")
                val name = readln()
                println("Muellin yasi:")
                val age = readln().toInt()
                println("Muellimin fenni:")
                val subject = readln()

                val teacher = TeacherInfo(name, age, subject)
                universitySystem.addTeacher(teacher)
            }

            3 -> {
                universitySystem.showStudents()
            }

            4 -> {
                universitySystem.showTeachers()
            }

            5 -> {
                val filteredStudent = universitySystem.filterStudent { it.age > 15 }
                filteredStudent.forEach {
                    println(it.getInfo())
                }
            }

            6 -> {
                println("Cixis olunur..")
                return
            }
            else -> {
                println("Secim yanlisdir! Yeniden secim edin!")
            }
        }
    }
}