/**
 * Kelas MainApp digunakan sebagai titik awal (entry point)
 * untuk menjalankan aplikasi pengelolaan gaji karyawan.
 *
 * <p>Program ini membuat objek EmployeeSalary,
 * mengatur data karyawan, dan menampilkan hasil perhitungan gaji.</p>
 */
public class MainApp {
    public static void main(String[] args) {
        EmployeeSalary emp = new EmployeeSalary();
        emp.setEmployeeName("Budi Santoso");
        emp.setBaseSalary(4000000);
        emp.setOvertimeHours(10);
        emp.setPerformanceBonus(15); // ✅ fitur baru (bonus 15%)

        emp.displaySalaryInfo();
    }
}