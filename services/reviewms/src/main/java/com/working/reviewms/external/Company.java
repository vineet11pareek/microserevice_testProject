package com.working.reviewms.external;


public class Company {

	private long id;
	private String companyName;
	private String city;
	private int totalEmployee;

	public Company() {
		// TODO Auto-generated constructor stub
	}



	public Company(long id, String companyName, String city, int totalEmployee) {
		super();
		this.id = id;
		this.companyName = companyName;
		this.city = city;
		this.totalEmployee = totalEmployee;
	}


	public long getCompanyId() {
		return id;
	}

	public void setCompanyId(long companyId) {
		this.id = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getTotalEmployee() {
		return totalEmployee;
	}

	public void setTotalEmployee(int totalEmployee) {
		this.totalEmployee = totalEmployee;
	}



	@Override
	public String toString() {
		return "Company [id=" + id + ", companyName=" + companyName + ", city=" + city + ", totalEmployee="
				+ totalEmployee + "]";
	}


}
