package ub0;

import bc0.o;
import com.ahe.android.hybridengine.widget.t;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366779127")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1366779127", new Object[]{this, str})).booleanValue();
        }
        if ("detail".equals(str)) {
            return o.c();
        }
        if ("homepage".equals(str)) {
            return a.b().c();
        }
        if ("carts".equals(str)) {
            return o.b();
        }
        if ("placeorder".equals(str)) {
            return o.f();
        }
        return false;
    }

    public final x0 b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185421419")) {
            return (x0) iSurgeon.surgeon$dispatch("1185421419", new Object[]{this, str});
        }
        com.ahe.android.hybridengine.b bVarA = a.b().a(str);
        if (bVarA != null) {
            return bVarA.a();
        }
        return null;
    }

    public final String[] c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711234347")) {
            return (String[]) iSurgeon.surgeon$dispatch("-1711234347", new Object[]{this, str});
        }
        com.ahe.android.hybridengine.b bVarA = a.b().a(str);
        if (bVarA != null) {
            return bVarA.b();
        }
        return null;
    }
}
