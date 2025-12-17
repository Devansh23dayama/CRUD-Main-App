package layeredcrud.daofactory;

import layeredcrud.persistence.StudentDao;
import layeredcrud.persistence.StudentDaoImplemntation;

public class StudentdaoFactory {
	private StudentdaoFactory() {

	}

	private static StudentDao studentdao = null;

	public static StudentDao getStudentDao() {
		if (studentdao == null) {
			studentdao = new StudentDaoImplemntation();
		}
		return studentdao;
	}

}
