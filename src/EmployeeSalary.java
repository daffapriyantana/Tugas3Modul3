/**
 * Kelas EmployeeSalary digunakan untuk menghitung dan menampilkan informasi gaji karyawan,
 * termasuk gaji pokok, jam lembur, pajak, bonus kinerja, dan gaji akhir.
 *
 * <p>Fitur yang diimplementasikan mencakup:</p>
 * <ul>
 *     <li>Encapsulation</li>
 *     <li>Introduce Constant</li>
 *     <li>Extract Method</li>
 *     <li>Refactor variable dan method</li>
 *     <li>Inline variable</li>
 *     <li>Performance Bonus (fitur tambahan Tugas 3)</li>
 * </ul>
 *
 * @author Daffa
 * @version 2.0
 */
public class EmployeeSalary {

    /** Tarif lembur per jam */
    public static final int OVERTIME_RATE = 20000;

    /** Persentase pajak yang dikenakan pada total gaji */
    public static final double TAX_RATE = 0.1;

    /** Nama karyawan */
    private String employeeName;

    /** Gaji pokok karyawan */
    private double baseSalary;

    /** Jumlah jam lembur yang dikerjakan karyawan */
    private int overtimeHours;

    /** Persentase bonus kinerja (contoh: 10 = 10%) */
    private double performanceBonus;

    /**
     * Menampilkan informasi lengkap gaji karyawan,
     * termasuk nama, gaji pokok, jam lembur, dan total gaji setelah pajak.
     */
    public void displaySalaryInfo() {
        double total = calculateTotalSalary();
        double tax = calculateTax(total);
        double finalSalary = calculateFinalSalary(total, tax);

        System.out.println("=====================================");
        System.out.println("Employee Name : " + getEmployeeName());
        System.out.println("Base Salary   : " + getBaseSalary());
        System.out.println("Overtime Hours: " + getOvertimeHours());
        System.out.println("Bonus (%)     : " + getPerformanceBonus());
        System.out.println("-------------------------------------");
        System.out.println("Final Salary  : " + finalSalary);
        System.out.println("=====================================");
    }

    /**
     * Menghitung total gaji kotor (gaji pokok + gaji lembur + bonus).
     *
     * @return total gaji sebelum pajak
     */
    private double calculateTotalSalary() {
        return getBaseSalary() + (getOvertimeHours() * OVERTIME_RATE) + calculateBonus();
    }

    /**
     * Menghitung jumlah bonus berdasarkan gaji pokok.
     *
     * @return nilai bonus yang diterima karyawan
     */
    private double calculateBonus() {
        return getBaseSalary() * (getPerformanceBonus() / 100);
    }

    /**
     * Menghitung jumlah pajak berdasarkan total gaji.
     *
     * @param total total gaji kotor
     * @return jumlah pajak
     */
    private static double calculateTax(double total) {
        return total * TAX_RATE;
    }

    /**
     * Menghitung total gaji bersih setelah dikurangi pajak.
     *
     * @param total total gaji kotor
     * @param tax jumlah pajak
     * @return gaji akhir setelah pajak
     */
    private static double calculateFinalSalary(double total, double tax) {
        return total - tax;
    }

    /** @return nama karyawan */
    public String getEmployeeName() {
        return employeeName;
    }

    /** @param employeeName nama karyawan yang akan diset */
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    /** @return gaji pokok */
    public double getBaseSalary() {
        return baseSalary;
    }

    /** @param baseSalary gaji pokok yang akan diset */
    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    /** @return jumlah jam lembur */
    public int getOvertimeHours() {
        return overtimeHours;
    }

    /** @param overtimeHours jumlah jam lembur yang akan diset */
    public void setOvertimeHours(int overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    /** @return persentase bonus kinerja */
    public double getPerformanceBonus() {
        return performanceBonus;
    }

    /** @param performanceBonus persentase bonus yang akan diset */
    public void setPerformanceBonus(double performanceBonus) {
        this.performanceBonus = performanceBonus;
    }
}