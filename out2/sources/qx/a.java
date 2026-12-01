package qx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import ky.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final sx.a b = new sx.a();

    public final void a(@Nullable String str, @NotNull String str2, @NotNull String str3, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699475785")) {
            iSurgeon.surgeon$dispatch("-699475785", new Object[]{this, str, str2, str3, map});
            return;
        }
        i.f(str2, "code");
        i.f(str3, "message");
        try {
            if (b.a.b()) {
                b.a(null);
            }
            sx.a aVar = b;
            if (aVar.d(str)) {
                HashMap<String, String> mapC = aVar.c(str2, str3, map);
                i.c(str);
                ke.i.t(str, "AESearchExceptionEvent", mapC);
            }
        } catch (Throwable unused) {
        }
    }

    public final void c(@Nullable String str, @NotNull rx.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408893611")) {
            iSurgeon.surgeon$dispatch("-1408893611", new Object[]{this, str, aVar});
        } else {
            i.f(aVar, "event");
            a(str, aVar.a(), aVar.c(), aVar.b());
        }
    }

    public final void d(@Nullable String str, @NotNull List<rx.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688297966")) {
            iSurgeon.surgeon$dispatch("-688297966", new Object[]{this, str, list});
            return;
        }
        i.f(list, "events");
        Iterator<rx.a> it = list.iterator();
        while (it.hasNext()) {
            c(str, it.next());
        }
    }
}
