package rest.model;

import java.util.Date;


public class Appointment {

	private String from;
	private String date;
	private String time;
	private ServiceType type;
	public Appointment() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Appointment(String from, String date, String time, ServiceType type) {
		super();
		this.from = from;
		this.date = date;
		this.time = time;
		this.type = type;
	}
	
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public ServiceType getType() {
		return type;
	}
	public void setType(ServiceType type) {
		this.type = type;
	}
	
	/*public String getDateAsString() {
		return date != null ? date.toString() : null;
	}
	
	public void setDateAsString(String dateString) {
		this.date = dateString != null ? LocalDate.parse(dateString) : null;
	}
	
	public String getTimeAsString() {
		return time != null ? time.toString() : null;
	}
	
	public void setTimeAsString(String timeString) {
		this.time = timeString != null ? LocalTime.parse(timeString) : null;
	}
	*/
	@Override
	public String toString() {
		return "Appointment [from=" + from + ", date=" + date + ", time=" + time + ", type=" + type + "]";
	}

	
	
}
