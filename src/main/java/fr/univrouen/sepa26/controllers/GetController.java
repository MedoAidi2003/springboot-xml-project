package fr.univrouen.sepa26.controllers;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import fr.univrouen.sepa26.model.Sepa26;

@RestController
public class GetController {
	@GetMapping("/resume")
	public String getListSepa26InXML() {
		return "Envoi de la liste des flux SEPA enregistrés";
	}

	@GetMapping("/guid")
	public String getSepa26InXML(@RequestParam(value = "guid") String texte) {
		return ("Détail de la transaction SEPA " + texte);
	}

	@GetMapping("test")
	public String getTest(@RequestParam(value = "nb") String nb, @RequestParam(value = "search") String test) {
		return ("Test :<br> guid = " + nb + "<br>titre = " + test);
	}

	@RequestMapping(value = "/xml", produces = MediaType.APPLICATION_XML_VALUE)
	public @ResponseBody Sepa26 getXML() {
		Sepa26 sepa = new Sepa26("123", "Test model", "2026-17-03T08:01:02");
		return sepa;
	}
}