package bu;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static <T> T a(String str, Type type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582699929")) {
            return (T) iSurgeon.surgeon$dispatch("1582699929", new Object[]{str, type});
        }
        try {
            return (T) JSON.parseObject(str, type, new Feature[0]);
        } catch (Exception e) {
            b.f("JsonUtil", "json can not convert to ".concat(type.getClass().getName()), e);
            return null;
        }
    }

    public static String b(Map<String, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212202614") ? (String) iSurgeon.surgeon$dispatch("-212202614", new Object[]{map}) : JSON.toJSONString(map);
    }
}
