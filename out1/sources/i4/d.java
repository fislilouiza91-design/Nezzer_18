package i4;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.f;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f13894a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f13895b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f13896c = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13897a = new d();
    }

    public static d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-413150163") ? (d) iSurgeon.surgeon$dispatch("-413150163", new Object[0]) : a.f13897a;
    }

    public final void a(AHERootView aHERootView, AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979167150")) {
            iSurgeon.surgeon$dispatch("1979167150", new Object[]{this, aHERootView, aHETemplateItem, str});
            return;
        }
        if (aHERootView == null || TextUtils.isEmpty(str) || aHETemplateItem == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f13896c;
        Map concurrentHashMap2 = (Map) concurrentHashMap.get(str);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(str, concurrentHashMap2);
        }
        androidx.core.util.d fVar = (androidx.core.util.d) concurrentHashMap2.get(aHETemplateItem.getIdentifier());
        if (fVar == null) {
            fVar = new f(8);
            concurrentHashMap2.put(aHETemplateItem.getIdentifier(), fVar);
        }
        fVar.a(aHERootView);
    }

    public final void b(AHERootView aHERootView, AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485328334")) {
            iSurgeon.surgeon$dispatch("1485328334", new Object[]{this, aHERootView, aHETemplateItem, str});
            return;
        }
        if (aHERootView == null || TextUtils.isEmpty(str) || aHETemplateItem == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f13894a;
        Map concurrentHashMap2 = (Map) concurrentHashMap.get(str);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(str, concurrentHashMap2);
        }
        androidx.core.util.d fVar = (androidx.core.util.d) concurrentHashMap2.get(aHETemplateItem.getIdentifier());
        if (fVar == null) {
            fVar = new f(6);
            concurrentHashMap2.put(aHETemplateItem.getIdentifier(), fVar);
        }
        fVar.a(aHERootView);
    }

    public final AHERootView c(Context context, String str, String str2) {
        Map map;
        AHERootView aHERootView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378934219")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("378934219", new Object[]{this, context, str, str2});
        }
        if (str2 == null || TextUtils.isEmpty(str) || (map = (Map) this.f13895b.get(str)) == null || (aHERootView = (AHERootView) map.remove(str2)) == null) {
            return null;
        }
        if ((aHERootView.getContext() instanceof e) && context != null) {
            ((e) aHERootView.getContext()).b(context);
        }
        return aHERootView;
    }

    public final AHERootView e(Context context, AHETemplateItem aHETemplateItem, String str) {
        Map map;
        androidx.core.util.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247722263")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("247722263", new Object[]{this, context, aHETemplateItem, str});
        }
        if (aHETemplateItem == null || TextUtils.isEmpty(str) || (map = (Map) this.f13896c.get(str)) == null || (dVar = (androidx.core.util.d) map.get(aHETemplateItem.getIdentifier())) == null) {
            return null;
        }
        AHERootView aHERootView = (AHERootView) dVar.acquire();
        if (aHERootView != null && (aHERootView.getContext() instanceof e) && context != null) {
            ((e) aHERootView.getContext()).b(context);
        }
        return aHERootView;
    }

    public final AHERootView f(Context context, AHETemplateItem aHETemplateItem, String str) {
        Map map;
        androidx.core.util.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475596169")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("-475596169", new Object[]{this, context, aHETemplateItem, str});
        }
        if (aHETemplateItem == null || TextUtils.isEmpty(str) || (map = (Map) this.f13894a.get(str)) == null || (dVar = (androidx.core.util.d) map.get(aHETemplateItem.getIdentifier())) == null) {
            return null;
        }
        AHERootView aHERootView = (AHERootView) dVar.acquire();
        if (aHERootView != null && (aHERootView.getContext() instanceof e) && context != null) {
            ((e) aHERootView.getContext()).b(context);
        }
        return aHERootView;
    }

    public final void g(AHERootView aHERootView, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069417378")) {
            iSurgeon.surgeon$dispatch("-1069417378", new Object[]{this, str, str2, aHERootView});
            return;
        }
        if (aHERootView == null || TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f13895b;
        Map concurrentHashMap2 = (Map) concurrentHashMap.get(str);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(str, concurrentHashMap2);
        }
        concurrentHashMap2.put(str2, aHERootView);
    }
}
