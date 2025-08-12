package com.mx.autos.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mx.autos.dao.AutoDao;
import com.mx.autos.dto.Respuesta;
import com.mx.autos.entidad.Auto;

@Service
public class AutoService {

	private AutoDao dao;
	
	public AutoService( AutoDao autoDao ) {
		dao = autoDao;
	}
	
	public ResponseEntity<List<Auto>> mostrar(){
		if(dao.findAll().isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(dao.findAll());
	}
	
	public Respuesta guardar(Auto auto) {
		Respuesta rs = new Respuesta();
		
		if(dao.existsById(auto.getMatricula())) {
			rs.setMensaje("El auto no se agrego porque ya existe esa matricula");
			rs.setSuccess(false);
			rs.setObj(auto);
			return rs;
		}
		
		dao.save(auto);
		rs.setMensaje("El auto se agrego con exito");
		rs.setSuccess(true);
		rs.setObj(auto);
		return rs;
	}
	
	public Respuesta editar(Auto auto) {
		Respuesta rs = new Respuesta();
		
		if(dao.existsById(auto.getMatricula())) {
			rs.setMensaje("El auto ha sido editado");
			dao.save(auto);
			rs.setSuccess(true);
			rs.setObj(auto);
			return rs;
		}
		
		
		rs.setMensaje("El auto no se ha editado");
		rs.setSuccess(true);
		rs.setObj(auto);
		return rs;
	}
	
	public Respuesta eliminar(Auto auto) {
		Respuesta rs = new Respuesta();
		auto = dao.findById(auto.getMatricula()).orElse(null);
		
		if(auto == null) {
			rs.setMensaje("El auto que tratas de eliminar no existe");
			rs.setSuccess(false);
			rs.setObj(auto);
			return rs;
		}
		
		rs.setObj(new Auto(auto.getMatricula(),
				auto.getModelo(),
				auto.getMarca(),
				auto.getAnio(),
				auto.getKilometraje(),
				auto.getPrecio(),
				auto.getCilindros(),
				auto.getCurpPersona()));
		dao.delete(auto);
		rs.setMensaje("El auto ha sido eliminado");
		rs.setSuccess(true);
		return rs;
		
	}
	
	public ResponseEntity<Auto> buscar(String matricula){
		Auto auto = dao.findById(matricula).orElse(null);
		if(auto == null) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(auto);
	}
	
	public ResponseEntity<List<Auto>> buscarPorCurp(String curp){
		List<Auto> autos = dao.findByCurpPersona(curp);
		
		if(autos.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(autos);
	}
}
