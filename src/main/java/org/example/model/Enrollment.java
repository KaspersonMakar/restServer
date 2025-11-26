package org.example.model;

public record Enrollment(int id, int studentId, int courseId, int progress, int completedLessons, boolean isCompleted) {}
