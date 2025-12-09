package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.entity.Mesas;
import com.mx.ApiRestComedor.entity.Meseros;
import com.mx.ApiRestComedor.repository.MesaRepository;
import com.mx.ApiRestComedor.repository.MeseroRepository;

@Service
public class MesaServImp {
	
	@Autowired
	MesaRepository mesaRepository;
		
	@Autowired
	MeseroRepository meseroRepository;
	
	@Transactional(readOnly = true)
	public List<Mesas> mostrar(){
		// Polimorfismo puro o casteo --- es cambiar un tipo de dato por otro
		return (List<Mesas>) mesaRepository.findAll();
	}
	
	@Transactional
	public String guardar(Mesas mesa) {
		
		Meseros meseroEnco = meseroRepository.findById(mesa.getMesero().getIdMesero()).orElse(null);
		Mesas mesaEncoId = mesaRepository.findById(mesa.getIdMesas()).orElse(null);
		Mesas mesaEncoNum = mesaRepository.findByNumMesa(mesa.getNumMesa()).orElse(null);
		
		if (meseroEnco != null) 
			if (mesaEncoId != null) 
				return "idMesaExiste";
			else if(mesaEncoNum != null)
				return "numeroMesaExiste";
			else {
				mesaRepository.save(mesa);
				return "guardado";
			}
				
		else
			return "noExisteIdMesero";
	}
	
	@Transactional(readOnly = true)
	public Mesas buscar(Integer idMesa) {
		return mesaRepository.findById(idMesa).orElse(null);
	}
	
	//Validar que el idProducto y idCategoria exista
	@Transactional
	public String editar(Mesas mesa) {
		Meseros meseroEnc = meseroRepository.findById(mesa.getMesero().getIdMesero()).orElse(null);
		Mesas mesaEnco = buscar(mesa.getIdMesas());
		if(meseroEnc != null)
			if(mesaEnco !=null ) {
				mesaRepository.save(mesa);
				return "editado";
			}else
				return "idMesaNoExiste";
		else
			return "idMeseroNoExiste";
	}
	
	@Transactional
	public boolean eliminar(Integer idMesa) {
		if(buscar(idMesa) != null) {
			mesaRepository.deleteById(idMesa);
			return true;
		}else
			return false;
	}
}
