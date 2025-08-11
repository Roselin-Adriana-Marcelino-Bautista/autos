package com.mx.autos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.autos.entidad.Auto;

@Repository
public interface AutoDao extends JpaRepository<Auto, String>{

	 List<Auto> findByCurpPersona(String curpPersona);
}
