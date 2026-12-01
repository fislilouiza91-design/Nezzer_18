package y30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static class a {
        public static final e a = new e();
    }

    public static e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1998650926") ? (e) iSurgeon.surgeon$dispatch("1998650926", new Object[0]) : a.a;
    }

    public final void b(int i, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108860635")) {
            iSurgeon.surgeon$dispatch("-1108860635", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z), str});
            return;
        }
        HashMap map = a;
        map.put("isSnackbarShowed", String.valueOf(z));
        map.put("snackbarHeight", String.valueOf(i));
        map.put("uri", str);
        if (str != null) {
            b.put(str, map);
        }
        if (AEHouyiProcessor.H()) {
            t30.f.a("updateSnackbarStauts, isSnackbarShowed: %s, snackbarHeight: %s", Boolean.valueOf(z), Integer.valueOf(i));
        }
    }
}
