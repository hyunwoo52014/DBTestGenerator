package service;


import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import mapper.CreateMapper;
import model.TableColumn;

@Service
public class CreateService {
	
	CreateMapper mapper;

	public CreateService(CreateMapper mapper) {
		this.mapper = mapper;
	}
	
	Logger logger = LoggerFactory.getLogger(CreateService.class);
	
	public int createDataBase (String dataBaseName) {
		logger.info(">>> createDataBase");
		String sql = "";
		int result = this.mapper.createExecutor(sql);
		logger.info("<<< createDataBase");
		return result;
	}
	
	public int createTable (String tableName, List<TableColumn> columns) {
		logger.info(">>> createTable");
		StringBuilder builder = new StringBuilder();
		for(TableColumn column : columns) {
			builder.append(column.getColumnName() + " " + 
						   column.getColumnType() + "(" + column.getLength() + ")"
						   + ","
			);
		}
		builder.deleteCharAt(builder.length()-1);
		String sql = "CREATE TABLE " + tableName + "("
				+ builder.toString()
				+ ")";
		int result = this.mapper.createExecutor(sql);
		logger.info("<<< createTable");
		return result;
	}
}
