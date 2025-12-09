package com.mx.ApiRestComedor.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MESERO")
@Data
public class Meseros {

	@Id
	@Column(name = "ID")
	private Integer IdMesero;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "APP")
	private String app;
	
	@Column(name = "APM")
	private String apm;
	
	@Column(name = "SUELDO")
	private Float sueldo;
	
	//Relación entre las entidades
	//Un mesero tiene muchas mesas
	@OneToMany(mappedBy = "mesero", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Mesas> lista = new ArrayList<Mesas>();
	
}
