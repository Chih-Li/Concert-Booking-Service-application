package proj.concert.service.domain;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

import proj.concert.common.types.Genre;

@Entity
public class Perfomer {
	
	@Id
	@GeneratedValue
	private long id;
	
	private String name;
	private String image_name;
	
	@Enumerated(EnumType.STRING)
	private Genre genre;
	
	public Perfomer() {}
	
	public Perfomer(Long id,String name, String image_name, Genre genre) {
		 this.id = id;
	     this.name = name;
	     this.image_name = image_name;
	     this.genre = genre;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String newname) {
		this.name = newname;
	}
	
	public Genre getGenre() {
		return genre;
	}
	
	public void setGenre(Genre g) {
		this.genre = g;
	}
	
	public String getImageName(){
		return image_name;
	}
	
	public void setImageName(String newImageName) {
		this.image_name = newImageName;
	}
	
	
	
	
	
	
	
	

}
