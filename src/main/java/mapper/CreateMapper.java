package mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CreateMapper {
	
	public int createExecutor(String sql);
	public int insertData(Map<String, Object> params);
}
