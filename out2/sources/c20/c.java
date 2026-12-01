package c20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.util.pool.TaskState;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @NotNull
    public final b b;

    public c(@NotNull a aVar, @NotNull b bVar) {
        i.f(bVar, "pool");
        this.a = aVar;
        this.b = bVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642413034")) {
            ((Boolean) iSurgeon.surgeon$dispatch("642413034", new Object[]{this})).getClass();
        } else {
            this.b.c(this.a);
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412827783")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1412827783", new Object[]{this})).booleanValue();
        }
        return this.a.i().get() == TaskState.CANCELLED;
    }
}
