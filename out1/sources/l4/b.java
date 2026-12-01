package l4;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.a1;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static a1 a(long j10, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772716248")) {
            return (a1) iSurgeon.surgeon$dispatch("-772716248", new Object[]{Long.valueOf(j10), aHERuntimeContext});
        }
        if (aHERuntimeContext == null) {
            return null;
        }
        a1 a1VarB = b(j10, aHERuntimeContext);
        if (a1VarB != null) {
            return a1VarB;
        }
        synchronized (b.class) {
            try {
                a1 a1VarB2 = b(j10, aHERuntimeContext);
                if (a1VarB2 != null) {
                    return a1VarB2;
                }
                String str = aHERuntimeContext.z().get(j10);
                if (str != null) {
                    try {
                        a1 a1Var = (a1) Class.forName(str).newInstance();
                        try {
                            AHELongSparseArray<a1> aHELongSparseArrayA = aHERuntimeContext.A();
                            if (aHELongSparseArrayA != null) {
                                aHELongSparseArrayA.put(j10, a1Var);
                            }
                            j.j().put(j10, a1Var);
                            a1VarB2 = a1Var;
                        } catch (Throwable th2) {
                            th = th2;
                            a1VarB2 = a1Var;
                            th.printStackTrace();
                            HashMap map = new HashMap();
                            map.put("id", String.valueOf(j10));
                            map.put("className", str);
                            i.t("AHEWidgetNodeCompensate", "AHE_EventHandler_Not_Found", map);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return a1VarB2;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static a1 b(long j10, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661278267")) {
            return (a1) iSurgeon.surgeon$dispatch("-661278267", new Object[]{Long.valueOf(j10), aHERuntimeContext});
        }
        a1 a1VarB = aHERuntimeContext.B(j10);
        return a1VarB == null ? j.j().get(j10) : a1VarB;
    }
}
