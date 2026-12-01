package l30;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList a;

    /* JADX INFO: renamed from: l30.a$a, reason: collision with other inner class name */
    public static class C0157a {
        public static final a a = new a();
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-388134311") ? (a) iSurgeon.surgeon$dispatch("-388134311", new Object[0]) : C0157a.a;
    }

    public final void b(b40.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138135178")) {
            iSurgeon.surgeon$dispatch("1138135178", new Object[]{this, aVar});
            return;
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (!this.a.contains(aVar)) {
            this.a.add(aVar);
        }
        f.f("AppMonitorManager.registerAppMonitorAdapter.", new Object[0]);
    }

    public final void c(String str, Map map, HashMap map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320446890")) {
            iSurgeon.surgeon$dispatch("320446890", new Object[]{this, str, map, map2});
            return;
        }
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                for (m30.a aVar : this.a) {
                    if (aVar != null) {
                        aVar.a(str, map, map2);
                    }
                }
            }
        } catch (Throwable th) {
            f.h("AppMonitorManager.stat.error.", th);
        }
    }
}
