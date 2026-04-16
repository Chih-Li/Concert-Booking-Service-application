package proj.concert.service.domain;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.*;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

@Entity
public class Concert{
	@Id
	@GeneratedValue
	private Long id;
	
	private String title;
	private String image_name;
	private String blurb;
	
	public Concert() {}
	
	public Concert(Long id, String title, String image_name, String blurb) {
		this.id = id;
		this.title = title;
		this.image_name = image_name;
		this.blurb = blurb;
	}
	
	public String getTitle() { return title; }
	
	public void setTitle(String title) { this.title = title; }
	
	public String getImageName() { return image_name; }
	
	public void setImageName(String image_name) { this.image_name = image_name; }
	
	public String getBlurb() { return blurb; }
	
	public void setBlurb(String blurb) { this.blurb = blurb; }
	
    public Set<LocalDateTime> getDates() {
        return null;
    }
}
