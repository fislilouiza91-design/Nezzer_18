package m5;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f61661a = new HashMap();

    /* JADX INFO: renamed from: m5.a$a, reason: collision with other inner class name */
    public static class C0760a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f61662a = new a();
    }

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-233533613") ? (a) iSurgeon.surgeon$dispatch("-233533613", new Object[0]) : C0760a.f61662a;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-4735517")) {
            iSurgeon.surgeon$dispatch("-4735517", new Object[]{this});
        } else {
            this.f61661a.clear();
        }
    }

    public final AHETemplateItem c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1683239572") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("1683239572", new Object[]{this, str}) : (AHETemplateItem) this.f61661a.get(str);
    }

    public final void d(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636567703")) {
            iSurgeon.surgeon$dispatch("-1636567703", new Object[]{this, aHETemplateItem});
        } else {
            this.f61661a.put(aHETemplateItem.name, aHETemplateItem);
        }
    }
}
