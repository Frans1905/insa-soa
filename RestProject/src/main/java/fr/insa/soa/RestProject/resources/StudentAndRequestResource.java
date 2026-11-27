package fr.insa.soa.RestProject.resources;

import java.util.ArrayList;
import java.util.List;

import fr.insa.soa.RestProject.Request;
import fr.insa.soa.RestProject.Student;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("student")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StudentAndRequestResource {
	private static List<Student> students = new ArrayList<Student>();
	private static List<Request> requests = new ArrayList<Request>();
	
	private static int countingIdStudent = 0;
	private static int countingIdRequest = 0;
	
	@GET
	@Path("/requests/{requestId}")
	public Request getRequest(@PathParam("requestId") int id) {
		for (Request s : requests) {
			if (s.getId() == id) {
				return s;
			}
		}
		return null;
	}
	
	@GET
	@Path("/{studentId}/requests")
	public List<Request> getStudentRequests(@PathParam("studentId") int id) {
		for (Student s : students) {
			if (s.getId() == id) {
				return s.getRequests();
			}
		}
		return null;
	}
	
	@POST
	@Path("/{studentId}/requests")
	public void createRequest(Request r, @PathParam("studentId") int id) {
		requests.add(r);
		r.setId(countingIdRequest++);
		for (Student s : students) {
			if (s.getId() == id) {
				s.addRequest(r);
			}
		}
	}
	
	@PUT
	@Path("request/{requestId}")
	public void updateRequest(@PathParam("requestId") int requestId, Request updatedRequest) {
		for (Request r : requests) {
			if (r.getId() == requestId) {
				r.setStatus(updatedRequest.getStatus());
			}
		}
	}
	
	@DELETE
	@Path("request/{requestId}")
	public void deleteRequest(@PathParam("requestId") int requestId) {
		Request removeRequest = null;
		for (Request r : requests) {
			if (r.getId() == requestId) {
				removeRequest = r;
			}
		}
		requests.remove(removeRequest);
		for (Student s : students) {
			s.getRequests().remove(removeRequest);
		}
	}
	
	@GET
	@Path("/{studentId}")
	public Student getStudent(@PathParam("studentId") int id) {
		for (Student s : students) {
			if (s.getId() == id) {
				return s;
			}
		}
		return null;
	}
	
	@POST
	public void createStudent(Student student) {
		student.setId(countingIdStudent++);
		students.add(student);
	}
	
	@DELETE
	@Path("/{studentId}")
	public void deleteStudent(@PathParam("studentId") int id) {
		Student deleteStudent = null;
		for (Student s : students) {
			if (s.getId() == id) {
				requests.removeAll(s.getRequests());
				deleteStudent = s;
			}
		}
		students.remove(deleteStudent);
	}
	
	@GET
	public List<Student> getStudents() {
		return students;
	}
}
