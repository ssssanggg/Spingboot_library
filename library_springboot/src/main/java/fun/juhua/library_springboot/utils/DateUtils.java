package fun.juhua.library_springboot.utils;

import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

//时间工具类，实现字符串转换成Date类型

public class DateUtils {
    //将符合特定格式的日期时间字符串（经过替换"+"操作）解析并转换为Timestamp对象，格式为"yyyy-MM-dd HH:mm:ss"
    public Date toDate(String strDate) {
        strDate = strDate.replace("+", " ");
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        ParsePosition pos = new ParsePosition(0);
        Date date = formatter.parse(strDate, pos);
        return Timestamp.valueOf(
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.SIMPLIFIED_CHINESE).format(date)
        );
    }
}
