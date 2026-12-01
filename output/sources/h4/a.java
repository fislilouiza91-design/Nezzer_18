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
    public static final a f54366a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b<String, Object> f54367b;

    static {
        b<String, Object> bVar = new b<>();
        bVar.f54368a = new ConcurrentHashMap<>();
        bVar.f54369b = new ConcurrentLinkedDeque<>();
        bVar.f54370c = new ReentrantReadWriteLock();
        bVar.f54371d = 100;
        f54367b = bVar;
    }

    @Nullable
    public final Object a(@NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242761808")) {
            return iSurgeon.surgeon$dispatch("242761808", new Object[]{this, key});
        }
        i.f(key, "key");
        return f54367b.a(key);
    }

    public final void b(@NotNull Integer num, @NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980139355")) {
            iSurgeon.surgeon$dispatch("-1980139355", new Object[]{this, key, num});
        } else {
            i.f(key, "key");
            f54367b.b(num, key);
        }
    }
}
