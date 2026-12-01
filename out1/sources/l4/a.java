package l4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static v4.a a(long j10, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "66720118")) {
            return (v4.a) iSurgeon.surgeon$dispatch("66720118", new Object[]{Long.valueOf(j10), aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return null;
        }
        v4.a aVarB = b(j10, aHERuntimeContext);
        if (aVarB != null) {
            return aVarB;
        }
        synchronized (a.class) {
            try {
                v4.a aVarB2 = b(j10, aHERuntimeContext);
                if (aVarB2 != null) {
                    return aVarB2;
                }
                String str = aHERuntimeContext.O().get(j10);
                if (str != null) {
                    try {
                        v4.a aVar = (v4.a) Class.forName(str).newInstance();
                        try {
                            aHERuntimeContext.P().put(j10, aVar);
                            j.k().put(j10, aVar);
                            aVarB2 = aVar;
                        } catch (Throwable th2) {
                            th = th2;
                            aVarB2 = aVar;
                            th.printStackTrace();
                            HashMap map = new HashMap();
                            map.put("id", String.valueOf(j10));
                            map.put("className", str);
                            i.t("AHEWidgetNodeCompensate", "AHE_DataParser_Not_Found", map);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return aVarB2;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static v4.a b(long j10, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062974957")) {
            return (v4.a) iSurgeon.surgeon$dispatch("-2062974957", new Object[]{Long.valueOf(j10), aHERuntimeContext});
        }
        v4.a aVar = aHERuntimeContext.P().get(j10);
        return aVar == null ? j.k().get(j10) : aVar;
    }
}
