import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JScrollPane;

/**
 * Gym Membership Management System GUI This program creates a GUI for managing
 * gym memberships, including adding members, marking attendance, and displaying
 * member details.
 *
 * @author Agraz Adhikari
 * @version 1.0
 */
public class GymGUI {

    public static ArrayList<GymMember> gymMembers = new ArrayList<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("CYBORG FACTORY GYM");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Membership Type Radio Buttons
        JLabel membershipType = new JLabel("Select Member Type:");
        membershipType.setBounds(30, 20, 150, 25);

        JRadioButton regularMemberRadioButton = new JRadioButton("Regular Member");
        regularMemberRadioButton.setBounds(180, 20, 150, 25);

        JRadioButton premiumMemberRadioButton = new JRadioButton("Premium Member");
        premiumMemberRadioButton.setBounds(330, 20, 150, 25);

        ButtonGroup memberTypeGroup = new ButtonGroup();
        memberTypeGroup.add(regularMemberRadioButton);
        memberTypeGroup.add(premiumMemberRadioButton);

        // Creating membership info panel
        JPanel membershipInfoPanel = new JPanel();
        membershipInfoPanel.setLayout(null);
        membershipInfoPanel.setBounds(30, 60, 420, 320);
        membershipInfoPanel.setBorder(BorderFactory.createTitledBorder("Membership Information"));

        // Membership Info Panel
        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(20, 30, 100, 25);

        JTextField idField = new JTextField();
        idField.setBounds(140, 30, 150, 25);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 60, 100, 25);

        JTextField nameField = new JTextField();
        nameField.setBounds(140, 60, 150, 25);

        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setBounds(20, 90, 100, 25);

        JTextField locationField = new JTextField();
        locationField.setBounds(140, 90, 150, 25);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(20, 120, 100, 25);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(140, 120, 150, 25);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(20, 150, 100, 25);

        JTextField emailField = new JTextField();
        emailField.setBounds(140, 150, 150, 25);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(20, 180, 100, 25);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(140, 180, 70, 25);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(220, 180, 100, 25);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel dateOfBirthLabel = new JLabel("DOB:");
        dateOfBirthLabel.setBounds(20, 210, 100, 25);

        JComboBox<String> dateOfBirthYear = new JComboBox<>(new String[] { "2025", "2024", "2023", "2022", "2021",
                "2020", "2019", "2018", "2017", "2016", "2015", "2014", "2013", "2012", "2011", "2010", "2009", "2008",
                "2007", "2006", "2005", "2004", "2003", "2002", "2001", "2000" });
        JComboBox<String> dateOfBirthMonth = new JComboBox<>(new String[] { "January", "February", "March", "April",
                "May", "June", "July", "August", "September", "October", "November", "December" });
        JComboBox<String> dateOfBirthDay = new JComboBox<>(new String[] { "01", "02", "03", "04", "05", "06", "07",
                "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24",
                "25", "26", "27", "28", "29", "30", "31" });
        dateOfBirthYear.setBounds(140, 210, 60, 25);
        dateOfBirthMonth.setBounds(210, 210, 60, 25);
        dateOfBirthDay.setBounds(280, 210, 60, 25);

        JLabel membershipStartLabel = new JLabel("Membership Start:");
        membershipStartLabel.setBounds(20, 240, 150, 25);

        JComboBox<String> membershipStartYear = new JComboBox<>(
                new String[] { "2025", "2024", "2023", "2022", "2021", "2020" });
        JComboBox<String> membershipStartMonth = new JComboBox<>(new String[] { "January", "February", "March", "April",
                "May", "June", "July", "August", "September", "October", "November", "December" });
        JComboBox<String> membershipStartDay = new JComboBox<>(new String[] { "01", "02", "03", "04", "05", "06", "07",
                "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24",
                "25", "26", "27", "28", "29", "30", "31" });
        membershipStartYear.setBounds(140, 240, 60, 25);
        membershipStartMonth.setBounds(210, 240, 60, 25);
        membershipStartDay.setBounds(280, 240, 60, 25);

        JLabel paidLabel = new JLabel("Paid Amount:");
        paidLabel.setBounds(20, 270, 150, 25);

        JTextField paidField = new JTextField();
        paidField.setBounds(140, 270, 150, 25);
        paidField.setEditable(false);

        // Additional Info Panel
        JPanel additionalInfoPanel = new JPanel();
        additionalInfoPanel.setLayout(null);
        additionalInfoPanel.setBounds(30, 390, 420, 120);
        additionalInfoPanel.setBorder(BorderFactory.createTitledBorder("Additional Information"));

        JLabel referralLabel = new JLabel("Referral Source:");
        referralLabel.setBounds(20, 30, 150, 25);

        JTextField referralField = new JTextField();
        referralField.setBounds(140, 30, 150, 25);
        referralField.setEditable(true);

        JLabel removalLabel = new JLabel("Removal Reason:");
        removalLabel.setBounds(20, 60, 150, 25);

        JTextField removalField = new JTextField();
        removalField.setBounds(140, 60, 150, 25);

        JLabel trainerLabel = new JLabel("Trainer's Name:");
        trainerLabel.setBounds(20, 90, 150, 25);

        JTextField trainerField = new JTextField();
        trainerField.setBounds(140, 90, 150, 25);
        trainerField.setEditable(false);

        // Membership Type information for regular members
        JPanel regularPanel = new JPanel();
        regularPanel.setLayout(null);
        regularPanel.setBounds(30, 520, 420, 70);
        regularPanel.setBorder(BorderFactory.createTitledBorder("Regular Member Details"));

        JLabel regularPriceLabel = new JLabel("Regular Plan Price:");
        regularPriceLabel.setBounds(20, 30, 150, 25);

        JTextField regularPriceField = new JTextField("6500");
        regularPriceField.setBounds(140, 30, 100, 25);
        regularPriceField.setEditable(false);

        JLabel planLabel = new JLabel("Plan Type:");
        planLabel.setBounds(250, 30, 100, 25);

        JComboBox<String> planComboBox = new JComboBox<>(new String[] { "Basic", "Standard", "Deluxe" });
        planComboBox.setBounds(330, 30, 70, 25);

        // Membership Type information for premium members
        JPanel premiumPanel = new JPanel();
        premiumPanel.setLayout(null);
        premiumPanel.setBounds(30, 520, 420, 70);
        premiumPanel.setBorder(BorderFactory.createTitledBorder("Premium Member Details"));

        JLabel premiumChargeLabel = new JLabel("Premium Plan Price:");
        premiumChargeLabel.setBounds(20, 30, 150, 25);

        JTextField premiumChargeField = new JTextField("50000");
        premiumChargeField.setBounds(140, 30, 100, 25);
        premiumChargeField.setEditable(false);

        JLabel discountLabel = new JLabel("Discount Amount:");
        discountLabel.setBounds(250, 30, 150, 25);

        JTextField discountField = new JTextField("0.00");
        discountField.setBounds(350, 30, 50, 25);
        discountField.setEditable(false);

        // Buttons
        JButton addRegularButton = new JButton("Add Regular Member");
        addRegularButton.setBounds(30, 600, 170, 30);

        JButton revertRegularButton = new JButton("Revert Regular Member");
        revertRegularButton.setBounds(210, 600, 190, 30);

        JButton addPremiumButton = new JButton("Add Premium Member");
        addPremiumButton.setBounds(30, 640, 170, 30);

        JButton revertPremiumButton = new JButton("Revert Premium Member");
        revertPremiumButton.setBounds(210, 640, 190, 30);

        JButton activateButton = new JButton("Activate Membership");
        activateButton.setBounds(30, 680, 170, 30);

        JButton deactivateButton = new JButton("Deactivate Membership");
        deactivateButton.setBounds(210, 680, 170, 30);

        JButton markAttendanceButton = new JButton("Mark Attendance");
        markAttendanceButton.setBounds(30, 720, 170, 30);

        JButton displayButton = new JButton("Display");
        displayButton.setBounds(210, 720, 80, 30);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(300, 720, 80, 30);

        JButton upgradePlanButton = new JButton("Upgrade Plan");
        upgradePlanButton.setBounds(30, 760, 170, 30);

        JButton calculateDiscountButton = new JButton("Calculate Discount");
        calculateDiscountButton.setBounds(210, 760, 170, 30);

        JButton payDueButton = new JButton("Pay Due Amount");
        payDueButton.setBounds(400, 680, 170, 30);

        JButton saveToFileButton = new JButton("Save to File");
        saveToFileButton.setBounds(400, 720, 170, 30);

        JButton readFromFileButton = new JButton("Read from File");
        readFromFileButton.setBounds(400, 760, 170, 30);

        // Creating a display panel for the information of the members
        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(null);
        displayPanel.setBounds(650, 20, 700, 680);
        displayPanel.setBorder(BorderFactory.createTitledBorder("Display"));

        // Text Area for the information to be displayed
        JTextArea displayArea = new JTextArea();
        displayArea.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 12));
        displayArea.setEditable(false);

        // Create scroll pane for display area
        JScrollPane displayScrollPane = new JScrollPane(displayArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        displayScrollPane.setBounds(660, 40, 680, 650);

        // Adding components to membership info panel
        membershipInfoPanel.add(idLabel);
        membershipInfoPanel.add(idField);
        membershipInfoPanel.add(nameLabel);
        membershipInfoPanel.add(nameField);
        membershipInfoPanel.add(locationLabel);
        membershipInfoPanel.add(locationField);
        membershipInfoPanel.add(phoneLabel);
        membershipInfoPanel.add(phoneField);
        membershipInfoPanel.add(emailLabel);
        membershipInfoPanel.add(emailField);
        membershipInfoPanel.add(genderLabel);
        membershipInfoPanel.add(male);
        membershipInfoPanel.add(female);
        membershipInfoPanel.add(dateOfBirthLabel);
        membershipInfoPanel.add(dateOfBirthYear);
        membershipInfoPanel.add(dateOfBirthMonth);
        membershipInfoPanel.add(dateOfBirthDay);
        membershipInfoPanel.add(membershipStartLabel);
        membershipInfoPanel.add(membershipStartYear);
        membershipInfoPanel.add(membershipStartMonth);
        membershipInfoPanel.add(membershipStartDay);
        membershipInfoPanel.add(paidLabel);
        membershipInfoPanel.add(paidField);

        // Adding components to additional info panel
        additionalInfoPanel.add(referralLabel);
        additionalInfoPanel.add(referralField);
        additionalInfoPanel.add(removalLabel);
        additionalInfoPanel.add(removalField);
        additionalInfoPanel.add(trainerLabel);
        additionalInfoPanel.add(trainerField);

        // Adding components to regular panel
        regularPanel.add(regularPriceLabel);
        regularPanel.add(regularPriceField);
        regularPanel.add(planLabel);
        regularPanel.add(planComboBox);

        // Adding components to premium panel
        premiumPanel.add(premiumChargeLabel);
        premiumPanel.add(premiumChargeField);
        premiumPanel.add(discountLabel);
        premiumPanel.add(discountField);

        // The default opening panel is the regular panel
        regularPanel.setVisible(true);
        premiumPanel.setVisible(false);
        regularMemberRadioButton.setSelected(true);

        // The default buttons are set to regular member buttons
        addRegularButton.setEnabled(true);
        revertRegularButton.setEnabled(true);
        addPremiumButton.setEnabled(false);
        revertPremiumButton.setEnabled(false);
        payDueButton.setEnabled(false);
        calculateDiscountButton.setEnabled(false);

        // Radio button to choose between regular and premium member
        regularMemberRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                regularPanel.setVisible(true);
                premiumPanel.setVisible(false);

                // Only enables the regular buttons
                addRegularButton.setEnabled(true);
                revertRegularButton.setEnabled(true);
                addPremiumButton.setEnabled(false);
                revertPremiumButton.setEnabled(false);
                payDueButton.setEnabled(false);
                calculateDiscountButton.setEnabled(false);

                // To enable the fields for regular member
                trainerField.setEditable(false);
                referralField.setEditable(true);
            }
        });

        premiumMemberRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                regularPanel.setVisible(false);
                premiumPanel.setVisible(true);

                // Only enables the premium buttons
                addRegularButton.setEnabled(false);
                revertRegularButton.setEnabled(false);
                addPremiumButton.setEnabled(true);
                revertPremiumButton.setEnabled(true);
                payDueButton.setEnabled(true);
                calculateDiscountButton.setEnabled(true);

                // To enable the fields for premium member
                trainerField.setEditable(true);
                referralField.setEditable(false);
                paidField.setEditable(true);
            }
        });

        // Adding the action listener for plan combobox
        planComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = planComboBox.getSelectedItem().toString();

                if (selectedPlan.equals("Basic")) {
                    regularPriceField.setText("6500");
                } else if (selectedPlan.equals("Standard")) {
                    regularPriceField.setText("12500");
                } else if (selectedPlan.equals("Deluxe")) {
                    regularPriceField.setText("18500");
                }
            }
        });

        // Adding the members of the regular members
        addRegularButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check for empty fields
                StringBuilder emptyFields = new StringBuilder();
                if (idField.getText().isEmpty())
                    emptyFields.append("ID\n");
                if (nameField.getText().isEmpty())
                    emptyFields.append("Name\n");
                if (locationField.getText().isEmpty())
                    emptyFields.append("Location\n");
                if (phoneField.getText().isEmpty())
                    emptyFields.append("Phone\n");
                if (emailField.getText().isEmpty())
                    emptyFields.append("Email\n");
                if (!male.isSelected() && !female.isSelected())
                    emptyFields.append("Gender\n");
                if (referralField.getText().isEmpty())
                    emptyFields.append("Referral Source\n");

                if (emptyFields.length() > 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Please fill in the following fields:\n" + emptyFields.toString(),
                            "Empty Fields",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int id;
                try {
                    id = Integer.parseInt(idField.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String name = nameField.getText();
                String location = locationField.getText();
                String phone = phoneField.getText();
                if (!phone.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(frame, "Phone number must be 10 digits only", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String email = emailField.getText();
                if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                    JOptionPane.showMessageDialog(frame, "Invalid email format", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String dateOfBirth = dateOfBirthYear.getSelectedItem() + "-"
                        + dateOfBirthMonth.getSelectedIndex() + "-"
                        + dateOfBirthDay.getSelectedItem();
                String membershipStart = membershipStartYear.getSelectedItem() + "-"
                        + membershipStartMonth.getSelectedIndex() + "-"
                        + membershipStartDay.getSelectedItem();
                String referral = referralField.getText();
                String gender;
                if (male.isSelected()) {
                    gender = male.getText();
                } else {
                    gender = female.getText();
                }

                for (GymMember member : gymMembers) {
                    if (member.id == id) {
                        JOptionPane.showMessageDialog(frame,
                                "Member with this ID has already been created. Please enter a valid ID", "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                RegularMember regularMember = new RegularMember(id, name, location, phone, email, gender, dateOfBirth,
                        membershipStart, referral);
                gymMembers.add(regularMember);

                JOptionPane.showMessageDialog(frame, "Congratulations! You have been added as a regular member.",
                        "Added Successfully",
                        JOptionPane.INFORMATION_MESSAGE);

                // Clear the fields after the addition the member
                idField.setText("");
                nameField.setText("");
                locationField.setText("");
                phoneField.setText("");
                emailField.setText("");
                genderGroup.clearSelection();
                dateOfBirthYear.setSelectedIndex(0);
                dateOfBirthMonth.setSelectedIndex(0);
                dateOfBirthDay.setSelectedIndex(0);
                membershipStartYear.setSelectedIndex(0);
                membershipStartMonth.setSelectedIndex(0);
                membershipStartDay.setSelectedIndex(0);
                referralField.setText("");
                removalField.setText("");
                trainerField.setText("");
                regularPriceField.setText("6500");
                premiumChargeField.setText("50000");
                discountField.setText("0.00");
                displayArea.setText("");
            }
        });

        // Adding the members of the premium members
        addPremiumButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check for empty fields
                StringBuilder emptyFields = new StringBuilder();
                if (idField.getText().isEmpty())
                    emptyFields.append("ID\n");
                if (nameField.getText().isEmpty())
                    emptyFields.append("Name\n");
                if (locationField.getText().isEmpty())
                    emptyFields.append("Location\n");
                if (phoneField.getText().isEmpty())
                    emptyFields.append("Phone\n");
                if (emailField.getText().isEmpty())
                    emptyFields.append("Email\n");
                if (!male.isSelected() && !female.isSelected())
                    emptyFields.append("Gender\n");
                if (trainerField.getText().isEmpty())
                    emptyFields.append("Trainer's Name\n");

                if (emptyFields.length() > 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Please fill in the following fields:\n" + emptyFields.toString(),
                            "Empty Fields",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int id;
                try {
                    id = Integer.parseInt(idField.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String name = nameField.getText();
                String location = locationField.getText();
                String phone = phoneField.getText();
                if (!phone.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(frame, "Phone number must be 10 digits only", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String email = emailField.getText();
                if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                    JOptionPane.showMessageDialog(frame, "Invalid email format", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String dateOfBirth = dateOfBirthYear.getSelectedItem() + "-"
                        + dateOfBirthMonth.getSelectedIndex() + "-"
                        + dateOfBirthDay.getSelectedItem();
                String membershipStart = membershipStartYear.getSelectedItem() + "-"
                        + membershipStartMonth.getSelectedIndex() + "-"
                        + membershipStartDay.getSelectedItem();
                String trainer = trainerField.getText();
                String gender;
                if (male.isSelected()) {
                    gender = male.getText();
                } else {
                    gender = female.getText();
                }

                for (GymMember member : gymMembers) {
                    if (member.id == id) {
                        JOptionPane.showMessageDialog(frame,
                                "Member with this ID has already been created. Please enter a valid ID", "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                PremiumMember premiumMember = new PremiumMember(id, name, location, phone, email, gender, dateOfBirth,
                        membershipStart, trainer);
                gymMembers.add(premiumMember);

                JOptionPane.showMessageDialog(frame, "Congratulations! You have been added as a premium member.",
                        "Added Successfully",
                        JOptionPane.INFORMATION_MESSAGE);

                // Clearing the fields after addition of the member
                idField.setText("");
                nameField.setText("");
                locationField.setText("");
                phoneField.setText("");
                emailField.setText("");
                genderGroup.clearSelection();
                dateOfBirthYear.setSelectedIndex(0);
                dateOfBirthMonth.setSelectedIndex(0);
                dateOfBirthDay.setSelectedIndex(0);
                membershipStartYear.setSelectedIndex(0);
                membershipStartMonth.setSelectedIndex(0);
                membershipStartDay.setSelectedIndex(0);
                referralField.setText("");
                removalField.setText("");
                trainerField.setText("");
                regularPriceField.setText("6500");
                premiumChargeField.setText("50000");
                discountField.setText("0.00");
                displayArea.setText("");
            }
        });

        // Marking the attendance of the members
        markAttendanceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Member ID to mark attendance:",
                        "Mark Attendance", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId) {
                        if (!member.getIsActiveStatus()) {
                            JOptionPane.showMessageDialog(frame, "Cannot mark attendance for inactive member.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        member.markAttendance();
                        JOptionPane.showMessageDialog(frame, "Attendance marked for Member ID: " + memberId,
                                "Attendance Marked", JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Clearing the fields
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                idField.setText("");
                nameField.setText("");
                locationField.setText("");
                phoneField.setText("");
                emailField.setText("");
                genderGroup.clearSelection();
                dateOfBirthYear.setSelectedIndex(0);
                dateOfBirthMonth.setSelectedIndex(0);
                dateOfBirthDay.setSelectedIndex(0);
                membershipStartYear.setSelectedIndex(0);
                membershipStartMonth.setSelectedIndex(0);
                membershipStartDay.setSelectedIndex(0);
                referralField.setText("");
                removalField.setText("");
                trainerField.setText("");
                regularPriceField.setText("6500");
                premiumChargeField.setText("50000");
                discountField.setText("0.00");
                displayArea.setText("");
            }
        });

        // Button to display all the information provided by the user.
        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder memberInfo = new StringBuilder();
                if (gymMembers.isEmpty()) {
                    memberInfo.append("No members found.");
                } else {
                    memberInfo.append(
                            String.format("%-8s | %-20s | %-15s | %-12s | %-25s | %-15s | %-10s | %-10s | %-10s\n",
                                    "ID", "Name", "Location", "Phone", "Email", "Start Date", "Plan",
                                    "Attendance", " ActiveStatus"));
                    memberInfo.append(
                            "---------------------------------------------------------------------------------------------------------------------------------------------------------\n");

                    for (GymMember member : gymMembers) {
                        if (member instanceof RegularMember) {
                            RegularMember regularMember = (RegularMember) member;
                            memberInfo.append(String.format(
                                    "%-8s | %-20s | %-15s | %-12s | %-25s | %-15s | %-10s | %-10s | %-10s\n",
                                    member.id, member.name, member.location, member.phone, member.email,
                                    member.membershipStartDate, regularMember.getPlan(),
                                    member.getAttendance(), member.getIsActiveStatus()));
                        } else if (member instanceof PremiumMember) {
                            memberInfo.append(String.format(
                                    "%-8s | %-20s | %-15s | %-12s | %-25s | %-15s | %-10s | %-10s | %-10s\n",
                                    member.id, member.name, member.location, member.phone, member.email,
                                    member.membershipStartDate, "Premium",
                                    member.getAttendance(), member.getIsActiveStatus()));
                        }
                    }
                }
                displayArea.setText(memberInfo.toString());
            }
        });

        // Reverting a regular member
        revertRegularButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Regular Member ID to remove:",
                        "Revert Regular Member", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String removalReason = JOptionPane.showInputDialog(frame, "Enter removal reason:",
                        "Revert Regular Member", JOptionPane.QUESTION_MESSAGE);
                if (removalReason == null) {
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId && member instanceof RegularMember) {
                        RegularMember regularMember = (RegularMember) member;
                        regularMember.revertRegularMember(removalReason);
                        gymMembers.remove(member);
                        JOptionPane.showMessageDialog(frame,
                                "Regular Member with ID " + memberId + " has been removed.", "Member Removed",
                                JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No regular member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Reverting a premium member
        revertPremiumButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Premium Member ID to remove:",
                        "Revert Premium Member", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId && member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        premiumMember.revertPremiumMeber();
                        gymMembers.remove(member);
                        JOptionPane.showMessageDialog(frame,
                                "Premium Member with ID " + memberId + " has been removed.", "Member Removed",
                                JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No premium member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Activating the membership
        activateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Member ID to activate membership:",
                        "Activate Membership", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId) {
                        member.activateMembership();
                        JOptionPane.showMessageDialog(frame,
                                "Membership for Member ID " + memberId + " has been activated.", "Membership Activated",
                                JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Deactivating the membership
        deactivateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Member ID to deactivate membership:",
                        "Deactivate Membership", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId) {
                        member.deactivateMembership();
                        JOptionPane.showMessageDialog(frame,
                                "Membership for Member ID " + memberId + " has been deactivated.",
                                "Membership Deactivated", JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Upgrading the plan
        upgradePlanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Member ID to upgrade plan:", "Upgrade Plan",
                        JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId && member instanceof RegularMember) {
                        RegularMember regularMember = (RegularMember) member;

                        if (!regularMember.getIsActiveStatus()) {
                            JOptionPane.showMessageDialog(frame, "Cannot upgrade plan for inactive member.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        if (!regularMember.getIsELigibleForUpgrade()) {
                            JOptionPane.showMessageDialog(frame,
                                    "Member is not eligible for upgrade. Need to attend at least "
                                            + regularMember.getAttendanceLimit() + " sessions.",
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        String currentPlan = regularMember.getPlan();
                        String[] plans = { "Basic", "Standard", "Deluxe" };
                        String selectedPlan = (String) JOptionPane.showInputDialog(frame,
                                "Current Plan: " + currentPlan + "\nSelect new plan:",
                                "Upgrade Plan",
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                plans,
                                currentPlan);

                        if (selectedPlan != null && !selectedPlan.equals(currentPlan)) {
                            String result = regularMember.upgradePlan(selectedPlan);
                            JOptionPane.showMessageDialog(frame, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                            displayButton.doClick(); // Refresh the display
                        } else if (selectedPlan != null) {
                            JOptionPane.showMessageDialog(frame, "Selected plan is the same as current plan.",
                                    "No Change", JOptionPane.INFORMATION_MESSAGE);
                        }
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No regular member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Calculating the discount
        calculateDiscountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Member ID to calculate discount:",
                        "Calculate Discount", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId && member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        if (!premiumMember.getIsActiveStatus()) {
                            JOptionPane.showMessageDialog(frame, "Cannot calculate discount for inactive member.",
                                    "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        double originalPrice = premiumMember.getPremiumCharge();
                        double discountAmount = originalPrice * 0.10;
                        double finalPrice = originalPrice - discountAmount;

                        String message = String.format("Discount Calculation:\n" +
                                "Original Price: %.2f\n" +
                                "Discount (10%%): %.2f\n" +
                                "Final Price: %.2f",
                                originalPrice, discountAmount, finalPrice);

                        JOptionPane.showMessageDialog(frame, message, "Discount Calculated",
                                JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No premium member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        payDueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String idInput = JOptionPane.showInputDialog(frame, "Enter Member ID to pay due amount:",
                        "Pay Due Amount", JOptionPane.QUESTION_MESSAGE);
                if (idInput == null || idInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int memberId;
                try {
                    memberId = Integer.parseInt(idInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid ID format. Please enter a numeric ID.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String amountInput = JOptionPane.showInputDialog(frame, "Enter amount to pay:", "Pay Due Amount",
                        JOptionPane.QUESTION_MESSAGE);
                if (amountInput == null || amountInput.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Amount cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double amount;
                try {
                    amount = Double.parseDouble(amountInput);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid amount format. Please enter a numeric value.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean memberFound = false;
                for (GymMember member : gymMembers) {
                    if (member.id == memberId && member instanceof PremiumMember) {
                        PremiumMember premiumMember = (PremiumMember) member;
                        String result = premiumMember.payDueAmount(amount);
                        JOptionPane.showMessageDialog(frame, result, "Payment Status", JOptionPane.INFORMATION_MESSAGE);
                        memberFound = true;
                        break;
                    }
                }

                if (!memberFound) {
                    JOptionPane.showMessageDialog(frame, "No premium member found with ID: " + memberId, "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Saving the data to a file
        saveToFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gymMembers.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No members to save. Please add members first.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    FileWriter writer = new FileWriter("MemberDetails.txt");
                    writer.write(String.format(
                            "%-8s | %-20s | %-15s | %-15s | %-25s | %-15s | %-10s | %-10s | %-10s | %-10s | %-10s | %-12s | %-12s | %-12s\n",
                            "ID", "Name", "Location", "Phone", "Email", "Start Date", "Plan", "Price",
                            "Attendance", "Points", "Status", "Full Payment", "Discount", "Net Amount Paid"));
                    writer.write(
                            "----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------\n");

                    for (GymMember member : gymMembers) {
                        if (member instanceof RegularMember) {
                            RegularMember regularMember = (RegularMember) member;
                            writer.write(String.format(
                                    "%-8d | %-20s | %-15s | %-15s | %-25s | %-15s | %-10s | %-10.2f | %-10d | %-10.2f | %-10s | %-12.2f | %-12.2f | %-12.2f\n",
                                    member.id, member.name, member.location, member.phone, member.email,
                                    member.membershipStartDate, regularMember.getPlan(), regularMember.getPrice(),
                                    member.getAttendance(), member.getLoyaltyPoints(), member.getIsActiveStatus(),
                                    regularMember.getPrice(), 0.0, regularMember.getPrice()));
                        } else if (member instanceof PremiumMember) {
                            PremiumMember premiumMember = (PremiumMember) member;
                            writer.write(String.format(
                                    "%-8d | %-20s | %-15s | %-15s | %-25s | %-15s | %-10s | %-10.2f | %-10d | %-10.2f | %-10s | %-12.2f | %-12.2f | %-12.2f\n",
                                    member.id, member.name, member.location, member.phone, member.email,
                                    member.membershipStartDate, "Premium", premiumMember.getPremiumCharge(),
                                    member.getAttendance(), member.getLoyaltyPoints(), member.getIsActiveStatus(),
                                    premiumMember.getPremiumCharge(), premiumMember.getDiscountAmount(),
                                    premiumMember.getPaidAmount()));
                        }
                    }
                    writer.close();
                    JOptionPane.showMessageDialog(frame, "Member details saved to file successfully.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error saving to file: " + ex.getMessage(), "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Reading the data from a file
        readFromFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    File file = new File("MemberDetails.txt");
                    if (!file.exists()) {
                        JOptionPane.showMessageDialog(frame, "No member details file found.", "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Creating a new window for displaying file contents
                    JFrame fileFrame = new JFrame("Member Details File");
                    fileFrame.setSize(1200, 600);
                    fileFrame.setLocationRelativeTo(frame);

                    // Creating a text area with scroll pane
                    JTextArea fileContentArea = new JTextArea();
                    fileContentArea.setEditable(false);
                    fileContentArea.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 12));
                    JScrollPane scrollPane = new JScrollPane(fileContentArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                            JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
                    fileFrame.add(scrollPane);

                    // Read and display file contents
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    StringBuilder content = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                    reader.close();

                    fileContentArea.setText(content.toString());
                    fileFrame.setVisible(true);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Error reading from file: " + ex.getMessage(), "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adding panels to frame
        frame.add(membershipType);
        frame.add(regularMemberRadioButton);
        frame.add(premiumMemberRadioButton);
        frame.add(membershipInfoPanel);
        frame.add(additionalInfoPanel);
        frame.add(regularPanel);
        frame.add(premiumPanel);
        frame.add(addRegularButton);
        frame.add(revertRegularButton);
        frame.add(addPremiumButton);
        frame.add(revertPremiumButton);
        frame.add(activateButton);
        frame.add(deactivateButton);
        frame.add(markAttendanceButton);
        frame.add(displayButton);
        frame.add(clearButton);
        frame.add(upgradePlanButton);
        frame.add(calculateDiscountButton);
        frame.add(payDueButton);
        frame.add(saveToFileButton);
        frame.add(readFromFileButton);
        frame.add(displayScrollPane);
        frame.add(displayPanel);

        frame.setVisible(true);
    }
}
