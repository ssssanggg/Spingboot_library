package fun.juhua.library_springboot.mapper;
//导入MyBatis-Plus的BaseMapper类
//导入自定义的Borrow实体类，用来映射数据库中的borrow表
//导入 @Repository 注解，将 BorrowMapper 标识为一个数据访问层（DAO）组件
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import fun.juhua.library_springboot.entity.Borrow;
import org.springframework.stereotype.Repository;

//用于标记数据访问层（DAO层）的Bean，便于进行数据库操作，并提供事务管理功能。简而言之，它表明类负责数据持久化操作
@Repository
//定义了 BorrowMapper 接口，并继承了 MyBatis-Plus 提供的 BaseMapper 接口
public interface BorrowMapper extends BaseMapper<Borrow> {
}
