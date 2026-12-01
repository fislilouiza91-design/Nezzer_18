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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f60500a;

    /* JADX INFO: renamed from: l30.a$a, reason: collision with other inner class name */
    public static class C0730a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f60501a = new a();
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-388134311") ? (a) iSurgeon.surgeon$dispatch("-388134311", new Object[0]) : C0730a.f60501a;
    }

    public final void b(b40.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138135178")) {
            iSurgeon.surgeon$dispatch("1138135178", new Object[]{this, aVar});
            return;
        }
        if (this.f60500a == null) {
            this.f60500a = new ArrayList();
        }
        if (!this.f60500a.contains(aVar)) {
            this.f60500a.add(aVar);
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
            if (this.f60500a != null && !TextUtils.isEmpty(str)) {
                for (m30.a aVar : this.f60500a) {
                    if (aVar != null) {
                        aVar.a(str, map, map2);
                    }
                }
            }
        } catch (Throwable th2) {
            f.h("AppMonitorManager.stat.error.", th2);
        }
    }
}
