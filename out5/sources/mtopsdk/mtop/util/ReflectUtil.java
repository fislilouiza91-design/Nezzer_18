package mtopsdk.mtop.util;

import com.alibaba.fastjson.JSON;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReflectUtil {
    public static MtopRequest a(sx1.a aVar) {
        MtopRequest mtopRequest = new MtopRequest();
        if (aVar != null) {
            b(mtopRequest, aVar);
        }
        return mtopRequest;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void b(MtopRequest mtopRequest, Object obj) {
        byte b;
        try {
            HashMap map = new HashMap();
            Class<?> cls = obj.getClass();
            ArrayList<Field> arrayList = new ArrayList();
            Class<?> superclass = cls;
            while (true) {
                if (superclass == null || superclass == Object.class) {
                    break;
                }
                for (Field field : superclass.getDeclaredFields()) {
                    if (superclass == cls || field.isAccessible()) {
                        arrayList.add(field);
                    }
                }
                superclass = cls.getSuperclass();
            }
            for (Field field2 : arrayList) {
                String strA = b.a(field2);
                if (!strA.contains("$") && !strA.equals("serialVersionUID") && !strA.equals("ORIGINALJSON")) {
                    field2.setAccessible(true);
                    switch (strA.hashCode()) {
                        case -513196083:
                            if (strA.equals("NEED_SESSION")) {
                                b = 3;
                            } else {
                                b = -1;
                            }
                            break;
                        case 397645513:
                            if (strA.equals("NEED_ECODE")) {
                                b = 2;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1069590712:
                            if (strA.equals("VERSION")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                            break;
                        case 1779423664:
                            if (strA.equals("API_NAME")) {
                                b = 0;
                            } else {
                                b = -1;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 0) {
                        Object obj2 = field2.get(obj);
                        if (obj2 != null) {
                            mtopRequest.setApiName(obj2.toString());
                        }
                    } else if (b == 1) {
                        Object obj3 = field2.get(obj);
                        if (obj3 != null) {
                            mtopRequest.setVersion(obj3.toString());
                        }
                    } else if (b == 2) {
                        mtopRequest.setNeedEcode(field2.getBoolean(obj));
                    } else if (b != 3) {
                        Object obj4 = field2.get(obj);
                        if (obj4 != null) {
                            if (obj4 instanceof String) {
                                map.put(strA, obj4.toString());
                            } else {
                                map.put(strA, JSON.toJSONString(obj4));
                            }
                        }
                    } else {
                        mtopRequest.setNeedSession(field2.getBoolean(obj));
                    }
                }
            }
            mtopRequest.dataParams = map;
            mtopRequest.setData(convertMapToDataStr(map));
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.ReflectUtil", null, "parseParams failed.", e);
        }
    }

    public static String convertMapToDataStr(Map<String, String> map) {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    try {
                        sbA.append(JSON.toJSONString(key));
                        sbA.append(":");
                        sbA.append(JSON.toJSONString(value));
                        sbA.append(",");
                    } catch (Throwable th) {
                        StringBuilder sb = new StringBuilder(64);
                        sb.append("[convertMapToDataStr] convert key=");
                        sb.append(key);
                        sb.append(",value=");
                        sb.append(value);
                        sb.append(" to dataStr error.");
                        TBSdkLog.e("mtopsdk.ReflectUtil", null, sb.toString(), th);
                    }
                }
            }
            int length = sbA.length();
            if (length > 1) {
                sbA.deleteCharAt(length - 1);
            }
        }
        sbA.append("}");
        return sbA.toString();
    }
}
