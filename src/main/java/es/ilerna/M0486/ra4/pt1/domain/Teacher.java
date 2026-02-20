package es.ilerna.M0486.ra4.pt1.domain;

public class Teacher extends Person {
	
	private String teacherCode;
	
	public Teacher() {
		super();
	}
	
	public Teacher(String name, String surname, Integer phoneNumber, String teacherCode) {
		super(name, surname, phoneNumber);
		this.teacherCode = teacherCode;
	}

	public String getTeacherCode() {
		return teacherCode;
	}

	public void setTeacherCode(String teacherCode) {
		this.teacherCode = teacherCode;
	}

	@Override
	public String toString() {
		return "Teacher(name=" + getName() + ", surname=" + getSurname() + ", phoneNumber=" + getPhoneNumber()
				+ ", teacherCode=" + teacherCode + ", vehicles=" + getVehicles() + ")";
	}
}