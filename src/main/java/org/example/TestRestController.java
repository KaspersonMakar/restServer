package org.example;

import org.example.model.Course;
import org.example.model.Enrollment;
import org.example.model.Reviews;
import org.example.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping()
public class TestRestController {
  // POST /students – регистрация нового студента
  @PostMapping("/students")
  public ResponseEntity<String> registerStudent(@RequestBody Map<String, Object> body) {
    return ResponseEntity.status(HttpStatus.CREATED).body("Student created (test response)");
  }

  // GET /students/{studentId} – получение информации о студенте
  @GetMapping("/students/{studentId}")
  public ResponseEntity<Student> getStudent(@PathVariable("studentId") Integer studentId) {
    return ResponseEntity.ok(new Student("1","Vitya", "Vitalich","vova@example.com"));
  }

  // GET /courses – поиск курсов (level, topic, instructor)
  @GetMapping("/courses")
  public ResponseEntity<Course> searchCourses(
      @RequestParam(value = "level", required = false) String level,
      @RequestParam(value = "topic", required = false) String topic,
      @RequestParam(value = "instructor", required = false) String instructor) {
    return ResponseEntity.ok(new Course(1,"Titl1","goodCourse","NeVitya", "beginner",3));
  }

  // POST /courses – создание курса
  @PostMapping("/courses")
  public ResponseEntity<Course> createCourse(@RequestBody Map<String, Object> body) {
    return ResponseEntity.status(HttpStatus.CREATED).body(new Course(1,"Titl1","goodCourse","NeVitya", "beginner",3));
  }

  // GET /courses/{courseId} – получение информации о курсе
  @GetMapping("/courses/{courseId}")
  public ResponseEntity<Course> getCourse(@PathVariable("courseId") Integer courseId) {
    return ResponseEntity.ok(new Course(1,"Titl1","goodCourse","NeVitya", "beginner",3));
  }

  // PUT /courses/{courseId} – редактирование курса
  @PutMapping("/courses/{courseId}")
  public ResponseEntity<Course> updateCourse(
      @PathVariable("courseId") Integer courseId, @RequestBody Map<String, Object> body) {
    return ResponseEntity.ok(new Course(1,"string","string","string", "intermediate",3));
  }

  // POST /enrollments – запись студента на курс
  @PostMapping("/enrollments")
  public ResponseEntity<Enrollment> createEnrollment(@RequestBody Map<String, Object> body) {
    return ResponseEntity.status(HttpStatus.CREATED).body(new Enrollment(1,2,3,6,4,false));
  }

  // PUT /enrollments/{enrollmentId}/progress – обновление прогресса
  @PutMapping("/enrollments/{enrollmentId}/progress")
  public ResponseEntity<Enrollment> updateProgress(
      @PathVariable("enrollmentId") Integer enrollmentId, @RequestBody Map<String, Object> body) {
    return ResponseEntity.ok(new Enrollment(1,2,3,6,4,false));
  }

  // POST /reviews – добавление отзыва
  @PostMapping("/reviews")
  public ResponseEntity<Reviews> addReview(@RequestBody Map<String, Object> body) {
    return ResponseEntity.status(HttpStatus.CREATED).body(new Reviews(2, 1, 4,"Норм"));
  }

  // GET /courses/{courseId}/reviews – список отзывов по курсу
  @GetMapping("/courses/{courseId}/reviews")
  public ResponseEntity<Reviews> getCourseReviews(@PathVariable("courseId") Integer courseId) {
    return ResponseEntity.ok(new Reviews(2, 1, 3,"Норм"));
  }

  // GET /enrollments/{enrollmentId}/certificate – получение сертификата (pdf по спецификации)
  @GetMapping("/enrollments/{enrollmentId}/certificate")
  public ResponseEntity<String> getCertificate(@PathVariable("enrollmentId") Integer enrollmentId) {
    // Для теста просто строка, вместо реального PDF
    return ResponseEntity.ok("Certificate for enrollmentId=" + enrollmentId + " (test response)");
  }
}
