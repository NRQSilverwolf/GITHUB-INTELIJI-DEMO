package thread;
// DON'T USE IF CONDITIONS TO WAKE UP THREADS (doesn't always work)
import java.util.concurrent.ConcurrentHashMap;
import model.student;

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

public class ThreadSafeGradeRepository {

    //ATTRIBUTES
       //Concurrent Hash Map is basically Hash map + Synchronization
       // Safe for Multiple threads
    private final ConcurrentHashMap<String, student> studentRecords;
    private boolean dataAvailable;


//CONSTRUCTOR
    public ThreadSafeGradeRepository() {
        //Start with Empty Storage
        this.studentRecords = new ConcurrentHashMap<>();
        this.dataAvailable = false;
    }

    public synchronized void addStudent(student student) {
        //synchronized = only one thread at a time. + saves changes for next thread.
        if (student != null)  {
            studentRecords.put(student.getStudentID(), student);
            // 13 = ahmed
            dataAvailable = true;
            notifyAll(); // wakes up any threads that were waiting
        }
    }
// gets a student using ID
    public synchronized student getStudentById(String studentId) throws InterruptedException {
        while (!dataAvailable && studentRecords.isEmpty()) {
            wait(); // since no data + map empty = thread is sleeping
        }
        return studentRecords.get(studentId);
    }

    public synchronized ConcurrentHashMap<String, student> getAllStudents() throws InterruptedException {
        while (!dataAvailable && studentRecords.isEmpty()) {
            wait(); // same idea waits if there is no data but it gets the full map
        }
        return studentRecords;
    }

    public synchronized int size() {
        return studentRecords.size();
        //returns number of students
    }

    public synchronized boolean isEmpty() {
        return studentRecords.isEmpty();
        // checks if empty
    }
}