package x30;

import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final f a = new f();
    }

    public static f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "276676460") ? (f) iSurgeon.surgeon$dispatch("276676460", new Object[0]) : a.a;
    }

    public final void a(int i, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414025926")) {
            iSurgeon.surgeon$dispatch("1414025926", new Object[]{this, Integer.valueOf(i), str, str2});
            return;
        }
        HashMap map = new HashMap();
        map.put("snackbarHeight", String.valueOf(i));
        map.put("uri", str2);
        xm.a aVar = new xm.a();
        aVar.a = str;
        aVar.b = JSON.toJSONString(map);
        try {
            vm.e.a().e(aVar, EventMode.BROADCAST);
            if (AEHouyiProcessor.H()) {
                t30.f.a("Snackbar fire event snackbarDidShow: %s, snackbarHeight: %s, uri: %s", str, String.valueOf(i), str2);
            }
        } catch (Exception e) {
            l.a("SnackBarDisplayedSituationFireGun_fireEvent", e);
            if (AEHouyiProcessor.H()) {
                t30.f.a("Snackbar fire event failed snackbarDidShow: %s", str);
            }
        }
    }

    public final void c(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221412469")) {
            iSurgeon.surgeon$dispatch("1221412469", new Object[]{this, Integer.valueOf(i), str});
        } else {
            if (i <= 0) {
                return;
            }
            y30.e.a().b(i, str, true);
            a(i, "AEHouyiSnackbarDidShow", str);
        }
    }

    public final void d(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709273378")) {
            iSurgeon.surgeon$dispatch("-1709273378", new Object[]{this, Integer.valueOf(i), str});
        } else {
            y30.e.a().b(i, str, false);
            a(i, "AEHouyiSnackbarClosed", str);
        }
    }
}
