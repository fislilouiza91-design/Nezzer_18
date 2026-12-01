package o40;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();
    public static final boolean b = Log.isLoggable("HomeFlowLog", 2);
    public static final boolean c = Log.isLoggable("storeHomeFlowLog", 2);

    @NotNull
    public static final ArrayList<String> d = new ArrayList<>();

    @NotNull
    public final ArrayList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2073086986") ? (ArrayList) iSurgeon.surgeon$dispatch("-2073086986", new Object[]{this}) : d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730387530")) {
            return (String) iSurgeon.surgeon$dispatch("-1730387530", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n");
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "string.toString()");
        return string;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-878954370") ? ((Boolean) iSurgeon.surgeon$dispatch("-878954370", new Object[]{this})).booleanValue() : b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1784034712") ? ((Boolean) iSurgeon.surgeon$dispatch("1784034712", new Object[]{this})).booleanValue() : c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(@NotNull String str, @NotNull kv1.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115387886")) {
            iSurgeon.surgeon$dispatch("2115387886", new Object[]{this, str, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "tag");
        if (c()) {
            StringBuilder sbB = v.b(str, ": ");
            sbB.append((String) aVar.invoke());
            System.out.println((Object) sbB.toString());
            if (d()) {
                a().add(aVar.invoke());
            }
        }
    }
}
