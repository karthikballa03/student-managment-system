 
public class Student {
    private int studentId;
    private String rollNumber;
    private String fullName;
    private String email;
    private String phone;
    private String department;
    private int year;
    private String section;
    private double attendance;

    public Student(String rollNumber, String fullName,
                   String email, String phone,
                   String department, int year,
                   String section, double attendance) {

        this.rollNumber = rollNumber;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.year = year;
        this.section = section;
        this.attendance = attendance;
    }

    public String getRollNumber() { return rollNumber; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDepartment() { return department; }
    public int getYear() { return year; }
    public String getSection() { return section; }
    public double getAttendance() { return attendance; }
}
