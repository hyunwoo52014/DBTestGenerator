package service;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import mapper.CreateMapper;

@Service
public class CreateService {
	
	CreateMapper mapper;

	public CreateService(CreateMapper mapper) {
		this.mapper = mapper;
	}
	
	Logger logger = LoggerFactory.getLogger(CreateService.class);
	
	public String createExecute (String targetSQL) {
		logger.info(">>> createExecute");
		int resultCode = this.mapper.createExecutor(targetSQL);
		logger.info("<<< createExecute");
		String result = "DONE";
		if(resultCode < 0) {
			return "FAIL";
		}
		return result;
	}
	
	public String insertData(String tableName, String columns, String datas) {
		logger.info(">>> insertData");
		int resultCode = -1;
		try {
			Map<String, Object> params = new HashMap();
			params.put("tableName", tableName);
			params.put("columns", columns.split(","));
			params.put("values", datas.split(","));
			resultCode = this.mapper.insertData(params);
		} catch (Exception e) {
			logger.error(e.getMessage());
		}
		logger.info("<<< insertData");
		if(resultCode < 0) {
			return "FAIL";
		}
		return "SUCCESS";
	}
}
