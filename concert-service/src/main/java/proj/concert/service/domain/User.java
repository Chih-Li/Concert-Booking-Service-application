package proj.concert.service.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Column;
import java.util.ArrayList;
import java.util.List;


@Entity
public class User {
	@Id
	@GeneratedValue
	@Column(name = "ID")
	private Long id;
	

	private String username;
	private String password;
	private int version;
	
	@OneToMany
	private List<Concert> concerts = new ArrayList<Concert>();
	
	public User() {}
	
	public User(Long id, String username, String password, int version) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.version = version;
		
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public int getVersion() {
		return version;
	}
	
	public void setVersion(int version) {
		this.version = version;
	}
	
}
