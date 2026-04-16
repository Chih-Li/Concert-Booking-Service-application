package proj.concert.service.domain;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class Seat {
	@Id
	@GeneratedValue
	private Long id;
	
	private String label;
	private boolean isBooked;
	private LocalDateTime date;
	private BigDecimal cost;
	
	public Seat() {}
	
	public Seat(String label, boolean isBooked, LocalDateTime date, BigDecimal cost) {
		this.label = label;
		this.isBooked = isBooked;
		this.date = date;
		this.cost = cost;
	}
	
	public String getLabel() { return label; }
	
	public void setLabel(String label) { this.label = label; }

	public boolean getIsBooked() { return isBooked; }
	
	public void setIsBooked(boolean isBooked) { this.isBooked = isBooked; }
	
	public LocalDateTime getDate() { return date; }
	
	public void setDate(LocalDateTime date) { this.date = date; }
	
	public BigDecimal getCost() { return cost; }
	
	public void setCost(BigDecimal cost) { this.cost = cost; }
}
