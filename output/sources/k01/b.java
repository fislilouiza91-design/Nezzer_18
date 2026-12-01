package k01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements ke0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f57405a;

    @Override // ke0.a
    @Nullable
    public final <T> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006147937")) {
            return (T) iSurgeon.surgeon$dispatch("2006147937", new Object[]{this, a.class});
        }
        Object obj = this.f57405a.get(a.class);
        if (obj != null) {
            return (T) a.class.cast(obj);
        }
        return null;
    }

    public final <T> void c(@NotNull Class<T> cls, @NotNull T service) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560312716")) {
            iSurgeon.surgeon$dispatch("560312716", new Object[]{this, a.class, service});
        } else {
            i.f(service, "service");
            this.f57405a.put(a.class, service);
        }
    }
}
