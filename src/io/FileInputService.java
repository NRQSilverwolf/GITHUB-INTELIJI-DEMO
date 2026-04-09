package io;

//File 1 ---> Thread 1 ---\
//File 2 ---> Thread 2 ----> Shared Repository ---> Final ArrayList<Student>
//File 3 ---> Thread 3 ---/

import model.student; // for returned results
import thread.StudentFileReader; // do the actual reading of threaded file
import thread.ThreadSafeGradeRepository; // STORAGE
import exception.FileProcessingException;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class FileInputService {
// VERY IMPOTANT
// This reads one file.
//
//Flow:
//create a repository
//create one StudentFileReader
//start the thread
//wait for it using join()
//get students from repository
//return them as ArrayList<Student>
    public ArrayList<student> readStudentFile(String filename) {
        ThreadSafeGradeRepository repository = new ThreadSafeGradeRepository();
        StudentFileReader reader = new StudentFileReader(filename, repository);

        reader.start(); // used to read the files?

        try {
            reader.join(); // wait until thread finishes before moving on
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new FileProcessingException("Thread interrupted while reading file: " + filename, e);
        }

        return new ArrayList<>(repositorySnapshot(repository).values());
    }

    public ArrayList<student> readMultipleFiles(String[] filenames) { // returns list of students , takes an array of file names
        ThreadSafeGradeRepository repository = new ThreadSafeGradeRepository();
        ArrayList<StudentFileReader> readers = new ArrayList<>(); // list to store all the threads

        for (String filename : filenames) {
            StudentFileReader reader = new StudentFileReader(filename, repository);
            readers.add(reader); // save the thread in the list
            reader.start(); // ACTUALLY START THE THREAD THAT CALLS RUN() !!!!! NOT LIKE RUN()
        }

        for (StudentFileReader reader : readers) {
            // loops through the readers saved earlier
            try {
                reader.join();// waits that each thread is read properly
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new FileProcessingException("Thread interrupted while reading multiple files.", e);
            }
        }

        return new ArrayList<>(repositorySnapshot(repository).values()); //Take all students stored by all threads, convert them into a list, and return them.
    }
// helper method instead of many try / catch
    private ConcurrentHashMap<String, student> repositorySnapshot(ThreadSafeGradeRepository repository) {
        try {
            return repository.getAllStudents();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new FileProcessingException("Interrupted while accessing repository data.", e);
        }
    }
}