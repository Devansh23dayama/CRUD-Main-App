package layeredcrud.persistence;

import layeredcrud.dto.Student;

public interface StudentDao {
// operations to be implemented 

	public String addStudent(Integer sid, String sname, Integer sage, String saddress);

	public Student searchStudent(Integer sid);

	public String updateStudent(Integer sid, String sname, Integer sage, String saddress);

	public String deleteStudent(Integer sid);
}
