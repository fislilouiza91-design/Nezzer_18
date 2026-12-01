package dc;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Map a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442640923")) {
            return (Map) iSurgeon.surgeon$dispatch("1442640923", new Object[]{null});
        }
        if (!x.f((String) null)) {
            return null;
        }
        new HashMap().put("tb_eagleeyex_scm_project", null);
        throw null;
    }

    public static Map b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923302192")) {
            return (Map) iSurgeon.surgeon$dispatch("923302192", new Object[]{null});
        }
        if (!x.f((String) null)) {
            return null;
        }
        new HashMap();
        throw null;
    }

    public static void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390868779")) {
            iSurgeon.surgeon$dispatch("-1390868779", new Object[]{context});
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (f7.a.InterfaceC0116a interfaceC0116a : f7.a.f13323a.getDebugItemCreators()) {
            if (interfaceC0116a instanceof f7.a.InterfaceC0116a) {
                arrayList.add(interfaceC0116a);
            }
        }
    }
}
