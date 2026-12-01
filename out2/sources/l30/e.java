package l30;

import b40.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.ArrayList;
import java.util.Map;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ArrayList a;

    public static class a {
        public static final e a = new e();
    }

    public static e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1476106629") ? (e) iSurgeon.surgeon$dispatch("-1476106629", new Object[0]) : a.a;
    }

    public final void b(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605332129")) {
            iSurgeon.surgeon$dispatch("-1605332129", new Object[]{this, gVar});
            return;
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (!this.a.contains(gVar)) {
            this.a.add(gVar);
        }
        f.f("registerUserTrackAdapter.", new Object[0]);
    }

    public final void c(String str, String str2, BaseConfigItem baseConfigItem, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252376850")) {
            iSurgeon.surgeon$dispatch("-1252376850", new Object[]{this, str, str2, baseConfigItem, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-168930906")) {
            iSurgeon2.surgeon$dispatch("-168930906", new Object[]{this, str, str2, baseConfigItem, map, Boolean.FALSE});
            return;
        }
        try {
            ArrayList<m30.b> arrayList = this.a;
            if (arrayList == null) {
                return;
            }
            for (m30.b bVar : arrayList) {
                if (bVar != null) {
                    bVar.a(str, str2, baseConfigItem, map);
                }
            }
        } catch (Throwable th) {
            f.h("trackAction error.", th);
        }
    }
}
