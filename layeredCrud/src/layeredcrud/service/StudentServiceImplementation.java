package layeredcrud.service;

import layeredcrud.daofactory.StudentdaoFactory;
import layeredcrud.dto.Student;
import layeredcrud.persistence.StudentDao;
import layeredcrud.servicefactory.StudentServiceFactory;

public class StudentServiceImplementation implements StudentService {

	StudentDao stdDao;

	public String addStudent(Integer sid, String sname, Integer sage, String saddress) {
		stdDao = StudentdaoFactory.getStudentDao();
		String msg = stdDao.addStudent(sid, sname, sage, saddress);
		return msg;
	}

	@Override
	public Student searchStudent(Integer sid) {
		stdDao = StudentdaoFactory.getStudentDao();
		Student student = stdDao.searchStudent(sid);
		return student;

	}

	@Override
	public String updateStudent(Integer sid, String sname, Integer sage, String saddress) {
		stdDao = StudentdaoFactory.getStudentDao();
		String msg = stdDao.updateStudent(sid, sname, sage, saddress);
		return msg;
	}

	@Override
	public String deleteStudent(Integer sid) {
		stdDao = StudentdaoFactory.getStudentDao();
		String msg = stdDao.deleteStudent(sid);
		return msg;
	}

}
