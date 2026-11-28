# Tree Data Structures Visualization - OOP Mini-Project

> **Mini-project Môn Lập trình Hướng đối tượng (Object-Oriented Programming)**  
> **Chủ đề 2:** Visualization of operations on tree data structures

---

## 📌 Giới thiệu đề tài
Dự án trực quan hóa các thao tác cơ bản trên cấu trúc dữ liệu cây (Tree), được thiết kế tuân thủ chặt chẽ các nguyên lý lập trình hướng đối tượng (OOP: Trừu tượng hóa, Kế thừa, Đa hình, Đóng gói) và mô hình kiến trúc MVC (Model - View - Controller).

Hệ thống cho phép người dùng quan sát trực quan từng bước thực thi thuật toán với mã giả (pseudo-code) tương ứng, thanh tiến trình, điều khiển bước (Next / Previous / Pause / Play) và hỗ trợ hoàn tác (Undo / Redo).

---

## ✨ Tính năng chính

### 1. Hỗ trợ 4 loại cấu trúc cây
* **Generic Tree (Cây tổng quát):** Cây không ràng buộc số con mỗi nút hay độ chênh lệch lá.
* **Binary Tree (Cây nhị phân):** Mỗi nút có tối đa 2 nút con.
* **Balanced Tree (Cây cân bằng):** Độ chênh lệch khoảng cách từ gốc tới các nút lá không vượt quá ngưỡng $k$ (do người dùng tùy chỉnh).
* **Balanced Binary Tree (Cây nhị phân cân bằng):** Kết hợp cả 2 điều kiện: mỗi nút tối đa 2 con và đảm bảo độ chênh lệch lá $\le k$.

### 2. Các thao tác (Operations)
* **Create:** Khởi tạo cây mới / làm rỗng cây.
* **Insert:** Thêm nút mới với giá trị chỉ định làm con của một nút cha xác định.
* **Delete:** Xóa nút và toàn bộ cây con bên dưới nút đó.
* **Update:** Đổi giá trị hiện tại của một nút sang giá trị mới (kiểm tra không trùng lặp).
* **Search:** Tìm kiếm giá trị nút trên cây (highlight từng nút trong quá trình tìm).
* **Traverse:** Duyệt cây theo chiều sâu (**DFS**) hoặc chiều rộng (**BFS**).

### 3. Diễn hoạt trực quan & Tương tác (Interactive Animation)
* **Code Panel:** Hiển thị mã giả của thao tác đang chạy và highlight dòng lệnh tương ứng theo thời gian thực.
* **Step-by-step Control:** Cho phép tạm dừng, tiếp tục, tua tới từng bước (Forward) hoặc lùi lại bước trước (Backward).
* **Progress Bar:** Theo dõi tiến độ thực thi của thuật toán.
* **Undo / Redo:** Khôi phục trạng thái cây trước và sau các thao tác chỉnh sửa.

---

## 🏗️ Kiến trúc thiết kế & OOP

### Cấu trúc thư mục
```text
TreeVisualizationOOP/
├── src/
│   ├── main/
│   │   └── App.java                   # Điểm khởi chạy ứng dụng (Main Entry)
│   ├── model/
│   │   ├── TreeNode.java              # Lớp đại diện cho một nút của cây
│   │   ├── AbstractTree.java          # Lớp cơ sở trừu tượng cho mọi cấu trúc cây
│   │   ├── GenericTree.java           # Cây tổng quát
│   │   ├── BinaryTree.java            # Cây nhị phân (kế thừa GenericTree)
│   │   ├── BalancedTree.java          # Cây cân bằng (kế thừa GenericTree)
│   │   ├── BalancedBinaryTree.java    # Cây nhị phân cân bằng (kế thừa BalancedTree)
│   │   └── AnimationStep.java         # Snapshot trạng thái từng bước diễn hoạt
│   └── view/
│       ├── MainMenuFrame.java         # Menu chính lựa chọn loại cây
│       ├── VisualizerFrame.java       # Giao diện chính thao tác và điều khiển
│       └── TreeCanvas.java            # Khung vẽ cây đồ họa
```

### Các nguyên lý OOP được áp dụng
1. **Tính trừu tượng (Abstraction):**
   * `AbstractTree` đóng vai trò là khung mẫu chung (Template/Skeleton), triển khai sẵn các thuật toán tổng quát (`search`, `update`, `traverseDFS`, `traverseBFS`), đồng thời định nghĩa các phương thức trừu tượng `insert()` và `delete()`.
2. **Tính kế thừa (Inheritance):**
   * Các cây chuyên biệt (`BinaryTree`, `BalancedTree`, `BalancedBinaryTree`) kế thừa và tái sử dụng mã nguồn, chỉ ghi đè (override) các kiểm tra ràng buộc đặc thù.
3. **Tính đa hình (Polymorphism):**
   * Lớp giao diện `VisualizerFrame` chỉ tương tác thông qua đối tượng tham chiếu kiểu `AbstractTree`. Tại thời điểm chạy (Runtime), các phương thức của đúng loại cây được kích hoạt mà không cần lạm dụng câu lệnh rẽ nhánh (`if-else` / `switch-case`).
4. **Tính đóng gói (Encapsulation):**
   * Dữ liệu các nút và các ràng buộc toàn vẹn của cây được che giấu và bảo vệ bên trong các phương thức nghiệp vụ của lớp Model.

---

## 🚀 Hướng dẫn cài đặt & Chạy ứng dụng

### Yêu cầu môi trường
* **Java Development Kit (JDK):** Phiên bản 11 trở lên (khuyến nghị JDK 17 hoặc 21).

### Chạy trực tiếp từ dòng lệnh (Terminal / Shell)
```bash
# 1. Di chuyển vào thư mục dự án
cd TreeVisualizationOOP

# 2. Biên dịch mã nguồn Java
javac -d bin src/main/*.java src/model/*.java src/view/*.java

# 3. Khởi chạy ứng dụng
java -cp bin main.App
```

### Chạy bằng IDE (Eclipse / IntelliJ IDEA / VS Code)
1. Mở IDE và chọn **Open Project** / **Import Existing Project**.
2. Trỏ đến thư mục `TreeVisualizationOOP`.
3. Chạy file `src/main/App.java`.
