package h4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f13648a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b<String, Object> f13649b;

    static {
        b<String, Object> bVar = new b<>();
        bVar.f13650a = new ConcurrentHashMap<>();
        bVar.f13651b = new ConcurrentLinkedDeque<>();
        bVar.f13652c = new ReentrantReadWriteLock();
        bVar.f13653d = 100;
        f13649b = bVar;
    }

    @Nullable
    public final Object a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242761808")) {
            return iSurgeon.surgeon$dispatch("242761808", new Object[]{this, str});
        }
        i.f(str, "key");
        return f13649b.a(str);
    }

    public final void b(@NotNull Integer num, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980139355")) {
            iSurgeon.surgeon$dispatch("-1980139355", new Object[]{this, str, num});
        } else {
            i.f(str, "key");
            f13649b.b(num, str);
        }
    }
}
