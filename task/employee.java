package task;

public class employee {

	int eid;
	String ename;
	Double salary;

	public employee() {
		// TODO Auto-generated constructor stub
	}

	public employee(int eid, String ename, Double salary) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "employee [eid=" + eid + ", ename=" + ename + ", salary=" + salary + "]";
	}

}
