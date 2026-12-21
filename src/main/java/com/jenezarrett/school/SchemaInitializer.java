package com.jenezarrett.school;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
@Component
public class SchemaInitializer {
 private final JdbcTemplate jdbc;
 public SchemaInitializer(JdbcTemplate jdbc){this.jdbc=jdbc;}
 @PostConstruct public void init(){
  jdbc.execute("CREATE TABLE IF NOT EXISTS students(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL,email TEXT NOT NULL,grade TEXT NOT NULL)");
  jdbc.execute("CREATE TABLE IF NOT EXISTS teachers(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL,email TEXT NOT NULL,subject TEXT NOT NULL)");
  jdbc.execute("CREATE TABLE IF NOT EXISTS courses(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL,teacher TEXT NOT NULL,room TEXT NOT NULL)");
  jdbc.execute("CREATE TABLE IF NOT EXISTS attendance(id INTEGER PRIMARY KEY AUTOINCREMENT,student TEXT NOT NULL,date TEXT NOT NULL,status TEXT NOT NULL)");
  jdbc.execute("CREATE TABLE IF NOT EXISTS grades(id INTEGER PRIMARY KEY AUTOINCREMENT,student TEXT NOT NULL,course TEXT NOT NULL,score REAL NOT NULL)");
  jdbc.execute("CREATE TABLE IF NOT EXISTS payments(id INTEGER PRIMARY KEY AUTOINCREMENT,student TEXT NOT NULL,concept TEXT NOT NULL,amount REAL NOT NULL)");
  jdbc.execute("CREATE TABLE IF NOT EXISTS licenses(id INTEGER PRIMARY KEY AUTOINCREMENT, school_name TEXT NOT NULL, contact_email TEXT NOT NULL, license_key TEXT NOT NULL UNIQUE, plan TEXT NOT NULL, status TEXT NOT NULL, expires_on TEXT NOT NULL, created_at TEXT NOT NULL)");
 }
}
