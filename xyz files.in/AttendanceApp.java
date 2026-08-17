import java.util.*;

    class Attendance {
        int id;
        String name;
        Map<String, List<Boolean>> attendance; // Subject -> List of attendance (true = present, false = absent)

        public Attendance(int id, String name) {
            this.id = id;
            this.name = name;
            this.attendance = new HashMap<>();
        }

        public void addSubject(String subject) {
            if (!attendance.containsKey(subject)) {
                attendance.put(subject, new ArrayList<>());
            }
        }

        public void markAttendance(String subject, boolean isPresent) {
            if (attendance.containsKey(subject)) {
                attendance.get(subject).add(isPresent);
            } else {
                System.out.println("Subject not found for student " + name);
            }
        }
    }

    class AttendanceManagementSystem {
        List<Attendance> students;
        List<String> subjects;
        Map<String, String> timetable; // Day -> Subject

        public AttendanceManagementSystem() {
            students = new ArrayList<>();
            subjects = new ArrayList<>();
            timetable = new HashMap<>();
        }

        public void addStudent(int id, String name) {
            students.add(new Attendance(id, name));
        }

        public void addSubject(String subject) {
            subjects.add(subject);
            for (Attendance student : students) {
                student.addSubject(subject);
            }
        }

        public void setTimetable(String day, String subject) {
            if (subjects.contains(subject)) {
                timetable.put(day, subject);
            } else {
                System.out.println("Subject not found.");
            }
        }

        public void markAttendance(int studentId, String subject, boolean isPresent) {
            for (Attendance student : students) {
                if (student.id == studentId) {
                    student.markAttendance(subject, isPresent);
                    return;
                }
            }
            System.out.println("Student not found.");
        }

        public void displayAttendance() {
            for (Attendance student : students) {
                System.out.println("Attendance for " + student.name + ":");
                for (Map.Entry<String, List<Boolean>> entry : student.attendance.entrySet()) {
                    System.out.println("  Subject: " + entry.getKey());
                    System.out.println("  Attendance: " + entry.getValue());
                }
            }
        }

        public void displayTimetable() {
            System.out.println("Timetable:");
            for (Map.Entry<String, String> entry : timetable.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    public class AttendanceApp {
        public static void main(String[] args) {
            AttendanceManagementSystem system = new AttendanceManagementSystem();
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\nAttendance Management System");
                System.out.println("1. Add Student");
                System.out.println("2. Add Subject");
                System.out.println("3. Set Timetable");
                System.out.println("4. Mark Attendance");
                System.out.println("5. Display Attendance");
                System.out.println("6. Display Timetable");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Student Name: ");
                        String name = scanner.nextLine();
                        system.addStudent(id, name);
                        break;
                    case 2:
                        System.out.print("Enter Subject Name: ");
                        String subject = scanner.nextLine();
                        system.addSubject(subject);
                        break;
                    case 3:
                        System.out.print("Enter Day: ");
                        String day = scanner.nextLine();
                        System.out.print("Enter Subject for the Day: ");
                        String timetableSubject = scanner.nextLine();
                        system.setTimetable(day, timetableSubject);
                        break;
                    case 4:
                        System.out.print("Enter Student ID: ");
                        int studentId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Subject: ");
                        String attendanceSubject = scanner.nextLine();
                        System.out.print("Mark Present (true/false): ");
                        boolean isPresent = scanner.nextBoolean();
                        system.markAttendance(studentId, attendanceSubject, isPresent);
                        break;
                    case 5:
                        system.displayAttendance();
                        break;
                    case 6:
                        system.displayTimetable();
                        break;
                    case 7:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }


