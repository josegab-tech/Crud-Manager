package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "usuarios")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@NotBlank(message = "Nome do usuário não pode ser vazio.")
	private String name;
	
	@NotBlank(message = "Gênero do usuário não pode ser vazio.")
	//@Length(min = 1 , max = 1, message = "Gênero deve ter apenas um caractere.")
	@Pattern(regexp = "(M|F)$", message= "Gênero aceita apenas 'M' ou 'F'.")
	private String gender;
	
	@NotBlank(message = "Email do usuário não pode ser vazio.")
	@Email(message = "E-mail inválido.")
	private String email;
	
	@Valid
	@OneToOne(optional = false)
	private Address address;
	//Pega o @ID e faz o relacionamento
	
	public User() {
		setId(0);
	}
	
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public User(Integer id) {
		setId(id);
		setName("");
		setGender("");
		setEmail("");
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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
