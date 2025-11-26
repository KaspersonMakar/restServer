package org.example.model;

public record Course(
    int id, String title, String description, String instructor, String level, int duration) {}
