import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import static java.lang.Double.parseDouble;

public class employee
{
    private static JFrame F;

    public static void checkAlphabetical(String input) throws Exception {
        if (!input.matches("[a-zA-Z\\s'-]+"))
        {
            throw new Exception("Only letters, spaces, hyphens, and apostrophes are allowed.");
        }
    }

    public static void checkNumbersOnly(String input) throws Exception {
        if (!input.matches("[0-9]+(\\.[0-9]+)?")) {
            throw new Exception("Only numbers or decimals are allowed (no spaces).");
        }
    }



    public employee()
    {
        F = new JFrame("Employee Pay Calculator");
        F.setLocation(100,50);
        F.setSize(1080,640);

        JPanel P = new JPanel(new GridLayout(3,3,5,5));
        JTextArea T = new JTextArea("Pay Results:", 10, 30);
        T.setEditable(false);
        Color color1 = new Color(97,0,181);
        F.setBackground(new Color(148, 106, 255, 255));
        P.setBackground(new Color(69, 181, 11, 255));
        T.setBackground(new Color(209, 154, 255, 255));
        T.setBorder(BorderFactory.createLineBorder(color1, 5));

        P.add(new JLabel("Company Name: "));
        JTextField t0 = new JTextField();
        P.add(t0);
        P.add(new JLabel("Employer Name: "));
        JTextField t1 = new JTextField();
        P.add(t1);
        P.add(new JLabel("Employee Name: "));
        JTextField t2 = new JTextField();
        P.add(t2);
        P.add(new JLabel("Employee ID: "));
        JTextField t3 = new JTextField();
        P.add(t3);
        P.add(new JLabel("Hourly Rate: "));
        JTextField t4 = new JTextField();
        P.add(t4);
        P.add(new JLabel("Hours Worked: "));
        JTextField t5 = new JTextField();
        P.add(t5);
        P.add(new JLabel("Sick Hours: "));
        JTextField t6 = new JTextField();
        P.add(t6);
        P.add(new JLabel("Overtime Pay: "));
        JTextField t8 = new JTextField();
        P.add(t8);

        P.add(new JLabel("Tax Deduction Rate:"));
        JTextField t9 = new JTextField();
        P.add(t9);

        Color txtBorder = new Color(28, 112, 67,255);
        t0.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t1.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t2.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t3.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t4.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t5.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t6.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t8.setBorder(BorderFactory.createLineBorder(txtBorder, 2));
        t9.setBorder(BorderFactory.createLineBorder(txtBorder, 2));

        JPanel P2 = new JPanel(new GridLayout(1,2));

        JButton convert = new JButton("Calculate");
        JButton save = new JButton("Save");
        P2.add(convert);
        P2.add(save);

        F.add(P, BorderLayout.NORTH);
        F.add(P2, BorderLayout.SOUTH);
        F.add(T,BorderLayout.CENTER);
        F.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        F.setVisible(true);


        convert.addActionListener(new ActionListener()
        {

            public void actionPerformed(ActionEvent e)
            {
                String companyName = t0.getText();
                String employerName = t1.getText();
                String employeeName = t2.getText();
                String employeeID = t3.getText();
                String hrlyRate = t4.getText(); // Hourly Rate
                String numHrsWrkd = t5.getText(); // Hours worked
                String numSickHrs = t6.getText();// Sick Hours
                String otPay = t8.getText(); // Overtime
                String tDeduct = t9.getText(); // Tax Deduction


                try {
                    checkAlphabetical(companyName);
                    checkAlphabetical(employerName);
                    checkAlphabetical(employeeName);
                    checkNumbersOnly(employeeID);
                    checkNumbersOnly(hrlyRate);
                    checkNumbersOnly(numHrsWrkd);
                    checkNumbersOnly(otPay);
                    checkNumbersOnly(tDeduct);

                } catch (Exception c)
                {
                    JOptionPane.showMessageDialog(null, "Error For One Of The Following:" + "\n" + "-------------------------"
                            + "\n" + "Company Name, Employer Name, Employee Name | MUST CONTAIN LETTERS ONLY"
                            + "\n" + "\n" + "Employee ID, Hourly Rate, OverTime, Tax Deduction | MUST BE NUMBERS ONLY" + "\n" + "\n"
                            + "ALL THE BOXES MUST BE FILLED");
                }

                if ((numSickHrs.equals("0")|| numSickHrs.isEmpty()) && (otPay.equals("0")|| numSickHrs.isEmpty())) // Sick and Overtime is 0 or empty
                {
                    PayCalculator p1 = new PayCalculator(parseDouble(hrlyRate),parseDouble(numHrsWrkd),parseDouble(tDeduct));
                    String s = "";
                    s+="Company Name: " + companyName +"\n";
                    s+="Employer Name: " + employerName + "\n";
                    s+= "Employee Name: " + employeeName + "\n";
                    s+= "Employee ID: " + employeeID + "\n";
                    s+= "Hourly Rate: " + hrlyRate + "\n";
                    s+= "Sick Hours: " + numSickHrs + "\n";
                    s+= "Tax Deduction Rate: " + tDeduct +"\n";
                    double gross = p1.getGross(p1.getNumHrs(),p1.getHrlyPay());
                    s+= "Gross Pay: " + p1.formatMoney(gross)+"\n";
                    double net = p1.getNet(gross,parseDouble(tDeduct));
                    s+= "Net Pay: " +p1.formatMoney(net);
                    T.setText(s);
                }
                if((!(numSickHrs.equals("0")|| numSickHrs.isEmpty())) && (otPay.equals("0")|| otPay.isEmpty())) // Sick Hours is inputed and Overtime is 0 or empty
                {
                    String s = "";
                    s+="Company Name: " + companyName +"\n";
                    s+="Employer Name: " + employerName + "\n";
                    s+= "Employee Name: " + employeeName + "\n";
                    s+= "Employee ID: " + employeeID + "\n";
                    s+= "Hourly Rate: " + hrlyRate + "\n";
                    s+= "Sick Hours: " + numSickHrs + "\n";
                    s+= "Tax Deduction Rate: " + tDeduct + "\n";
                    PayCalculator p1 = new PayCalculator(parseDouble(hrlyRate),parseDouble(numHrsWrkd),parseDouble(numSickHrs),parseDouble(tDeduct));
                    double gross = p1.getGross(p1.getNumHrs(), p1.getHrlyPay(), p1.getNumSickHrs());
                    s+= "Gross Pay:" + p1.formatMoney(gross) + "\n";
                    double net = p1.getNet(gross,parseDouble(tDeduct));
                    s+= "Net Pay: " + p1.formatMoney(net);
                    T.setText(s);
                }

                if((!(otPay.equals("0")|| numSickHrs.isEmpty())) && (numSickHrs.equals("0")|| numSickHrs.isEmpty())) // overtime is inputed sick hours is 0 or empty
                {
                    double overtimeHours = 0.00;

                    if (parseDouble(numHrsWrkd) > 40) {
                        overtimeHours = parseDouble(numHrsWrkd) - 40;
                    }
                    String s = "";
                    s+="Company Name: " + companyName +"\n";
                    s+="Employer Name: " + employerName + "\n";
                    s+= "Employee Name: " + employeeName + "\n";
                    s+= "Employee ID: " + employeeID + "\n";
                    s+= "Hourly Rate: " + hrlyRate + "\n";
                    s+= "Overtime Hours: " + overtimeHours + "\n";
                    s+= "Overtime Pay: " + otPay + "\n";
                    s+= "Tax Deduction Rate: " + tDeduct + "\n";
                    PayCalculator p1 = new PayCalculator(parseDouble(hrlyRate), parseDouble(otPay), parseDouble(numHrsWrkd), overtimeHours, parseDouble(tDeduct));
                    double gross = p1.getGross(p1.getNumHrs(), p1.getHrlyPay(), overtimeHours, p1.getOtRate());
                    s+= "Gross Pay:" + p1.formatMoney(gross) + "\n";
                    double net = p1.getNet(gross,parseDouble(tDeduct));
                    s+= "Net Pay: " + p1.formatMoney(net);
                    T.setText(s);
                }
                if((!(numSickHrs.equals("0")|| numSickHrs.isEmpty())) && (!(otPay.equals("0")|| otPay.isEmpty()))) // Sick Hours and Overtime
                {
                    double otHrs = 0.00;
                    if (parseDouble(numHrsWrkd) > 40) {
                        otHrs = parseDouble(numHrsWrkd) - 40;
                    }
                    String s = "";
                    s+="Company Name: " + companyName +"\n";
                    s+="Employer Name: " + employerName + "\n";
                    s+= "Employee Name: " + employeeName + "\n";
                    s+= "Employee ID: " + employeeID + "\n";
                    s+= "Hourly Rate: " + hrlyRate + "\n";
                    s+= "Sick Hours: " + numSickHrs + "\n";
                    s+= "Overtime Hours: " + otHrs + "\n";
                    s+= "Overtime Pay: " + otPay + "\n";
                    s+= "Tax Deduction Rate: " + tDeduct + "\n";
                    PayCalculator p1 = new PayCalculator(parseDouble(hrlyRate),parseDouble(otPay),otHrs,parseDouble(numHrsWrkd),parseDouble(numSickHrs),parseDouble(tDeduct));
                    double gross = p1.getGross(p1.getNumHrs(), p1.getNumSickHrs(),p1.getHrlyPay(),otHrs, p1.getOtRate());
                    s+= "Gross Pay:" + p1.formatMoney(gross)+"\n";
                    double net = p1.getNet(gross,parseDouble(tDeduct));
                    s+= "Net Pay: " + p1.formatMoney(net);
                    T.setText(s);
                }
            }
        });

        save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent B){
                String fileName = "Employee Pay Calculator";
                String content = "";
                content += T.getText();

                try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                    writer.write(content);
                    //System.out.println("Content successfully written to " + fileName);
                } catch (IOException e) {
                    System.err.println("Error writing to file: " + e.getMessage());
                }
                //Reads the content from the file
                try {
                    String content_2 = Files.readString(Paths.get(fileName), StandardCharsets.UTF_8);
                    System.out.println(content_2);
                } catch (IOException e) {
                    System.err.println("Error reading file: " + e.getMessage());
                }
            }
        });
    }
    public static void main(String[] args)
    {
        employee e = new employee();
        e.setVisible(true);
    }

    private void setVisible(boolean b){
    }
}