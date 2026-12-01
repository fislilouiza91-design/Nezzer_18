package m5;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.db.b.a;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.ahe.android.hybridengine.template.db.b f14669a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f14670a = new d();
    }

    public static d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612710727") ? (d) iSurgeon.surgeon$dispatch("-1612710727", new Object[0]) : a.f14670a;
    }

    public final void a(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111307271")) {
            iSurgeon.surgeon$dispatch("111307271", new Object[]{this, str, aHETemplateItem});
            return;
        }
        long jNanoTime = System.nanoTime();
        if (g()) {
            this.f14669a.d(aHETemplateItem, str);
        }
        h("DB_Delete", str, aHETemplateItem, System.nanoTime() - jNanoTime);
    }

    public final synchronized void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935107147")) {
            iSurgeon.surgeon$dispatch("-935107147", new Object[]{this, context, "ae_hybrid"});
            return;
        }
        if (context != null && !TextUtils.isEmpty("ae_hybrid")) {
            if (this.f14669a == null) {
                com.ahe.android.hybridengine.template.db.b bVar = new com.ahe.android.hybridengine.template.db.b();
                bVar.f5335a = bVar.new a(context);
                this.f14669a = bVar;
            }
        }
    }

    public final void d(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083307705")) {
            iSurgeon.surgeon$dispatch("1083307705", new Object[]{this, str, aHETemplateItem});
            return;
        }
        long jNanoTime = System.nanoTime();
        if (g()) {
            this.f14669a.h(aHETemplateItem, str);
        }
        h("DB_Store", str, aHETemplateItem, System.nanoTime() - jNanoTime);
    }

    public final LinkedList e(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660758880")) {
            return (LinkedList) iSurgeon.surgeon$dispatch("-1660758880", new Object[]{this, str, aHETemplateItem});
        }
        long jNanoTime = System.nanoTime();
        if (g()) {
            return this.f14669a.f(aHETemplateItem, str);
        }
        h("DB_Query", str, aHETemplateItem, System.nanoTime() - jNanoTime);
        return null;
    }

    public final Map<String, LinkedList<AHETemplateItem>> f(String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "785048878")) {
            return (Map) iSurgeon.surgeon$dispatch("785048878", new Object[]{this, str, strArr});
        }
        if (g()) {
            return this.f14669a.g(str, strArr);
        }
        return null;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720038306")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-720038306", new Object[]{this})).booleanValue();
        }
        if (this.f14669a == null) {
            c(AHEngine.p());
        }
        if (this.f14669a != null) {
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-208036909")) {
            iSurgeon2.surgeon$dispatch("-208036909", new Object[]{this, "DB_Open", 60016, "AHEDataBaseHelper == null"});
        } else {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AEHybridX_db");
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("DB", "DB_Open", 60016);
            aVar.f5163e = "AHEDataBaseHelper == null";
            ArrayList arrayList = new ArrayList();
            hVar.f5156c = arrayList;
            arrayList.add(aVar);
            AHEAppMonitor.h(hVar);
        }
        return false;
    }

    public final void h(String str, String str2, AHETemplateItem aHETemplateItem, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187535076")) {
            iSurgeon.surgeon$dispatch("187535076", new Object[]{this, str, str2, aHETemplateItem, Long.valueOf(j10)});
        } else {
            AHEAppMonitor.l(2, str2, "DB", str, aHETemplateItem, AHEAppMonitor.c(j10), j10);
        }
    }
}
