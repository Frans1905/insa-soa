package fr.insa.soa.RestProject;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("comparator")
public class Comparator {
	
	@GET
	@Produces(MediaType.TEXT_PLAIN)
	public String sayHello() {
		return "Hello!";
	}
	
	@GET
	@Path("length/{chain}")
	@Produces(MediaType.TEXT_PLAIN)
	public int getLength(@PathParam("chain") String chain) {
		return chain.length();
	}
	
	@GET
	@Path("doubleLength")
	@Produces(MediaType.TEXT_PLAIN)
	public int getDoubleLength(@QueryParam("chain") String chain) {
		return chain.length() * 2;
	}
	
	@POST
	@Path("/{studentId}")
	@Produces(MediaType.TEXT_PLAIN)
	public void updateStudent(@PathParam("studentId") int id) {
		System.out.println("Update sucessful!");
	}
}


