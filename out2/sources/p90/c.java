package p90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import io.reactivex.internal.operators.observable.r;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import uu1.l;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final i90.d a;

    public c(@NotNull i90.d dVar) {
        this.a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    public static l90.c a(c cVar, l90.a aVar) {
        Object obj;
        HashMap map;
        String string;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-640233714")) {
            return (l90.c) iSurgeon.surgeon$dispatch("-640233714", new Object[]{cVar, aVar});
        }
        i.f(cVar, "this$0");
        i.f(aVar, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2071657193")) {
            return (l90.c) iSurgeon2.surgeon$dispatch("-2071657193", new Object[]{cVar, aVar});
        }
        lt.c cVarB = aVar.b();
        JSONObject jSONObjectA = aVar.a();
        String str = null;
        Object obj3 = jSONObjectA != null ? jSONObjectA.get("selectedTrackingNumber") : null;
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObjectA2 = aVar.a();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1203121039")) {
            map = (HashMap) iSurgeon3.surgeon$dispatch("-1203121039", new Object[]{cVar, jSONObjectA2});
        } else {
            if (jSONObjectA2 == null) {
                obj = null;
            } else {
                if (!jSONObjectA2.containsKey("UTParams")) {
                    jSONObjectA2 = null;
                }
                if (jSONObjectA2 != null) {
                    obj = jSONObjectA2.get("UTParams");
                } else {
                    obj = null;
                }
            }
            if (obj instanceof Map) {
                HashMap map2 = new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (key instanceof String) {
                        if (value == null || (string = value.toString()) == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        map2.put(key, string);
                    }
                }
                map = map2;
            } else {
                map = null;
            }
        }
        JSONObject jSONObjectA3 = aVar.a();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-319522309")) {
            str = (String) iSurgeon4.surgeon$dispatch("-319522309", new Object[]{cVar, jSONObjectA3});
        } else {
            if (jSONObjectA3 == null) {
                obj2 = null;
            } else {
                if (!jSONObjectA3.containsKey("trackingDesc")) {
                    jSONObjectA3 = null;
                }
                if (jSONObjectA3 != null) {
                    obj2 = jSONObjectA3.get("trackingDesc");
                } else {
                    obj2 = null;
                }
            }
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 != null && str3.length() > 0) {
                str = str3;
            }
        }
        return new l90.c(cVarB, str2, map, str);
    }

    @NotNull
    public final l<l90.c> b(@NotNull l90.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442314703")) {
            return (l) iSurgeon.surgeon$dispatch("-1442314703", new Object[]{this, bVar});
        }
        i.f(bVar, "param");
        l<l90.a> lVarE = this.a.e(bVar);
        h hVar = new h() { // from class: p90.b
            public final Object apply(Object obj) {
                return c.a(this.a, (l90.a) obj);
            }
        };
        lVarE.getClass();
        return new r(lVarE, hVar);
    }
}
