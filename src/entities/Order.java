package entities;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Order {
	
	private Long id;
	private Double latitude;
	private Double longitude;
	private Instant momnet;
	private OrderStatus status;
	
	private List<Product> products = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public Instant getMomnet() {
		return momnet;
	}

	public void setMomnet(Instant momnet) {
		this.momnet = momnet;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public List<Product> getProducts() {
		return products;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", latitude=" + latitude + ", longitude=" + longitude + ", momnet=" + momnet
				+ ", status=" + status + "]";
	}

	
	
	

}
