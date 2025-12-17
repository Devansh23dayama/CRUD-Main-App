package layeredcrud.servicefactory;

import layeredcrud.service.StudentService;
import layeredcrud.service.StudentServiceImplementation;

//connection con = DriverManager.getConnection();
public class StudentServiceFactory {

	// make constructor to avoid object creation

	private StudentServiceFactory() {
	}

	private static StudentService studentservice = null;

	public static StudentService getStudentService() {
		if (studentservice == null) {
			studentservice = new StudentServiceImplementation();

		}
		return studentservice;
	}

}
