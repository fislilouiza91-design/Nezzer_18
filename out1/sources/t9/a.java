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
    public final ConcurrentHashMap<String, Long> f16102a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, Object> f16103b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16104c;

    public a() {
        new ConcurrentHashMap();
    }

    public final void a(@NotNull Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-55610229")) {
            iSurgeon.surgeon$dispatch("-55610229", new Object[]{this, str, obj});
        } else {
            this.f16103b.put(str, obj);
        }
    }

    public final void b(@Nullable Long l10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307647496")) {
            iSurgeon.surgeon$dispatch("1307647496", new Object[]{this, l10});
        } else {
            this.f16102a.put("finish_render", Long.valueOf(l10.longValue()));
        }
    }

    public final void c(@Nullable Long l10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291578945")) {
            iSurgeon.surgeon$dispatch("-1291578945", new Object[]{this, l10});
        } else {
            if (this.f16104c) {
                return;
            }
            this.f16104c = true;
            this.f16102a.put("start_render", Long.valueOf(l10.longValue()));
        }
    }
}
