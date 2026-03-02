
/**
 * Root Class of the Gym Management System
 * This class is an abstract class which contains the common attributes and methods for all the members of the gym
 *
 * @author Agraz Adhikari
 * @version 1.0
 */
abstract class GymMember {

    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean isActiveStatus;

    /**
     * Given the parameters, these are the constructor for the GymMember class
     *
     * @param id includes the id of the gym member
     * @param name includes the name of the gym member
     * @param location include the location of the gym member
     * @param phone include the phone number of the gym member
     * @param email inlcude the email address of the gym member
     * @param gender include the gender of the gym member
     * @param DOB includes the date of birth of the gym member
     * @param membershipStartDate includes the membership start date of the gym
     * member
     * @param personalTrainer includes the name of the personal trainer of the
     * gym member
     */
    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.isActiveStatus = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public String getDOB() {
        return DOB;
    }

    public String getMembershipStartDate() {
        return membershipStartDate;
    }

    public int getAttendance() {
        return attendance;
    }

    public double getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public boolean getIsActiveStatus() {
        return isActiveStatus;
    }

    public abstract void markAttendance();

    public void activateMembership() {
        this.isActiveStatus = true;
        System.out.println("The Membership staus has been activateed for this ID: " + this.id);
    }

    public void deactivateMembership() {
        if (this.isActiveStatus) {
            this.isActiveStatus = false;
            System.out.println("The Membership staus has been deactivated for this ID: " + this.id);
        } else {
            System.out.println("The Membership staus was deavtivated deactivated by this ID: " + this.id);
        }
    }

    public void resetMember() {
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.isActiveStatus = false;
        System.out.println("The Membership staus has been reset for this ID: " + this.id);
    }


    public void displayDetails() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Location: " + this.location);
        System.out.println("Phone: " + this.phone);
        System.out.println("Email: " + this.email);
        System.out.println("Gender: " + this.gender);
        System.out.println("DOB: " + this.DOB);
        System.out.println("Membership Start Date: " + this.membershipStartDate);
        System.out.println("Attendance: " + this.attendance);
        System.out.println("Loyalty Points: " + this.loyaltyPoints);
        System.out.println("ActiveStatus: " + this.isActiveStatus);
    }
}
