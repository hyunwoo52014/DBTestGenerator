package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapper.CreateMapper;

@Service(value = "CreateService")
public class CreateService {
	
	@Autowired
	CreateMapper mapper;
	
	public void createDataBase (String dataBaseName) {
		String sql = "";
		this.mapper.createExecutor(sql);
	}
}
