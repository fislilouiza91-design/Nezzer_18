package t9;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, Long> f69025a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, Object> f69026b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f69027c;

    public a() {
        new ConcurrentHashMap();
    }

    public final void a(@NotNull Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55610229")) {
            iSurgeon.surgeon$dispatch("-55610229", new Object[]{this, str, obj});
        } else {
            this.f69026b.put(str, obj);
        }
    }

    public final void b(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307647496")) {
            iSurgeon.surgeon$dispatch("1307647496", new Object[]{this, l12});
        } else {
            this.f69025a.put("finish_render", Long.valueOf(l12.longValue()));
        }
    }

    public final void c(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291578945")) {
            iSurgeon.surgeon$dispatch("-1291578945", new Object[]{this, l12});
        } else {
            if (this.f69027c) {
                return;
            }
            this.f69027c = true;
            this.f69025a.put("start_render", Long.valueOf(l12.longValue()));
        }
    }
}
