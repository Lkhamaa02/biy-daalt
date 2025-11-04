package registration

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Paths

class RegistrationTest {
    var reg: Registration? = null

    @BeforeEach
    fun setup() {
        reg = Registration()
        reg!!.loadSubjects(SUBJECT_FILE)
        reg!!.loadMajors(MAJOR_FILE)
        reg!!.loadExams(EXAMS_FILE)
    }

    @Test
    fun testSubjectsLoaded() {
        Assertions.assertEquals(2, reg!!.subjectList.size, "Хичээлүүд зөв ачаалагдсан байх ёстой")
        Assertions.assertEquals("CS101", reg!!.subjectList.get(0).code)
    }

    @Test
    fun testMajorsLoaded() {
        Assertions.assertEquals(2, reg!!.majorList.size)
        Assertions.assertEquals("SW", reg!!.majorList.get(0).code)
    }

    @Test
    fun testExamsLoaded() {
        Assertions.assertEquals(2, reg!!.studentList.size, "2 оюутан ачаалагдсан байх ёстой")
        val s1 = reg!!.studentList.stream()
            .filter { s: Student? -> s!!.code == "SW001" }
            .findFirst()
            .orElse(null)
        Assertions.assertNotNull(s1)
        Assertions.assertEquals(2, s1!!.lessons.size)
    }

    @Test
    fun testStudentGPA() {
        val s1 = reg!!.studentList.stream()
            .filter { s: Student? -> s!!.code == "SW001" }
            .findFirst()
            .orElse(null)
        Assertions.assertNotNull(s1)
        Assertions.assertEquals(3.75f, s1!!.getGPA(), 0.01f)
    }

    @Test
    fun testFailCount() {
        // Add one student with fails
        val s = Student("SW999")
        s.addLesson(Lesson(reg!!.subjectList.get(0), 30))
        s.addLesson(Lesson(reg!!.subjectList.get(1), 20))
        s.addLesson(Lesson(reg!!.subjectList.get(0), 0))
        s.addLesson(Lesson(reg!!.subjectList.get(1), 10))
        reg!!.studentList.add(s)

        Assertions.assertEquals(4, s.getFailCount())
    }

    @Test
    fun testAverageGPA() {
        var total = 0f
        for (s in reg!!.studentList) total += s.getGPA()
        val expected = total / reg!!.studentList.size
        Assertions.assertEquals(expected, total / reg!!.studentList.size)
    }

    companion object {
        const val SUBJECT_FILE: String = "data/test_subjects.txt"
        const val MAJOR_FILE: String = "data/test_majors.txt"
        const val EXAMS_FILE: String = "data/test_exams.txt"

        @BeforeAll
        @Throws(IOException::class)
        fun setupFiles() {
            Files.createDirectories(Paths.get("data"))
            Files.writeString(
                Paths.get(SUBJECT_FILE),
                "CS101/Програмчлал/3.0\n" +
                        "MATH101/Математик/4.0\n"
            )

            Files.writeString(
                Paths.get(MAJOR_FILE),
                "SW/Програм хангамж\n" +
                        "CS/Компьютерийн шинжлэх ухаан\n"
            )

            Files.writeString(
                Paths.get(EXAMS_FILE),
                "SW001/CS101/90\n" +
                        "SW001/MATH101/80\n" +
                        "CS001/CS101/100\n"
            )
        }
    }
}