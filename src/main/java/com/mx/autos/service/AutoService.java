package com.mx.autos.service;

import org.springframework.stereotype.Service;

import com.mx.autos.dao.AutoDao;

@Service
public class AutoService {

	private AutoDao dao;
	
	public AutoService( AutoDao autoDao ) {
		dao = autoDao;
	}
}
