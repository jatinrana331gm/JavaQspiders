package Encapsulations;

public class Assignment1 {

    private int sid;
    private String email;
    private long mobile;
    private String classes;
    private int fees;

    // Getters
    public int getSid() {
        return sid;
    }
    public String getEmail() {
        return email;
    }
    public long getMobile() {
        return mobile;
    }
    public String getClasses() {
        return classes;
    }
    public int getFees() {
        return fees;
    }

    // Setters
    public void setSid(int sid) {
        this.sid = sid;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setMobile(long mobile) {
        this.mobile = mobile;
    }
    public void setClasses(String classes) {
        this.classes = classes;
    }
    public void setFees(int fees) {
        this.fees = fees;
    }

    // hashCode
    @Override
    public int hashCode() {
        return sid;  // unique student id
    }

    // equals
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Assignment1 s = (Assignment1) obj;

        return this.sid == s.sid &&
               this.mobile == s.mobile &&
               this.fees == s.fees &&
               this.email.equals(s.email) &&
               this.classes.equals(s.classes);
    }

    // toString
    @Override
    public String toString() {
        return sid + " " + email + " " + mobile + " " + classes + " " + fees;
    }
}
