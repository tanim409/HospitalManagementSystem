import java.sql.*;
import java.util.*;

class Patient {
	private Connection connection;
	private Scanner sc;

	Patient(Connection connection, Scanner sc) {
		this.connection = connection;
		this.sc = sc;
	}

	public void addPatient() throws Exception {

		System.out.print("Enter age : ");
		int age = sc.nextInt();
		System.out.println();
		System.out.print("Enter name : ");
		String name = sc.next();
		System.out.println();
		System.out.print("Enter gender :");
		String gender = sc.next();

		String query = "insert into PATIENT(age,name,gender) VALUES(?,?,?)";

		PreparedStatement preparestatement = connection.prepareStatement(query);

		preparestatement.setInt(1, age);
		preparestatement.setString(2, name);
		preparestatement.setString(3, gender);

		int row = preparestatement.executeUpdate();

		if (row > 0) {
			System.out.println("Patient added successfully ");
		} else {
			System.out.println("Patient did not added!!");
		}

	}

	public void viewPatient() throws Exception {

		String query = "select * from PATIENT";

		PreparedStatement preparestatement = connection.prepareStatement(query);
		ResultSet set = preparestatement.executeQuery(query);

		System.out.println("+------------+--------------------+----------+------------+");
		System.out.println("| id | age   | name               | gender                |");
		System.out.println("+------------+--------------------+----------+------------+");

		while (set.next()) {
			int id = set.getInt("id");
			String age = set.getString("age");
			String name = set.getString("name");
			String gender = set.getString("gender");

			System.out.printf("| %-10s | %-18s | %-8s | %-10s |", id, name, age, gender);
			System.out.println();
			System.out.println("+------------+--------------------+----------+------------+");
		}

	}

	public boolean getPatientById(int id) throws Exception {

		String query = "select * from PATIENT where id = ?";

		PreparedStatement preparestatement = connection.prepareStatement(query);

		preparestatement.setInt(1, id);

		ResultSet set = preparestatement.executeQuery();

		if (set.next()) {
			return true;
		}
		return false;

	}

}

class doctor {

	Connection connection;

	doctor(Connection connection) {
		this.connection = connection;
	}

	public void viewDoctor() throws Exception {

		String query = "select * from DOCTOR";

		PreparedStatement preparestatement = connection.prepareStatement(query);
		ResultSet set = preparestatement.executeQuery();

		System.out.println("+----+-------------+----------------+");
		System.out.println("| id | name        | specialization |");
		System.out.println("+----+-------------+----------------+");

		while (set.next()) {
			int id = set.getInt("id");
			String name = set.getString("name");
			String specialization = set.getString("specialization");

			System.out.printf("| %-2s | %-11s | %-15s |", id, name, specialization);
			System.out.println();
			System.out.println("+----+-------------+----------------+");
		}

	}

	public boolean getDoctorById(int id) throws Exception {

		String query = "select * from DOCTOR where id = ?";

		PreparedStatement preparestatement = connection.prepareStatement(query);

		preparestatement.setInt(1, id);

		ResultSet set = preparestatement.executeQuery();

		if (set.next()) {
			return true;
		}

		return false;
	}
}

class Test {

	Connection connection;

	Test(Connection connection) {
		this.connection = connection;
	}

	public void viewTest() throws Exception {

		String query = "select * from test";
		PreparedStatement preparestatement = connection.prepareStatement(query);
		ResultSet set = preparestatement.executeQuery();

		System.out.println("+----+---------------+-------+");
		System.out.println("| id | Test_name     | prize |");
		System.out.println("+----+---------------+-------+");

		while (set.next()) {

			int id = set.getInt("id");
			String Test_name = set.getString("Test_name");
			String prize = set.getString("prize");

			System.out.printf("| %-2s | %-13s | %-5s |", id, Test_name, prize);
			System.out.println();
			System.out.println("+----+---------------+-------+");

		}

	}

	public boolean getTestById(int id) throws Exception {

		String query = "select * from test where id = ?";

		PreparedStatement preparestatement = connection.prepareStatement(query);

		preparestatement.setInt(1, id);

		ResultSet set = preparestatement.executeQuery();

		if (set.next()) {
			return true;
		}

		return false;
	}

}

class hospital {
	public static final String url = "jdbc:mysql://localhost:3306/hospitalmanagementsystem";
	public static final String name = "root";
	public static final String pass = "12345";

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection connection = DriverManager.getConnection(url, name, pass);

		Scanner sc = new Scanner(System.in);

		Patient pt = new Patient(connection, sc);
		doctor Doc = new doctor(connection);
		Test TT = new Test(connection);

		System.out.println("welcome to IBN SINA Hospital....");
		while (true) {

			System.out.println("1.AddPatient..");
			System.out.println("2.ViewPatient..");
			System.out.println("3.ViewDoctor..");
			System.out.println("4.BookAppointment..");
			System.out.println("5.viewTest..");
			System.out.println("6.Book Test..");
			System.out.println("7.Exit..");

			int count = sc.nextInt();
			switch (count) {

			case 1:
				pt.addPatient();
				System.out.println();
				break;
			case 2:
				pt.viewPatient();
				System.out.println();
				break;
			case 3:
				Doc.viewDoctor();
				System.out.println();
				break;
			case 4:
				Bookappointment(pt, Doc, connection, sc);
				System.out.println();
				break;
			case 5:
				TT.viewTest();
				System.out.println();
				break;
			case 6:
				BookTest(TT, connection, sc);
				System.out.println();
				break;
			case 7:
				System.out.println("Thank you for coming!");
				return;
			default:
				System.out.println("please select valid number!!");
				break;

			}

		}

	}

	public static void BookTest(Test tt, Connection connection, Scanner sc) throws Exception {

		System.out.println("How many test you want to do ? ");
		int count = sc.nextInt();
		System.out.print("Enter patient name : ");
		String patientName = sc.next();
		
		System.out.println();
		int totalPrice = 0;
		while (count-- > 0) {
			System.out.print("Enter test id : ");

			int Test_id = sc.nextInt();

			if (tt.getTestById(Test_id)) {

				String query = "select * from test where id = ?";

				PreparedStatement preparestatement = connection.prepareStatement(query);

				preparestatement.setInt(1, Test_id);
				ResultSet set = preparestatement.executeQuery();

				if (set.next()) {

					String testName = set.getString("Test_Name");
					int price = set.getInt("prize");
					totalPrice += price;

					String q = "insert into booktest(patientName,Test_Name,TotalPrice) values(?,?,?)";

					PreparedStatement pt = connection.prepareStatement(q);

					pt.setString(1, patientName);
					pt.setString(2, testName);
					pt.setInt(3, totalPrice);

					int st = pt.executeUpdate();

					if (st > 0) {
						System.out.println("Test Booked :" + testName + "-" + price);
						System.out.println();
					} else {
						System.out.println("Failed to book appointment!!");
					}

				}

			} else {
				System.out.println("Test not available...");
			}
		}
		System.out.println();
		System.out.println("Total Bill for " + patientName + ":"+totalPrice + " BDT");

		System.out.println();

	}

	public static void Bookappointment(Patient pt, doctor Doc, Connection connection, Scanner sc) throws Exception {

		System.out.println("Enter patient id : ");
		int Pid = sc.nextInt();
		System.out.println("Enter Doctor id :");
		int DocId = sc.nextInt();

		System.out.println("Enter appointment date :");
		String appointmentDate = sc.next();

		if (pt.getPatientById(Pid) && Doc.getDoctorById(DocId)) {
			if (checkforDoctor(DocId, appointmentDate, connection)) {
				String query = "insert into appointment(patient_id,doctor_id,appointmentDate) values(?,?,?)";

				PreparedStatement preparestatement = connection.prepareStatement(query);

				preparestatement.setInt(1, Pid);
				preparestatement.setInt(2, DocId);
				preparestatement.setString(3, appointmentDate);

				int set = preparestatement.executeUpdate();

				if (set > 0) {
					System.out.println("Appointment Booked!!");
				} else {
					System.out.println("Failed to book appointment");
				}
			} else {
				System.out.println("Doctor not available!!");
			}
		} else {
			System.out.println("Doctor or patient doesnot exist!");
		}

	}

	public static boolean checkforDoctor(int docId, String appointmentdate, Connection connection) throws Exception {

		String query = "select count(*) from appointment where doctor_id = ? && appointmentDate = ?";

		PreparedStatement preparestatement = connection.prepareStatement(query);

		preparestatement.setInt(1, docId);
		preparestatement.setString(2, appointmentdate);

		ResultSet set = preparestatement.executeQuery();

		if (set.next()) {

			int count = set.getInt(1);
			if (count == 0) {
				return true;
			} else {
				return false;
			}

		}

		return false;
	}
}
