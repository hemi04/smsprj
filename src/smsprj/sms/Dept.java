package smsprj.sms;

public class Dept {
	private int deptID;
	private String deptName;
	public Dept(int deptID, String deptName) {
		super();
		this.deptID = deptID;
		this.deptName = deptName;
	}
	@Override
	public String toString() {
		return "Dept [deptID=" + deptID + ", deptName=" + deptName + "]";
	}
	public int getDeptID() {
		return deptID;
	}
	public String getDeptName() {
		return deptName;
	}

}
