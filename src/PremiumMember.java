
/**
 * This class represents a Premium Member in the Gym Management System.
 * It extends the GymMember class and includes additional attributes and methods specific to premium members.
 *
 * @author Agraz Adhikari
 * @version 1.0
 */
public class PremiumMember extends GymMember {

    private final double premiumCharge = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    /**
     * Given the parameters, these are the constructor for the PremiumMember class
     * @param id includes the id of the premium member
     * @param name includes the name of the premium member
     * @param location include the location of the premium member
     * @param phone include the phone number of the premium member
     * @param email inlcude the email address of the premium member
     * @param gender include the gender of the premium member
     * @param DOB includes the date of birth of the premium member
     * @param membershipStartDate includes the membership start date of the premium member
     * @param personalTrainer includes the name of the personal trainer of the premium member
     */

    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    public double getPremiumCharge() {
        return premiumCharge;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean getIsFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    /**
     * This method marks the attendance of the members.
     * Also provides the loyalty points accordingly by their actSive status.
     */
    @Override
    public void markAttendance() {
        if (isActiveStatus) {
            attendance++;
            loyaltyPoints += 5;
            System.out.println("The attendance has been marked for the ID: " + this.id);
        }
    }

    /**
     * A method that providest the information about their due amount.
     * 
     * @param amount deals with the amount payed for their membership status.
     * 
     * @return the remaining amount to be paid by the user.
     */
    public String payDueAmount(double amount) {
        if (this.isFullPayment) {
            return "The full payment has been received for this member: " + this.id;
        }

        if (amount > this.premiumCharge - this.paidAmount) {
            return "The amount entered is more than the due amount for this member: " + this.id;
        }

        this.paidAmount += amount;
        if (this.paidAmount == this.premiumCharge) {
            this.isFullPayment = true;
        }
        double remainingAmount = this.premiumCharge - this.paidAmount;
        return "The amount has been paid for this member: " + this.id + " and the remaining amount is: " + remainingAmount;
    }

    /**
     * This method calculates the discount amount of the premium members.
     * The discount is only applied when the full amount is paid.
     */
    public void calculateDiscount() {
        if (this.isFullPayment) {
            this.discountAmount = this.premiumCharge * 0.1;
            System.out.println("The discount amount for this member: " + this.id + " is: " + this.discountAmount);
        } else {
            System.out.println("Discount can't be assigned to member: " + this.id + " as the full payment is not received");
        }
    }

    /**
     * This method is used to revert the premium member.
     * Also clears out the input entered by the member.
     */
    public void revertPremiumMeber() {
        super.resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
        System.out.println("The premium membership has been reverted for the member: " + this.id);
    }

    /**
     * This method is used to display the details of the premium members.
     */
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Personal Trainer: " + this.personalTrainer);
        System.out.println("Full Payment: " + this.isFullPayment);
        System.out.println("Paid Amount: " + this.paidAmount);

        if (this.isFullPayment) {
            System.out.println("Discount Amount: " + this.discountAmount);
        }
        System.out.println("Remaining Amount: " + (this.premiumCharge - this.paidAmount));
    }
}
