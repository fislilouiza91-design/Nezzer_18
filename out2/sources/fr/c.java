package fr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.router.process.dispatcher.RenderType;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nBottomProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomProcessor.kt\ncom/aliexpress/adc/router/process/dispatcher/BottomProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
public final class c extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // fr.b
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-65574361") ? (String) iSurgeon.surgeon$dispatch("-65574361", new Object[]{this}) : "bottomProcessor";
    }

    @Override // fr.b
    public final boolean b(@NotNull Uri uri) {
        Object obj;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286320801")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1286320801", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        List<String> listJ = AdcConfigManager.a.j("router_bottom_match", r.g(new String[]{"www.aliexpress.com/ssr", "www.aliexpress.com/gcp"}));
        String str = uri.getHost() + uri.getPath();
        List<String> list = listJ;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!w.u(str, (String) next, false));
        if (next == null) {
            for (Object obj2 : list) {
                String string = uri.toString();
                i.e(string, "uri.toString()");
                if (w.u(string, (String) obj2, false)) {
                    obj = obj2;
                    break;
                }
            }
            if (obj == null) {
                return false;
            }
        }
        return true;
    }

    @Override // fr.b
    @Nullable
    public final g d(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1542654715")) {
            return (g) iSurgeon.surgeon$dispatch("-1542654715", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        g gVar = new g(uri, true);
        gVar.f(RenderType.SSR);
        gVar.e();
        return gVar;
    }
}
