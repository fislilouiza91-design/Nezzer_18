package gq;

import android.app.Application;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.h;
import com.aliexpress.adc.cache.upr.pojo.ModuleConfig;
import com.aliexpress.adc.cache.upr.pojo.UprConfig;
import com.aliexpress.adc.manifest.provider.c;
import com.aliexpress.adc.utils.d;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.app.BaseApplication;
import hq.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nUprDownloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UprDownloadManager.kt\ncom/aliexpress/adc/cache/upr/download/UprDownloadManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,186:1\n1855#2,2:187\n1855#2,2:193\n215#3,2:189\n215#3,2:191\n*S KotlinDebug\n*F\n+ 1 UprDownloadManager.kt\ncom/aliexpress/adc/cache/upr/download/UprDownloadManager\n*L\n97#1:187,2\n176#1:193,2\n134#1:189,2\n165#1:191,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h a;

    @NotNull
    public final CopyOnWriteArrayList<hq.a> b;

    @NotNull
    public final CopyOnWriteArrayList<hq.a> c;

    /* JADX INFO: renamed from: gq.a$a, reason: collision with other inner class name */
    public static final class C0122a implements BaseApplication.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0122a() {
        }

        public final void onApplicationEnterBackground(@Nullable Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1806807837")) {
                iSurgeon.surgeon$dispatch("1806807837", new Object[]{this, application});
            }
        }

        public final void onApplicationEnterForeground(@Nullable Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1791591858")) {
                iSurgeon.surgeon$dispatch("1791591858", new Object[]{this, application});
                return;
            }
            StringBuilder sb = new StringBuilder("onApplicationEnterForeground , pendingTaskList size = ");
            a aVar = a.this;
            sb.append(aVar.c.size());
            d.w(sb.toString());
            a.a(aVar);
        }
    }

    public a(@NotNull h hVar) {
        i.f(hVar, "resourceCache");
        this.a = hVar;
        this.b = new CopyOnWriteArrayList<>();
        this.c = new CopyOnWriteArrayList<>();
    }

    public static final void a(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326622375")) {
            iSurgeon.surgeon$dispatch("326622375", new Object[]{aVar});
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList<hq.a> copyOnWriteArrayList = aVar.c;
            for (hq.a aVar2 : copyOnWriteArrayList) {
                i.e(aVar2, "task");
                arrayList.add(aVar2);
            }
            copyOnWriteArrayList.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((hq.a) it.next()).i();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@NotNull String str, @NotNull c.a.C0020a c0020a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811526203")) {
            iSurgeon.surgeon$dispatch("811526203", new Object[]{this, str, c0020a});
            return;
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        h hVar = this.a;
        if (hVar.c(str)) {
            byte[] bArrA = hVar.a(str);
            String str2 = bArrA != null ? new String(bArrA, kotlin.text.d.b) : null;
            if (str2 != null && str2.length() != 0 && fq.d.b(str2)) {
                c0020a.a(str2);
                d.w("[UprDownloadManager] already download , source = jsServiceUrl , url = ".concat(str));
                return;
            }
        }
        new hq.c(str, this.b, this.c, this.a, c0020a).i();
    }

    public final void c(@NotNull String str, @NotNull List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815122520")) {
            iSurgeon.surgeon$dispatch("1815122520", new Object[]{this, list, str});
            return;
        }
        i.f(list, "resourceList");
        i.f(str, "source");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (com.aliexpress.adc.utils.h.f(str2) && !this.a.c(str2)) {
                arrayList.add(str2);
            }
        }
        if (!arrayList.isEmpty()) {
            new b(arrayList, this.b, this.c, this.a, str).i();
            return;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("[UprDownloadManager] already download , source = ", str, ", size = ");
        sbA.append(list.size());
        d.w(sbA.toString());
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257722624")) {
            iSurgeon.surgeon$dispatch("1257722624", new Object[]{this});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        if (g0.b(aEApp)) {
            d.w("registerApplicationCallbacks");
            aEApp.registerApplicationCallbacks(new C0122a());
        }
    }

    public final void e(Map<String, ModuleConfig> map, String str, com.aliexpress.adc.utils.l.b bVar) {
        String url;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341699275")) {
            iSurgeon.surgeon$dispatch("-341699275", new Object[]{this, map, str, bVar});
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ModuleConfig>> it = map.entrySet().iterator();
        long j = 0;
        long jCurrentTimeMillis = 0;
        while (it.hasNext()) {
            ModuleConfig value = it.next().getValue();
            if (value != null && value.isCombo() && (url = value.getUrl()) != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (com.aliexpress.adc.utils.h.f(url)) {
                    long jCurrentTimeMillis3 = (System.currentTimeMillis() - jCurrentTimeMillis2) + j;
                    if (!this.a.c(url)) {
                        arrayList.add(url);
                    }
                    jCurrentTimeMillis = (System.currentTimeMillis() - jCurrentTimeMillis2) + jCurrentTimeMillis;
                    j = jCurrentTimeMillis3;
                }
            }
        }
        if (bVar != null) {
            StringBuilder sbA = androidx.concurrent.futures.a.a(j, "travel to filter need combo modules, costComboTime:", " ms, costExistTime:");
            sbA.append(jCurrentTimeMillis);
            sbA.append(" ms");
            bVar.g(sbA.toString());
        }
        if (arrayList.isEmpty()) {
            StringBuilder sbA2 = androidx.appcompat.view.a.a("[UprDownloadManager] already download , source = ", str, ", size = ");
            sbA2.append(map.size());
            d.w(sbA2.toString());
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2052769953")) {
                iSurgeon2.surgeon$dispatch("2052769953", new Object[]{this, arrayList, str});
            } else {
                new b(arrayList, this.b, this.c, this.a, str).i();
            }
        }
        if (bVar != null) {
            bVar.g("downloadComboResource");
        }
    }

    public final void f(Map<String, ModuleConfig> map) {
        h hVar;
        String url;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672543432")) {
            iSurgeon.surgeon$dispatch("-672543432", new Object[]{this, map});
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, ModuleConfig>> it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hVar = this.a;
            if (!zHasNext) {
                break;
            }
            ModuleConfig value = it.next().getValue();
            if (value != null && (url = value.getUrl()) != null && (!value.isCombo() || !com.aliexpress.adc.utils.h.f(url))) {
                if (!hVar.c(url)) {
                    arrayList.add(value);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String url2 = ((ModuleConfig) it2.next()).getUrl();
            if (url2 != null) {
                CopyOnWriteArrayList<hq.a> copyOnWriteArrayList = this.b;
                CopyOnWriteArrayList<hq.a> copyOnWriteArrayList2 = this.c;
                i.f(copyOnWriteArrayList, "errorTaskList");
                i.f(copyOnWriteArrayList2, "pendingTaskList");
                i.f(hVar, "resourceCache");
                hq.d dVar = new hq.d(url2, "adc-upr", hVar, copyOnWriteArrayList, copyOnWriteArrayList2);
                dVar.g = url2;
                dVar.i();
            }
        }
    }

    public final synchronized void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320370088")) {
            iSurgeon.surgeon$dispatch("-1320370088", new Object[]{this});
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (hq.a aVar : this.b) {
                i.e(aVar, "task");
                arrayList.add(aVar);
            }
            this.b.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((hq.a) it.next()).i();
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void h(@Nullable UprConfig uprConfig, @Nullable com.aliexpress.adc.utils.l.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908494850")) {
            iSurgeon.surgeon$dispatch("-1908494850", new Object[]{this, uprConfig, bVar});
            return;
        }
        if (uprConfig == null) {
            return;
        }
        if (bVar != null) {
            bVar.g("begin updateUprResourceCache");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1274444903")) {
            iSurgeon2.surgeon$dispatch("1274444903", new Object[]{this, uprConfig, bVar});
        } else {
            if (bVar != null) {
                bVar.g("start loadComboModule");
            }
            Map<String, ModuleConfig> moduleConfigs = uprConfig.getModuleConfigs();
            if (moduleConfigs != null) {
                e(moduleConfigs, "upr js modules", bVar);
                if (bVar != null) {
                    bVar.g("loadComboModule");
                }
                f(moduleConfigs);
                if (bVar != null) {
                    bVar.g("loadNoneComboModule");
                }
            }
        }
        if (bVar != null) {
            bVar.g("end processJSModules");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-584668887")) {
            iSurgeon3.surgeon$dispatch("-584668887", new Object[]{this, uprConfig});
        } else {
            Map<String, ModuleConfig> cssConfigs = uprConfig.getCssConfigs();
            if (cssConfigs != null) {
                e(cssConfigs, "upr css modules", null);
                f(cssConfigs);
            }
        }
        if (bVar != null) {
            bVar.g("end processCssModules");
        }
    }
}
