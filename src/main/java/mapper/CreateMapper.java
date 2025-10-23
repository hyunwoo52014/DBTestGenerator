package mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import model.TableColumnModel;

@Mapper
public interface CreateMapper {
	
	public int createExecutor(String sql);
	public int insertData(String targetDatabase, String tableName, String columnName, List<?> datas);
}
