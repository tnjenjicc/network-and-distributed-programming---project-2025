package rest.api;

import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import rest.model.Appointment;
import rest.model.ServiceHistoryItem;
import rest.model.User;
import rest.model.UserLogin;
import rest.model.VehiclePart;


@Path("/vehicleservice")
public class APIService {

	ServerService service;
	
	public APIService() {
		this.service = new ServerService();
	}
	
	@POST
	@Path("/add")
	public Response add(VehiclePart part) {
		if (service.addPart(part)) {
			return Response.status(200).entity(part).build();
		} else {
			return Response.status(500).entity("Greska pri dodavanju").build();
		}
	}
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public List<VehiclePart> getAllParts() {
		return service.getParts();
	}
	
	@DELETE
	@Path("/delete/part/{name}")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response deletePart(@PathParam("name") String name) {	
		List<VehiclePart> parts = service.getParts();
	    for (VehiclePart part : parts) {
	        if (part.getName().equals(name)) {
	            if (service.deletePart(part)) {
	                return Response.status(200).entity("Obrisan dio: " + name).build();
	            } else {
	                return Response.status(500).entity("Greska pri brisanju dijela: " + name).build();
	            }
	        }
	    }
	    return Response.status(404).entity("Nije nadjen dio: " + name).build();
	}
	
	@GET
	@Path("/requests")
	@Produces(MediaType.APPLICATION_JSON)
	public List<User> getRequests() {
		return service.getRequests();
	}
	
	@GET
	@Path("/clients")
	@Produces(MediaType.APPLICATION_JSON)
	public List<User> getUsers() {
		return service.getUsers();
	}
	
	@POST
	@Path("/register")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response register(User user) {
		if(service.createRequest(user)==true)
			return Response.status(200).entity(user).build();
		else 
			return Response.status(404).entity("Greska pri registraciji").build();
	}
	
	@POST
	@Path("/login")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response login(UserLogin ul) {
		User user = service.tryLogin(ul.getUsername(), ul.getPassword());
		
		if(user != null)
			return Response.status(200).entity(user).build();
		else 
			return Response.status(404).entity("Greska pri prijavi").build();
	}
	
	@POST
	@Path("/accept/{username}")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response accept(@PathParam("username") String username) {
		if(service.acceptRequest(username)==true)
			return Response.status(200).entity(true).build();
		else 
			return Response.status(404).entity("Greska pri prihvatanju zahtjeva").build();
	}
	
	@DELETE
	@Path("/delete/{username}")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response delete(@PathParam("username") String username) {
		if(service.deleteRequest(username)!=null)
			return Response.status(200).entity(username).build();
		else 
			return Response.status(404).entity("Greska pri odbijanju zahtjeva").build();
	}
	
	@DELETE
	@Path("/block/{username}")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response block(@PathParam("username") String username) {
		if(service.blockUser(username)!=null)
			return Response.status(200).entity(username).build();
		else 
			return Response.status(404).entity("Greska pri blokiranju clana").build();
	}
	
	@POST
	@Path("/add/appointment")
	public Response addAppointment(Appointment appointment) {
		if (service.addAppointment(appointment)) {
			return Response.status(200).entity(appointment).build();
		} else {
			return Response.status(500).entity("Greska pri dodavanju").build();
		}
	}
	
	@POST
	@Path("/history")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response addServiceHistoryItem(ServiceHistoryItem historyItem) {
	    if (service.addServiceHistoryItem(historyItem)) {
	        return Response.status(200).entity(historyItem).build();
	    } else {
	        return Response.status(500).entity("Greška pri dodavanju stavke u istoriju").build();
	    }
	}

	@GET
	@Path("/history/{username}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getServiceHistory(@PathParam("username") String username) {
	    List<ServiceHistoryItem> history = service.getServiceHistory(username);
	    return Response.status(200).entity(history).build();
	}

	@GET
	@Path("/appointments")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAllAppointments() {
	    List<Appointment> appointments = service.getAppointments();
	    return Response.status(200).entity(appointments).build();
	}
}
