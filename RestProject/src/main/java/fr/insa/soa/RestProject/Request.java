package fr.insa.soa.RestProject;

public class Request {
	private String status;
	private int id;
	
	public Request() {
		super();
	}


	public Request(String status, int id) {
		super();
		this.status = status;
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
}
