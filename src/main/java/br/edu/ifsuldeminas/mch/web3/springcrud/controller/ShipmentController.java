package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Shipment;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.CarrierRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.ShipmentRepository;
import jakarta.validation.Valid;

@Controller
public class ShipmentController {

	@Autowired
	private ShipmentRepository shipmentRepo;

	@Autowired
	private CarrierRepository carrierRepo;

	@GetMapping("/shipments")
	public String listShipments(Model model) {
		List<Shipment> shipments = shipmentRepo.findAll();
		model.addAttribute("shipmentsList", shipments);
		return "shipments";
	}

	@GetMapping("/shipments/form")
	public String shipmentForm(@ModelAttribute("shipment") Shipment shipment, Model model) {
		model.addAttribute("carriersList", carrierRepo.findAll());
		return "shipment_form";
	}

	@PostMapping("/shipments/save")
	public String shipmentSave(@Valid @ModelAttribute("shipment") Shipment shipment,
			                   BindingResult bindingResult,
			                   Model model) {

		if (bindingResult.hasErrors()) {
			model.addAttribute("carriersList", carrierRepo.findAll());
			return "shipment_form";
		}

		shipmentRepo.save(shipment);
		return "redirect:/shipments";
	}

	@GetMapping("/shipments/update/{id}")
	public String shipmentUpdate(@PathVariable("id") Integer id, Model model) {
		Optional<Shipment> shipmentOpt = shipmentRepo.findById(id);
		Shipment shipment = shipmentOpt.orElseThrow(
				() -> new IllegalArgumentException("Id de encomenda inválido."));

		model.addAttribute("shipment", shipment);
		model.addAttribute("carriersList", carrierRepo.findAll());
		return "shipment_form";
	}

	@GetMapping("/shipments/delete/{id}")
	public String shipmentDelete(@PathVariable("id") Integer id) {
		Optional<Shipment> shipmentOpt = shipmentRepo.findById(id);
		Shipment shipment = shipmentOpt.orElseThrow(
				() -> new IllegalArgumentException("Id de encomenda inválido."));

		shipmentRepo.delete(shipment);
		return "redirect:/shipments";
	}
}