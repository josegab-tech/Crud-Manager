package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name="encomendas")
public class Shipment {

	

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@NotBlank(message="Código de rastreio não pode ser vazio")
	private String trackingCode;
	
	@NotBlank(message="Destinatário não pode ser vazio.")
	private String recipient;
	
	@NotNull(message="Peso não pode ser vazio.")
	@Positive(message="O peso deve ser maior que zero.")
	private Double weightkg;
	
	@NotBlank(message="Status não pode ser vazio.")
	private String status;
	
	@NotNull(message="Selecione uma trasnportadora.")
	@ManyToOne
	@JoinColumn(name="carrier_id")
	private Carrier carrier;
	
	public Shipment() {
		setId(0);
	}
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public String getTrackingCode() {
		return trackingCode;
	}
	
	public void setTrackingCode(String trackingCode) {
		this.trackingCode = trackingCode;
	}
	
	public String getRecipient() {
		return recipient;
	}
	
	public void setRecipient(String recipient) {
		this.recipient = recipient;
	}
	
	public Double getWeightkg() {
		return weightkg;
	}
	
	public void setWeightkg(Double weightkg) {
		this.weightkg = weightkg;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public Carrier getCarrier() {
		return carrier;
	}
	
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
}
