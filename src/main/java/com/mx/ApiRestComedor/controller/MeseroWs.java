package com.mx.ApiRestComedor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.entity.Meseros;
import com.mx.ApiRestComedor.service.MeseroServImp;

@RestController
@RequestMapping(path = "MeseroWs")
@CrossOrigin

public class MeseroWs {

	@Autowired
	MeseroServImp meseroServImp;
	
	//http://localhost:9000/MeseroWs/mostrar
	@GetMapping(path = "listar")
	public List<Meseros> listar(){
		return meseroServImp.listar();
	}
	
	//http://localhost:9000/MeseroWs/
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Meseros mesero){
		try {
			String response = meseroServImp.guardar(mesero);
			if (response.equals("idYaExiste"))
				return new ResponseEntity<String>("No se guardó, ese ID ya existe", HttpStatus.OK);
			else if(response.equals("nombreYaExiste"))
				return new ResponseEntity<String>("No se guardó, ese Nombre ya existe", HttpStatus.OK);
			else 
				return new ResponseEntity<Meseros>(mesero , HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar " + e.getMessage() , HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/MeseroWs/buscarXid
	@GetMapping(path = "buscarXid")
	public ResponseEntity<?> buscar(@RequestBody Meseros mesero){
		Meseros meseroEnco = meseroServImp.buscar(mesero.getIdMesero());
		if (meseroEnco == null)
			return new ResponseEntity<String>("No existe ese Id de Mesero", HttpStatus.OK);
		else
			return new ResponseEntity<Meseros>(meseroEnco , HttpStatus.OK);
	}
	
	//http://localhost:9000/MeseroWs/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Meseros mesero){
		try {
			boolean response = meseroServImp.editar(mesero);
			if(response == false)
				return new ResponseEntity<String>("No existe ese Id de mesero",HttpStatus.OK);
			else 
				return new ResponseEntity<Meseros>(mesero,HttpStatus.OK);
		}catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar: " + e.getMessage(), HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/MeseroWs/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String> eliminar(@RequestBody Meseros mesero){
		try {
			boolean response = meseroServImp.eliminar(mesero.getIdMesero());
			if (response == false)
				return new ResponseEntity<String>("No existe ese idMesero para eliminar", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado con éxito", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar: " + e.getMessage(),HttpStatus.OK);
		}
	}
}
