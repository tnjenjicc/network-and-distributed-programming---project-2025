package model;

import java.util.Arrays;
import java.util.Objects;

import com.google.gson.Gson;

public class Mail {

	private String to;
	private String title;
	private String body;
	private byte[] zipBytes;
	public Mail() {
		super();
	}
	public Mail(String to, String title, String body, byte[] zipBytes) {
		super();
		this.to = to;
		this.title = title;
		this.body = body;
		this.zipBytes = zipBytes;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public byte[] getZipBytes() {
		return zipBytes;
	}
	public void setZipBytes(byte[] zipBytes) {
		this.zipBytes = zipBytes;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(zipBytes);
		result = prime * result + Objects.hash(body, title, to);
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mail other = (Mail) obj;
		return Objects.equals(body, other.body) && Objects.equals(title, other.title) && Objects.equals(to, other.to)
				&& Arrays.equals(zipBytes, other.zipBytes);
	}
	@Override
	public String toString() {
		return "Mail [to=" + to + ", title=" + title + ", body=" + body + ", zipBytes=" + Arrays.toString(zipBytes)
				+ "]";
	}
	public String getJsonString() {
	    Gson gson = new Gson();
	    return gson.toJson(this);
	}
	
	
}

