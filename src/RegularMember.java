/**
 * This class represents a Regular Member of the gym. It extends the GymMember class and includes additional attributes and methods specific to regular members.
 * It includes methods to track attendance, upgrade the plan, and revert the membership status.
 *
 * @author Agraz Adhikari
 * @version 1.0
 */
public class RegularMember extends GymMember {

    private final int attendanceLimit = 30;
    private boolean isELigibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;


    /**
     * Given the parameters, these are the constructor for the RegularMember class
     * @param id includes the id of the regular member
     * @param name includes the name of the regular member
     * @param location include the location of the regular member
     * @param phone include the phone number of the regular member
     * @param email inlcude the email address of the regular member
     * @param gender include the gender of the regular member
     * @param DOB includes the date of birth of the regular member
     * @param membershipStartDate includes the membership start date of the regular member
     * @param personalTrainer includes the name of the personal trainer of the regular member
     */
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.isELigibleForUpgrade = false;
        this.referralSource = referralSource;
        this.plan = "Basic";
        this.price = 6500;
    }

    public int getAttendanceLimit() {
        return attendanceLimit;
    }

    public boolean getIsELigibleForUpgrade() {
        return isELigibleForUpgrade;
    }

    public String getRemovalReason() {
        return removalReason;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public String getPlan() {
        return plan;
    }

    public double getPrice() {
        return price;
    }

    /**
     * This method marks the attendance of the member
     * This also adds the loyalty points of the members
     */
    @Override
    public void markAttendance() {
        if (isActiveStatus) {
            attendance++;
            loyaltyPoints += 5;
            if (attendance >= attendanceLimit) {
                isELigibleForUpgrade = true;
            }
        }
    }

    /**
     * This method indicates the price of the plans
     * 
     * @param plan takes the plan choosen by the member
     * 
     * @return the price of the plans choosen by the user
     */
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1;
        }
    }

    /**
     * A method which upgrades the plan of the member
     * 
     * @param nPlan takes the new plan to be upgraded
     * 
     * @return String message indicationg the result of the upgrade
     */
    public String upgradePlan(String nPlan) {
        if (!isELigibleForUpgrade) {
            return "You are not eligible for an upgrade";
        }

        if (plan.equals(nPlan)) {
            return "You are already on the " + nPlan + " plan";
        }

        double nPrice = getPlanPrice(nPlan);
        if (nPrice == -1) {
            return "The plan you've entered is not valid";
        }

        plan = nPlan;
        price = nPrice;
        return ("You have successfully upgraded to the " + nPlan + " plan");
    }

    /**
     * A method that reverts the membership data of the member
     * 
     * @param reason takes the reason given by the user
     */
    public void revertRegularMember(String reason) {
        super.resetMember();
        plan = "Basic";
        price = 6500;
        isELigibleForUpgrade = false;
        removalReason = reason;
    }

    /**
     * A method that displays the information given by the member.
     * Also displays the removal reason if input by the member.
     */
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}
