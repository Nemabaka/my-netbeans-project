# Virtual Classroom Management System

**Java Project for Eduvos ITJVA2-34 Module**  
*Student: Khano Nemabaka | Module: Programming in Java*

## 🎥 Video Demo
Coming soon

## 📋 Quick Overview
A complete Java system for managing virtual classroom students with console and GUI interfaces, database integration, and file operations.

## ✨ Features
- ✅ Add/View students with validation
- ✅ Save/Load to text files  
- ✅ MySQL database storage
- ✅ Swing GUI interface
- ✅ Search by email domain
- ✅ JUnit testing

## 🚀 How to Run
1. **Requirements**: Java 17, MySQL, NetBeans
2. **Set up database**:
   ```sql
   CREATE DATABASE virtual_classroom;
   USE virtual_classroom;
   CREATE TABLE students (student_id VARCHAR(20) PRIMARY KEY, name VARCHAR(100), email VARCHAR(150));
