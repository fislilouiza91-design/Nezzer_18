package fn1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.action.ReqInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class b<T> implements d<T, ReqInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fn1.d
    public final ReqInfo a(String str, @NonNull Map map, @Nullable Map map2) {
        Map map3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424453740")) {
            return (ReqInfo) iSurgeon.surgeon$dispatch("-1424453740", new Object[]{this, str, map, map2});
        }
        Object obj = map.get("reqInfo");
        if (!(obj instanceof Map)) {
            return new ReqInfo();
        }
        Map map4 = (Map) obj;
        String strCastToString = TypeUtils.castToString(map4.get("apiName"));
        String strCastToString2 = TypeUtils.castToString(map4.get("apiVersion"));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1877547314")) {
            map3 = (Map) iSurgeon2.surgeon$dispatch("1877547314", new Object[]{this, map4});
        } else {
            Object obj2 = map4.get("params");
            map3 = obj2 instanceof Map ? (Map) obj2 : null;
        }
        return new ReqInfo(strCastToString, strCastToString2, map3);
    }
}
