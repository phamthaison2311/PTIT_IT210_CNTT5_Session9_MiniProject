package re.mini_project_ss9.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class LoanRequest {
    @Min(value = 1, message = "Vui lòng chọn thiết bị hoặc phòng Lab")
    private int deviceId;

    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @Pattern(regexp = "^[A-Z]\\d{2}[A-Z]{4}\\d{3}$", message = "Mã SV sai định dạng (VD: B24DTCN123)")
    private String studentId;

    @Email(message = "Email không hợp lệ")
    @NotBlank(message = "Email không được để trống")
    private String email;

    @Min(value = 1, message = "Số lượng tối thiểu là 1")
    private int quantity;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "Ngày nhận không được ở quá khứ")
    private LocalDate borrowDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "Ngày trả không được ở quá khứ")
    private LocalDate returnDate;

    @NotBlank(message = "Vui lòng nhập lý do mượn")
    @Size(min = 10, message = "Lý do quá ngắn (tối thiểu 10 ký tự)")
    private String reason;

    // Constructor mặc định cho Thymeleaf
    public LoanRequest() {
        this.quantity = 1; // Mặc định là 1
    }

    // Getter và Setter (Bắt buộc phải có đủ)
    public int getDeviceId() { return deviceId; }
    public void setDeviceId(int deviceId) { this.deviceId = deviceId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}