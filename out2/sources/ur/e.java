package ur;

import android.net.Uri;
import android.text.TextUtils;
import anet.channel.strategy.s;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.i;
import com.aliexpress.app.init.tasks.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreLinkManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreLinkManager.kt\ncom/aliexpress/adc/ssr/net/PreLinkManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1855#2,2:133\n1855#2,2:135\n*S KotlinDebug\n*F\n+ 1 PreLinkManager.kt\ncom/aliexpress/adc/ssr/net/PreLinkManager\n*L\n84#1:133,2\n103#1:135,2\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    @NotNull
    public static List<String> b = r.g(new String[]{"https://www.aliexpress.com/ssr", "https://www.aliexpress.com/gcp"});

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static void a() {
        String path;
        List listI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170703439")) {
            iSurgeon.surgeon$dispatch("-170703439", new Object[0]);
            return;
        }
        try {
            Result.constructor-impl(Integer.valueOf(i.k(com.aidc.immortal.a.a)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        e eVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "444451828")) {
            iSurgeon2.surgeon$dispatch("444451828", new Object[]{eVar});
            return;
        }
        try {
            for (String str : b) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-243585400")) {
                    listI = (List) iSurgeon3.surgeon$dispatch("-243585400", new Object[]{eVar, str});
                } else {
                    Uri uri = Uri.parse(str);
                    String host = uri.getHost();
                    listI = (host == null || (path = uri.getPath()) == null) ? EmptyList.INSTANCE : r.i(new String[]{host, path});
                }
                if (!listI.isEmpty() && listI.size() == 2 && !TextUtils.isEmpty((CharSequence) listI.get(1)) && !TextUtils.isEmpty((CharSequence) listI.get(0))) {
                    com.aliexpress.adc.utils.d.z("preOptimizeNetwork: " + ((String) listI.get(0)) + " : " + ((String) listI.get(1)));
                    s.c().h((String) listI.get(0), (String) listI.get(1));
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final List<String> b() {
        String path;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993873632")) {
            return (List) iSurgeon.surgeon$dispatch("-1993873632", new Object[]{this});
        }
        if (b.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = b.iterator();
        while (it.hasNext()) {
            try {
                Uri uri = Uri.parse((String) it.next());
                String host = uri.getHost();
                if (host != null && (path = uri.getPath()) != null) {
                    arrayList.add(host + path);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return arrayList;
    }

    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258117780")) {
            iSurgeon.surgeon$dispatch("1258117780", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (c.compareAndSet(false, true)) {
            b = AdcConfigManager.a.j("preLinkHostList_str", b);
            try {
                List<String> listB = a.b();
                if (!listB.isEmpty()) {
                    com.aliexpress.adc.utils.d.c("SsrStreaming", "setInitHosts:" + y.N(listB, ",", (String) null, (String) null, (kv1.l) null, 62));
                    r3.g.k(listB);
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            o oVar = new o(1);
            if (z) {
                TaskUtil.f(oVar, "initNetStrategy");
            } else {
                TaskUtil.a.g(oVar, "initNetStrategy");
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226318962")) {
            iSurgeon.surgeon$dispatch("-1226318962", new Object[]{this});
        } else {
            c(false);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074699164")) {
            iSurgeon.surgeon$dispatch("1074699164", new Object[]{this});
        } else {
            c(true);
        }
    }
}
