package l4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static u a(long j10, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599722796")) {
            return (u) iSurgeon.surgeon$dispatch("1599722796", new Object[]{Long.valueOf(j10), aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return null;
        }
        u uVarB = b(j10, aHERuntimeContext);
        if (uVarB != null) {
            return uVarB;
        }
        synchronized (c.class) {
            try {
                u uVarB2 = b(j10, aHERuntimeContext);
                if (uVarB2 != null) {
                    return uVarB2;
                }
                String str = aHERuntimeContext.c0().get(j10);
                if (str != null) {
                    try {
                        u uVar = (u) Class.forName(str).newInstance();
                        try {
                            aHERuntimeContext.d0().put(j10, uVar);
                            j.l().put(j10, uVar);
                            uVarB2 = uVar;
                        } catch (Throwable th2) {
                            th = th2;
                            uVarB2 = uVar;
                            th.printStackTrace();
                            HashMap map = new HashMap();
                            map.put("id", String.valueOf(j10));
                            map.put("className", str);
                            i.t("AHEWidgetNodeCompensate", "AHE_WidgetNode_Not_Found", map);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return uVarB2;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static u b(long j10, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117237321")) {
            return (u) iSurgeon.surgeon$dispatch("2117237321", new Object[]{Long.valueOf(j10), aHERuntimeContext});
        }
        u uVar = aHERuntimeContext.d0().get(j10);
        return uVar == null ? j.l().get(j10) : uVar;
    }
}
