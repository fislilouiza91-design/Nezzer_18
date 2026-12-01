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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f51521a = new ArrayList();

    public final void a(@NotNull er.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057582918")) {
            iSurgeon.surgeon$dispatch("-2057582918", new Object[]{this, dVar});
            return;
        }
        ArrayList arrayList = this.f51521a;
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
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589229712")) {
            return (f) iSurgeon.surgeon$dispatch("1589229712", new Object[]{this, gVar});
        }
        f fVar = new f(gVar);
        for (er.d dVar : this.f51521a) {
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
                objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
            }
            Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
            if (thM200exceptionOrNullimpl != null) {
                String str = dVar.b() + " + " + thM200exceptionOrNullimpl;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-838267308")) {
                    iSurgeon2.surgeon$dispatch("-838267308", new Object[]{this, "ADCRouterChain", str});
                } else {
                    d.a.a(this, "ADCRouterChain", str);
                }
                i.f15610a.b("ADCRouterChain_" + dVar.b(), thM200exceptionOrNullimpl);
            }
        }
        return fVar;
    }
}
