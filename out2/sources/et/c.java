package et;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final ArrayList b;

    static {
        new LinkedHashMap();
        b = new ArrayList();
    }

    @NotNull
    public final List<b.a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-412653365") ? (List) iSurgeon.surgeon$dispatch("-412653365", new Object[]{this}) : b;
    }

    @Nullable
    public final Integer b(@NotNull Class<?> cls) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308051979")) {
            return (Integer) iSurgeon.surgeon$dispatch("1308051979", new Object[]{this, cls});
        }
        Iterator it = b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!i.a(((b.a) next).a(), cls));
        b.a aVar = (b.a) next;
        if (aVar == null) {
            return null;
        }
        return Integer.valueOf(aVar.b());
    }

    @Nullable
    public final Integer c(@NotNull String str) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085748330")) {
            return (Integer) iSurgeon.surgeon$dispatch("2085748330", new Object[]{this, str});
        }
        Iterator it = b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!i.a(((b.a) next).c(), str));
        b.a aVar = (b.a) next;
        if (aVar == null) {
            return null;
        }
        return Integer.valueOf(aVar.b());
    }
}
