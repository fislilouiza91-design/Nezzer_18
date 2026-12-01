package qv;

import com.ahe.android.hybridengine.animation.m0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Object a = new Object();

    @NotNull
    public final LinkedHashSet b = new LinkedHashSet();

    public c(@NotNull m0 m0Var) {
    }

    public final void a(@NotNull List<? extends AHETemplateItem> list) {
        List listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737579631")) {
            iSurgeon.surgeon$dispatch("1737579631", new Object[]{this, list});
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.a) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
                for (AHETemplateItem aHETemplateItem : list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    linkedHashMap.putIfAbsent(InstrumentAPI.support(iSurgeon2, "504901986") ? (String) iSurgeon2.surgeon$dispatch("504901986", new Object[]{this, aHETemplateItem}) : aHETemplateItem.name + ':' + aHETemplateItem.version, aHETemplateItem);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (this.b.add((String) entry.getKey())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                listI0 = y.i0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listI0.isEmpty()) {
            return;
        }
        try {
            HomePreloadManager.a(listI0);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }
}
