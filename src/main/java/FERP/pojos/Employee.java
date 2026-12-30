package FERP.pojos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Employee {
    private String firstName;
    private String secondName;
    private String thirdName;
    private String lastName;
    private String phone;
    private String branch;
    private String group;
    private String userType;

    // Getters
    public String getFirstName() { return firstName; }
    public String getSecondName() { return secondName; }
    public String getThirdName() { return thirdName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getBranch() { return branch; }
    public String getGroup() { return group; }
    public String getUserType() { return userType; }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setSecondName(String secondName) { this.secondName = secondName; }
    public void setThirdName(String thirdName) { this.thirdName = thirdName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setBranch(String branch) { this.branch = branch; }
    public void setGroup(String group) { this.group = group; }
    public void setUserType(String userType) { this.userType = userType; }
}