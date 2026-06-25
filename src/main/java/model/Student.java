package model;


public class Student {

    private int id;
    private String name;
    private String rollno;
    private String location;
    private String branch;

    public Student() {
        // default constructor
    }

    // constructor for INSERT
    public Student(String name, String rollno, String location, String branch) {
        this.name = name;
        this.rollno = rollno;
        this.location = location;
        this.branch = branch;
    }

    // constructor for UPDATE
    public Student(int id, String name, String rollno, String location, String branch) {
        this.id = id;
        this.name = name;
        this.rollno = rollno;
        this.location = location;
        this.branch = branch;
    }

    // ✅ Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getRollno() {
        return rollno;
    }
    public void setRollno(String rollno) {
        this.rollno = rollno;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
}

