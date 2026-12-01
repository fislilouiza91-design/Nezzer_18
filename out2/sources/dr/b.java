package dr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.monitor.i;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nADCRouterChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ADCRouterChain.kt\ncom/aliexpress/adc/router/ADCRouterChain\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1855#2,2:62\n*S KotlinDebug\n*F\n+ 1 ADCRouterChain.kt\ncom/aliexpress/adc/router/ADCRouterChain\n*L\n35#1:62,2\n*E\n"})
public abstract class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    public final void a(@NotNull er.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057582918")) {
            iSurgeon.surgeon$dispatch("-2057582918", new Object[]{this, dVar});
            return;
        }
        ArrayList arrayList = this.a;
        if (arrayList.contains(dVar)) {
            return;
        }
        arrayList.add(dVar);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376027219")) {
            iSurgeon.surgeon$dispatch("-1376027219", new Object[]{this, str, str2});
        } else {
            d.a.b(this, str, str2);
        }
    }

    @NotNull
    public final f c(@NotNull g gVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589229712")) {
            return (f) iSurgeon.surgeon$dispatch("1589229712", new Object[]{this, gVar});
        }
        f fVar = new f(gVar);
        for (er.d dVar : this.a) {
            try {
                dVar.d(gVar, fVar);
                if (fVar.b()) {
                    b("perf", '[' + dVar.b() + "] hit prePreRendered webview");
                    break;
                }
                if (fVar.c()) {
                    b("perf", '[' + dVar.b() + "] execute");
                } else {
                    b("perf", '[' + dVar.b() + "] not execute");
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                String str = dVar.b() + " + " + th2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-838267308")) {
                    iSurgeon2.surgeon$dispatch("-838267308", new Object[]{this, "ADCRouterChain", str});
                } else {
                    d.a.a(this, "ADCRouterChain", str);
                }
                i.a.b("ADCRouterChain_" + dVar.b(), th2);
            }
        }
        return fVar;
    }
}
