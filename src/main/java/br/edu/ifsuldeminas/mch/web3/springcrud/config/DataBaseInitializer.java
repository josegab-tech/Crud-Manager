package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Address;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Carrier;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Shipment;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AddressRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.CarrierRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ShipmentRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.transaction.Transactional;

@Component
@Transactional
public class DataBaseInitializer implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private CarrierRepository carrierRepository;

	@Autowired
	private ShipmentRepository shipmentRepository;

	@Override
	public void run(String... args) throws Exception {
		// 1. Usuários e Endereços iniciais
		if (userRepository.count() == 0) {
			User emerson = new User();
			emerson.setName("Emerson Assis de Carvalho");
			emerson.setGender("M");
			emerson.setEmail("assisemerson@gmail.com");

			User luiza = new User();
			luiza.setName("Luiza Oliveira Carvalho");
			luiza.setGender("F");
			luiza.setEmail("lu@gmail.com");

			User elenice = new User();
			elenice.setName("Elenice Silva");
			elenice.setGender("F");
			elenice.setEmail("le@gmail.com");

			Address addEmerson = new Address();
			addEmerson.setPlace("Rua 1");
			addEmerson.setNumber(1);
			addEmerson.setCity("Goiania");
			addEmerson.setZipCode(37130000);

			Address addLuiza = new Address();
			addLuiza.setPlace("Rua Luiza");
			addLuiza.setNumber(2);
			addLuiza.setCity("Goiania");
			addLuiza.setZipCode(37130002);

			Address addElenice = new Address();
			addElenice.setPlace("Rua Elenice");
			addElenice.setNumber(3);
			addElenice.setCity("Goiania");
			addElenice.setZipCode(37130003);

			addEmerson = addressRepository.save(addEmerson);
			addLuiza = addressRepository.save(addLuiza);
			addElenice = addressRepository.save(addElenice);
			addressRepository.flush();

			emerson.setAddress(addEmerson);
			luiza.setAddress(addLuiza);
			elenice.setAddress(addElenice);

			userRepository.save(emerson);
			userRepository.save(luiza);
			userRepository.save(elenice);
			userRepository.flush();
		}

		// 2. Transportadoras e Encomendas iniciais
		if (carrierRepository.count() == 0) {
			Carrier c1 = new Carrier();
			c1.setName("Expresso Sul Minas");
			c1.setCnpj("12345678000190");
			c1.setPhone("(35) 3295-1000");
			c1.setHeadquarterCity("Machado - MG");

			Carrier c2 = new Carrier();
			c2.setName("TransRápido Logística");
			c2.setCnpj("98765432000155");
			c2.setPhone("(35) 3292-2000");
			c2.setHeadquarterCity("Alfenas - MG");

			c1 = carrierRepository.save(c1);
			c2 = carrierRepository.save(c2);
			carrierRepository.flush();

			if (shipmentRepository.count() == 0) {
				Shipment s1 = new Shipment();
				s1.setTrackingCode("BR100200300MG");
				s1.setRecipient("João da Silva");
				s1.setWeightkg(2.50);
				s1.setStatus("Em trânsito");
				s1.setCarrier(c1);

				Shipment s2 = new Shipment();
				s2.setTrackingCode("BR400500600MG");
				s2.setRecipient("Maria Oliveira");
				s2.setWeightkg(8.75);
				s2.setStatus("Entregue");
				s2.setCarrier(c2);

				shipmentRepository.save(s1);
				shipmentRepository.save(s2);
				shipmentRepository.flush();
			}
		}
	}
}