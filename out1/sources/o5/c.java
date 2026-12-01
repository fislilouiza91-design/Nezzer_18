package o5;

import androidx.fragment.app.g0;
import anet.channel.status.NetworkStatusHelper;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.l0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f15021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<d5.b> f15022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap f15023c;

    public interface a {
        void a(AHETemplateItem aHETemplateItem, HashMap<String, String> map);

        void b(f0<AHETemplateItem> f0Var, HashMap<String, String> map);
    }

    public static void a(c cVar, AHETemplateItem aHETemplateItem) {
        ConcurrentHashMap concurrentHashMap;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959885153")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-959885153", new Object[]{cVar, aHETemplateItem})).getClass();
            return;
        }
        if (aHETemplateItem == null || (concurrentHashMap = cVar.f15023c) == null || concurrentHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (aHETemplateItem.getIdentifier().equals(entry.getKey())) {
                concurrentHashMap.remove(entry.getKey());
                if (AHEngine.y()) {
                    b5.a.b("AHEDownloadManager", aHETemplateItem.getIdentifier() + " 已在下载完成，从队列移除 " + concurrentHashMap.size());
                    return;
                }
                return;
            }
        }
    }

    public static void b(boolean z10, long j10, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016188718")) {
            iSurgeon.surgeon$dispatch("-1016188718", new Object[]{Boolean.valueOf(z10), Long.valueOf(j10), map});
            return;
        }
        try {
            map.put("downloadSuccess", String.valueOf(z10));
            map.put("ConsumingTime", String.valueOf(j10 / 1000000.0f));
            if (z10) {
                return;
            }
            map.put("networkStatus", String.valueOf(NetworkStatusHelper.d()));
        } catch (Throwable unused) {
        }
    }

    public static void c(c cVar, String str, AHETemplateItem aHETemplateItem, long j10, HashMap map) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135357535")) {
            iSurgeon.surgeon$dispatch("-1135357535", new Object[]{cVar, "Downloader_download", str, aHETemplateItem, Long.valueOf(j10), map});
        } else {
            AHEAppMonitor.l(2, str, "Downloader", "Downloader_download", aHETemplateItem, map, j10);
        }
    }

    public static void d(c cVar, com.ahe.android.hybridengine.h hVar) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594175966")) {
            iSurgeon.surgeon$dispatch("1594175966", new Object[]{cVar, hVar});
        } else {
            AHEAppMonitor.h(hVar);
        }
    }

    public static void e(c cVar, String str, AHETemplateItem aHETemplateItem, j jVar, a aVar) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978749213")) {
            iSurgeon.surgeon$dispatch("978749213", new Object[]{cVar, str, aHETemplateItem, jVar, aVar});
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        f0<AHETemplateItem> f0Var = new f0<>();
        com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(str);
        k kVar = cVar.f15021a;
        String str2 = g0.b(kVar) ? "networkSdk" : "custom";
        map.put("loader", str2);
        byte[] bArrC = g0.b(kVar) ? kVar.c(aHETemplateItem.templateUrl, str, aHETemplateItem, map) : kVar.b(aHETemplateItem.templateUrl);
        if (bArrC == null) {
            com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("Downloader", "Downloader_download", 60000);
            aVar2.f5163e = "loader: ".concat(str2);
            f0Var.f5124a = aHETemplateItem;
            hVar.f5155b = aHETemplateItem;
            hVar.f5156c.add(aVar2);
            f0Var.d(hVar);
            aVar.b(f0Var, map);
            return;
        }
        StringBuilder sb2 = new StringBuilder(p5.b.d().c());
        sb2.append('/');
        sb2.append(str);
        sb2.append('/');
        sb2.append(aHETemplateItem.name);
        sb2.append('/');
        if (e.d(aHETemplateItem, bArrC, androidx.appcompat.view.menu.a.b(sb2, aHETemplateItem.version, '/'), jVar, hVar)) {
            aVar.a(aHETemplateItem, map);
            return;
        }
        f0Var.f5124a = aHETemplateItem;
        f0Var.d(hVar);
        aVar.b(f0Var, map);
    }

    public final void f(String str, ArrayList arrayList, j jVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278316164")) {
            iSurgeon.surgeon$dispatch("-1278316164", new Object[]{this, str, arrayList, jVar, Boolean.valueOf(z10)});
            return;
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        s5.a aVar = new s5.a(0, new o5.a(this, arrayList, str, jVar, z10));
        if (z10) {
            s5.c.g(aVar);
        } else {
            aVar.run();
        }
    }

    public final List g(String str, ArrayList arrayList, l0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585945812")) {
            return (List) iSurgeon.surgeon$dispatch("585945812", new Object[]{this, str, arrayList, cVar});
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (arrayList != null && arrayList.size() > 0) {
            CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
            s5.c.g(new s5.a(0, new b(this, arrayList, str, cVar, copyOnWriteArrayList, countDownLatch)));
            try {
                countDownLatch.await(1500L, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
            }
        }
        return copyOnWriteArrayList;
    }
}
