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

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Carrier;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.CarrierRepository;
import jakarta.validation.Valid;

@Controller
public class CarrierController {

	@Autowired
	private CarrierRepository carrierRepo;
	
	@GetMapping("/carriers")
	public String listCArriers(Model model) {
		List<Carrier> carriers = carrierRepo.findAll();
		model.addAttribute("carriersList", carriers);
		return "carriers";
	}
	
	@GetMapping("/carriers/form")
	public String carrierForm(@ModelAttribute("carrier") Carrier carrier) {
		return "carrier_form";
	}
	
	
	@PostMapping("/carriers/save")
	public String carrierSave(@Valid @ModelAttribute("carrier") Carrier carrier,
							BindingResult bindingResult) {
		if(bindingResult.hasErrors()) {
			return "carrier_form";
		}
		carrierRepo.save(carrier);
		return "redirect:/carriers";
	}
	
	

	@GetMapping("/carriers/update/{id}")
	public String carrierUpdate(@PathVariable("id") Integer id, Model model) {
		Optional<Carrier> carrierOpt = carrierRepo.findById(id);
		Carrier carrier = carrierOpt.orElseThrow(
				() -> new IllegalArgumentException("id de transportadora inválido."));
		model.addAttribute("carrier", carrier);
		return "carrier_form";
	}
	
	@GetMapping("/carriers/delete/{id}")
	public String carrierDelete(@PathVariable("id") Integer id,
	                            org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
	    Optional<Carrier> carrierOpt = carrierRepo.findById(id);
	    Carrier carrier = carrierOpt.orElseThrow(
	            () -> new IllegalArgumentException("Id de transportadora inválido."));

	    try {
	        carrierRepo.delete(carrier);
	    } catch (org.springframework.dao.DataIntegrityViolationException e) {
	        redirectAttributes.addFlashAttribute("erroExclusao",
	                "Não é possível excluir esta transportadora pois existem encomendas vinculadas a ela.");
	    }
	    return "redirect:/carriers";
	}
	
}
