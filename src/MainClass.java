import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		final double RATE = 23.500;
		/*
		 * Bước 1: Tạo biến usd, vnd, biến hằng số RATE
		 * Bước 2: Thông báo đổi tiền USD => VND
		 * Bước 3: Thông báo vui lòng nhập số USD cần đổi
		 * Bước 4: Lấy dữ liệu nhập và gán biến usd
		 * Bước 5: Tính số tiền vnd bằng công thức
		 * vnd = usd * RATE
		 * Bước 6: In kết quả số VND sau khi đổi
		 */
		double usd, vnd;
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Đổi tiền USD => VNĐ");
		System.out.print("Vui lòng nhập số USD cần đổi: ");
		usd = Double.parseDouble(scan.nextLine());
		
		vnd = usd * RATE;
		
		System.out.println("Số VND sau khi đổi là: " + vnd + " vnđ");
		
	}

}
