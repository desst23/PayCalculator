/** Final Programming Project
 *  M01 Fall 2025
 *  Computer Programming II
 *  Code Written By: Destiny Trotman
 * **/
import java.text.DecimalFormat;

public class PayCalculator {
    //Declare instance Variables
    private double otRate;
    private double numHrs;
    private double numSickHrs;
    private double otHrs;
    private double hrlyPay;
    private double taxDeduct;


    // No Sick Hours and No Overtime
    public PayCalculator(double hrlyPay, double numHrs, double taxDeduct){
        this.hrlyPay = hrlyPay;
        this.numHrs = numHrs;
        this.taxDeduct = taxDeduct;
    }

    // Sick Hours
    public PayCalculator(double hrlyPay, double numHrs, double numSickHrs,double taxDeduct){
        this.hrlyPay = hrlyPay;
        this.numHrs = numHrs;
        this.numSickHrs = numSickHrs;
        this.taxDeduct = taxDeduct;
    }

    // Overtime
    public PayCalculator(double hrlyPay,double otRate, double numHrs, double otHrs, double taxDeduct){
        this.hrlyPay = hrlyPay;
        this.otRate = otRate;
        this.numHrs = numHrs;
        this.otHrs = otHrs;
        this.taxDeduct = taxDeduct;
    }

    // Sick Hours and Overtime
    public PayCalculator(double hrlyPay,double otRate, double numHrs, double numSickHrs,double otHrs,double taxDeduct){
        this.hrlyPay = hrlyPay;
        this.otRate = otRate;
        this.otHrs = otHrs;
        this.numHrs = numHrs;
        this.numSickHrs = numSickHrs;
        this.taxDeduct = taxDeduct;
    }

    //get and set for each method
    public double getTaxDeduct() {
        return taxDeduct;
    }

    public void setTaxDeduct(double taxDeduct) {
        this.taxDeduct = taxDeduct;
    }

    public double getNumSickHrs() {
        return numSickHrs;
    }

    public void setNumSickHrs(int numSickHrs) {
        this.numSickHrs = numSickHrs;
    }

    public double getNumHrs() {
        return numHrs;
    }

    public void setNumHrs(int numHrs) {
        this.numHrs = numHrs;
    }

    public double getOtRate() {
        return otRate;
    }

    public void setOtRate(double otRate) {
        this.otRate = otRate;
    }
    public double getHrlyPay() {
        return hrlyPay;
    }

    public void setHrlyPay(double hrlyPay) {
        this.hrlyPay = hrlyPay;
    }

    public double getOtHrs() {
        return otHrs;
    }

    public void setOtHrs(int otHrs) {
        this.otHrs = otHrs;
    }
    public double getGross(double numHrs, double hrlyPay){
        double pay =((double)numHrs)*hrlyPay;
        return pay;
    }
    public double getGross(double numHrs, double hrlyPay, double otHrs,double otRate){
        double pay =((double)numHrs)*hrlyPay;
        double otPay = ((double) otHrs)*otRate;
        pay+= otPay;
        return pay;
    }
    public double getGross(double numHrs, double hrlyPay, double numSickHrs){
        double pay =((double)numHrs)*hrlyPay;
        double sickPay = ((double) numSickHrs) * hrlyPay;
        pay += sickPay;
        return pay;
    }
    public double getGross(double numHrs, double numSickHrs, double hrlyPay, double otHrs,double otRate){
        double pay =((double)numHrs)*hrlyPay;
        double otPay = ((double) otHrs)*otRate;
        double sickPay = ((double) numSickHrs) * hrlyPay;
        pay+= otPay;
        pay+= sickPay;
        return pay;
    }
    public double getNet(double pay, double taxDeduction){
        double net = pay * (1.0-taxDeduction);
        return net;
    }
    public String formatMoney(double money){
        DecimalFormat d = new DecimalFormat("0.00");
        String m = d.format(money);
        return m;
    }
}