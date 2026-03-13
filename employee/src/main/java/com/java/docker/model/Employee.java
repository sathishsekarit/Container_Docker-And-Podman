package com.java.docker.model;

public class Employee {

	private int id;
	private String name;
	private int age;
	private String qualification;
	private String country;
	private String department;
	private int passingYear;
	private String location;
	
	private Employee(Builder builder) {
		this.id = builder.id;
		this.name = builder.name;
		this.age = builder.age;
		this.qualification = builder.qualification;
		this.country = builder.country;
		this.department = builder.department;
		this.passingYear = builder.passingYear;
		this.location = builder.location;
	}
	
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String getQualification() {
		return qualification;
	}
	public String getCountry() {
		return country;
	}
	public String getDepartment() {
		return department;
	}
	public int getPassingYear() {
		return passingYear;
	}
	public String getLocation() {
		return location;
	}
	
	
	public static class Builder{

		private int id;
		private String name;
		private int age;
		private String qualification;
		private String country;
		private String department;
		private int passingYear;
		private String location;

		public Builder(int id, String name, int age, String qualification, String country) {
			super();
			this.id = id;
			this.name = name;
			this.age = age;
			this.qualification = qualification;
			this.country = country;
		}

		public Builder setDepartment(String department) {
			this.department = department;
			return this;
		}

		public Builder setPassingYear(int passingYear) {
			this.passingYear = passingYear;
			return this;
		}

		public Builder setLocation(String location) {
			this.location = location;
			return this;
		}
		
		public Employee build() {
			return new Employee(this);
		}
	}


	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", qualification=" + qualification
				+ ", country=" + country + ", department=" + department + ", passingYear=" + passingYear + ", location="
				+ location + "]";
	}
	
}
