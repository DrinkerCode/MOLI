package cn.ftj.Util.BaseUtil;

import com.bestvike.linq.Linq;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/**
 * @Author Thaddock
 * @Data 2025/5/9 16:57
 **/
public class StringUtil {

    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }


    public static Boolean isNotEmpty(Object inString) {
        return isEmpty(inString) == Boolean.FALSE;
    }

    public static boolean isEmpty(Object inString) {
        return isEmpty(inString, false);
    }

    public static boolean isEmpty(Object inString, boolean isCheck) {
        if (inString == null) {
            return true;
        } else {
            if (inString instanceof String) {
                String value = String.valueOf(inString).trim();
                if ("".equals(value) || "null".equals(value)) {
                    return true;
                }
            } else {
                if (inString instanceof Map) {
                    if (isCheck == Boolean.FALSE) {
                        return ((Map)inString).size() <= 0;
                    }

                    Map map = (Map)inString;
                    Iterator var3 = map.keySet().iterator();

                    Object item;
                    do {
                        if (!var3.hasNext()) {
                            return true;
                        }

                        item = var3.next();
                    } while(isEmpty(map.get(item)) != Boolean.FALSE);

                    return false;
                }

                if (inString instanceof Collection) {
                    if (isCheck == Boolean.FALSE) {
                        return ((Collection)inString).size() <= 0;
                    }

                    return Linq.of((Collection)inString).where(StringUtil::isNotEmpty).count() <= 0;
                }

                if (inString.getClass().isArray() == Boolean.TRUE) {
                    if (isCheck == Boolean.FALSE) {
                        return Array.getLength(inString) <= 0;
                    }

                    return Linq.of((Object[])((Object[])inString)).where(StringUtil::isNotEmpty).count() <= 0;
                }
            }

            return false;
        }
    }

}
