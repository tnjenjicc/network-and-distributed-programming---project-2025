package rest.model;

public class ServiceHistoryItem {

	private Appointment appointment;
	private Status status;
	private String description;
	public ServiceHistoryItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ServiceHistoryItem(Appointment appointment, Status status, String description) {
		super();
		this.appointment = appointment;
		this.status = status;
		this.description = description;
	}
	public Appointment getAppointment() {
		return appointment;
	}
	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	@Override
	public String toString() {
		return "ServiceHistoryItem [appointment=" + appointment + ", status=" + status + ", description=" + description
				+ "]";
	}
	
	
}
