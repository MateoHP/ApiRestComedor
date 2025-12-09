package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.entity.Meseros;
import com.mx.ApiRestComedor.repository.MeseroRepository;


@Service
public class MeseroServImp {
	
	@Autowired
	MeseroRepository meseroRepository;
	
	@Transactional(readOnly = true)
	public List<Meseros> listar(){
		return meseroRepository.findAll();
	} 
	
	
	@Transactional
	public String guardar(Meseros mesero) {
		boolean bandera = false;
		for (Meseros m: meseroRepository.findAll()) {
			if (m.getIdMesero().equals(mesero.getIdMesero())){
				return "idYaExiste";
			}else if(m.getNombre().equals(mesero.getNombre()) && m.getApp().equals(mesero.getApp()) && m.getApm().equals(mesero.getApm())) {
				return "nombreYaExiste";
			}
		}
		if (!bandera)
			meseroRepository.save(mesero);
		return "";
	}
	
	@Transactional(readOnly = true)
	public Meseros buscar(Integer idMesero) {
		Meseros meseroEnco = meseroRepository.findById(idMesero).orElse(null);
		return meseroEnco;
	}
	
	@Transactional
	public boolean editar(Meseros mesero) {
		if (buscar(mesero.getIdMesero()) == null)
			return false;
		else
			meseroRepository.save(mesero);
			return true;
	}
	
	public boolean eliminar(Integer idMesero) {
		if(buscar(idMesero)== null)
			return false;
		else {
			meseroRepository.deleteById(idMesero);
			return true;
	
		}
	}
}
