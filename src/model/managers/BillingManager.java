package model.managers;

import model.core.Payment;
import model.core.Service;
import model.core.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BillingManager {
    // Master ledger of all payments
    private List<Payment> allPayments;

    // Tracks what students OWE (Positive value = Debt)
    private Map<Student, Double> studentBalances;

    public BillingManager() {
        this.allPayments = new ArrayList<>();
        this.studentBalances = new HashMap<>();
    }

    /**
     * Charges a student for a service (increases their debt).
     */
    public void invoiceStudent(Student student, Service service) {
        double price = service.getPrice();
        double currentDebt = studentBalances.getOrDefault(student, 0.0);
        studentBalances.put(student, currentDebt + price);

        System.out.println("Invoiced " + student.getFullName() + " for " + service.getDescription() + " (" + price + "€)");
    }

    /**
     * Records a payment from a student (decreases their debt).
     */
    public void processPayment(Student student, Service service) {
        // Create the payment record
        Payment payment = new Payment(service);

        // Add to global list and student's personal history
        allPayments.add(payment);
        student.getPayments().add(payment);

        // Update balance (decrease debt)
        double currentDebt = studentBalances.getOrDefault(student, 0.0);
        studentBalances.put(student, currentDebt - service.getPrice());

        System.out.println("Payment recorded for " + student.getFullName() + ": " + service.getPrice() + "€");
    }

    /**
     * Reports the total amount a student has actually paid.
     */
    public double getTotalPaid(Student student) {
        double total = 0;
        for (Payment p : student.getPayments()) {
            total += p.getService().getPrice();
        }
        return total;
    }

    /**
     * Reports what the student still owes.
     */
    public double getOutstandingBalance(Student student) {
        return studentBalances.getOrDefault(student, 0.0);
    }

    public void printFinancialReport(Student student) {
        System.out.println("\n--- Financial Report: " + student.getFullName() + " ---");
        System.out.println("Total Paid: " + getTotalPaid(student) + "€");
        System.out.println("Outstanding Balance: " + getOutstandingBalance(student) + "€");
        System.out.println("Payment History:");
        for(Payment p : student.getPayments()) {
            System.out.println(" - " + p.getDate() + ": " + p.getService().getDescription() + " (" + p.getService().getPrice() + "€)");
        }
    }
}