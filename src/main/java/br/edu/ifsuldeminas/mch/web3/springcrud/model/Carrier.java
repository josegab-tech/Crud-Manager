package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "transportadoras")
public class Carrier {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@NotBlank(message="Nome da trasnportadora não pode ser vazio.")
	private String name;
	
	@NotBlank(message = "CNPJ não pode ser vazio. ")
	@Pattern(regexp = "\\d{14}", message= "CNPJ deve conter exatamente 14 dígitos numéricos.")
	private String cnpj;
	
	@NotBlank(message= "Telefone não pode ser vazio.")
	private String phone;
	
	@NotBlank(message="Cidade sede não pode ser vazia.")
	private String headquarterCity;

	public Carrier() {
		setId(0);
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getHeadquarterCity() {
		return headquarterCity;
	}

	public void setHeadquarterCity(String headquarterCity) {
		this.headquarterCity = headquarterCity;
	}

	
}
