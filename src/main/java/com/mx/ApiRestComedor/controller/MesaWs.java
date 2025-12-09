package com.mx.ApiRestComedor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.entity.Mesas;
import com.mx.ApiRestComedor.service.MesaServImp;

@RestController
@RequestMapping(path = "MesaWs")
@CrossOrigin
public class MesaWs {

	@Autowired
	MesaServImp mesaServImp;
	
	//http://localhost:9000/MesaWs/mostrar
	@GetMapping(path = "mostrar")
	public List<Mesas> mostrar(){
		return mesaServImp.mostrar();
	}
	
	//http://localhost:9000/MesaWs/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Mesas mesa){
		String response = mesaServImp.guardar(mesa);
		if(response.equals("idMesaExiste"))
			return new ResponseEntity<String>("No se guardó, ya existe ese idMesa",HttpStatus.OK);
		else if(response.equals("numeroMesaExiste"))
			return new ResponseEntity<String>("No se guardó, ya existe ese numeroMesa",HttpStatus.OK);
		else if(response.equals("noExisteIdMesero"))
			return new ResponseEntity<String>("No se guardó, no existe ese idMesero",HttpStatus.OK);
		else
			return new ResponseEntity<Mesas>(mesa,HttpStatus.CREATED);
	}
	
	//http://localhost:9000/MesaWs/buscar/{id}
	@GetMapping(path = "buscar/{idMesa}")
	public ResponseEntity<?> buscar(@PathVariable("idMesa") Integer idMesa){
		if(mesaServImp.buscar(idMesa) == null)
			return new ResponseEntity<String>("No existe ese idMesa",HttpStatus.OK);
		else
			return new ResponseEntity<Mesas>(mesaServImp.buscar(idMesa),HttpStatus.OK);
	}
	
	//http://localhost:9000/MesaWs/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Mesas mesa){
		String response = mesaServImp.editar(mesa);
		
		if(response.equals("idMesaNoExiste"))
			return new ResponseEntity<String>("No se editó, no existe ese idMesa",HttpStatus.OK);
		else if(response.equals("idMeseroNoExiste"))
			return new ResponseEntity<String>("No se editó, no existe ese idMesero",HttpStatus.OK);
		else
			return new ResponseEntity<Mesas>(mesa,HttpStatus.CREATED);
	}
	
	//http://localhost:9000/MesaWs/eliminar/{idMesa}
	@DeleteMapping(path = "eliminar/{idMesa}")
	public ResponseEntity<String> eliminar(@PathVariable("idMesa") Integer idMesa){
		if(mesaServImp.eliminar(idMesa) ==  false)
			return new ResponseEntity<String>("No existe ese idMesa",HttpStatus.OK);
		else
			return new ResponseEntity<String>("Se eliminó con éxito",HttpStatus.OK);
	}
}
