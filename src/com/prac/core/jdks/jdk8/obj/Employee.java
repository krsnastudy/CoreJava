package com.prac.core.jdks.jdk8.obj;

import java.util.Objects;

public class Employee {

    private String fName;
    private String lName;
    private int eNumber;
    private float eSal;
    private int ePincode;

	public Employee(){}

	public Employee(String fName, String lName, int eNumber, float eSal, int ePincode) {
		this.fName = fName;
		this.lName = lName;
		this.eNumber = eNumber;
		this.eSal = eSal;
		this.ePincode = ePincode;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;
		Employee employee = (Employee) o;
		return eNumber == employee.eNumber && Float.compare(eSal, employee.eSal) == 0 && ePincode == employee.ePincode && Objects.equals(fName, employee.fName) && Objects.equals(lName, employee.lName);
	}

	@Override
	public int hashCode() {
		return Objects.hash(fName, lName, eNumber, eSal, ePincode);
	}

	@Override
	public String toString() {
		return "Employee{" +
				"fName='" + fName + '\'' +
				", lName='" + lName + '\'' +
				", eNumber=" + eNumber +
				", eSal=" + eSal +
				", ePincode=" + ePincode +
				'}';
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public int geteNumber() {
		return eNumber;
	}

	public void seteNumber(int eNumber) {
		this.eNumber = eNumber;
	}

	public float geteSal() {
		return eSal;
	}

	public void seteSal(float eSal) {
		this.eSal = eSal;
	}

	public int getePincode() {
		return ePincode;
	}

	public void setePincode(int ePincode) {
		this.ePincode = ePincode;
	}
}
