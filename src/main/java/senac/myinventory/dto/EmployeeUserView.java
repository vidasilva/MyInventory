package senac.myinventory.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import javax.swing.JLabel;
import senac.myinventory.repository.EmployeeJPA;

@Entity
@Table(name = "EmployeeUserView")
public class EmployeeUserView {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "job")
    private String job;

    @Column(name = "salary")
    private float salary;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "hire_date")
    private String hireDate;

    public EmployeeUserView() {
    }

    public EmployeeUserView(Long employeeId, String employeeName, String employeeEmail, String employeePosition, float employeeSalary, String employeeUsername, String employeePassword, String hireDate) {
        this.id = employeeId;
        this.name = employeeName;
        this.email = employeeEmail;
        this.job = employeePosition;
        this.salary = employeeSalary;
        this.username = employeeUsername;
        this.password = employeePassword;
        this.hireDate = hireDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    public static void getTotalEmployee(JLabel label) {
        Long totalEmployee = EmployeeJPA.getTotalEmployee();
        label.setText(Long.toString(totalEmployee));
    }

}
