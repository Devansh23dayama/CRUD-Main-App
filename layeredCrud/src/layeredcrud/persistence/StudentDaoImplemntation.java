package layeredcrud.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import layeredcrud.dto.Student;

public class StudentDaoImplemntation implements StudentDao {

	@Override
	public String addStudent(Integer sid, String sname, Integer sage, String saddress) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/customer", "root", "root");
			PreparedStatement ps = con.prepareStatement("insert into info values(?,?,?,?)");
			ps.setInt(1, sid);
			ps.setString(2, sname);
			ps.setInt(3, sage);
			ps.setString(4, saddress);
			int count = ps.executeUpdate();

			if (count > 0) {
				return "success";
			}

		} catch (Exception e) {
			System.out.println("bhaiya code check karo kuch to galti h " + e);
		}
		return "fail";

	}

	@Override
	public Student searchStudent(Integer sid) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/customer", "root", "root");
			PreparedStatement ps = con.prepareStatement("select * from info where sid=?");
			ps.setInt(1, sid);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				sid = rs.getInt("sid");
				String sname = rs.getString("sname");
				Integer sage = rs.getInt("sage");
				String saddress = rs.getString("saddress");
				Student st = new Student(sid, sname, sage, saddress);
				return st;
			} else {
				System.out.println("wrong credentials");
			}

		} catch (Exception e) {
			System.out.println("bhaiya code me problem h check karo " + e);
		}
		return null;
	}

	@Override
	public String updateStudent(Integer sid, String sname, Integer sage, String saddress) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/customer", "root", "root");
			PreparedStatement ps = con
					.prepareStatement("update info set sid=?,sname=?,sage=?,saddress=? where sid=sid");
			ps.setInt(1, sid);
			ps.setString(2, sname);
			ps.setInt(3, sage);
			ps.setString(4, saddress);

			int count = ps.executeUpdate();
			if (count > 1) {
				return "success";
			}
		} catch (Exception e) {
			System.out.println("code check karo kuch to locha h " + e);
		}

		return "fail";

	}

	@Override
	public String deleteStudent(Integer sid) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/customer", "root", "root");
			PreparedStatement ps = con.prepareStatement("delete from info where sid=?");
			ps.setInt(1, sid);
			int count = ps.executeUpdate();
			if (count > 1) {
				return "success";
			}
		} catch (Exception e) {
			System.out.println("code check karo kuch to locha h " + e);
		}

		return "fail";
	}

}
