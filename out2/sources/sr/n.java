package sr;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ssr.chunk.FirstChunkStorage;
import com.aliexpress.adc.utils.TaskUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final n a = new n();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static anetwork.channel.aidl.adapter.b a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360882628")) {
            return (anetwork.channel.aidl.adapter.b) iSurgeon.surgeon$dispatch("1360882628", new Object[]{context});
        }
        kotlin.jvm.internal.i.e(context, "context");
        return new ur.a(context, 1);
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126948029")) {
            iSurgeon.surgeon$dispatch("2126948029", new Object[0]);
        } else {
            com.aliexpress.adc.ssr.chunk.d.a.b();
            FirstChunkStorage.c.a();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26893019")) {
            iSurgeon.surgeon$dispatch("26893019", new Object[]{this});
        } else if (b.compareAndSet(false, true)) {
            k0.c.d().e(new d(), new c(), new a(), new tr.e());
            h0.a.b(new m());
            ur.e.a.d();
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105952885")) {
            iSurgeon.surgeon$dispatch("105952885", new Object[]{this});
        } else if (c.compareAndSet(false, true)) {
            ur.e.a.e();
            TaskUtil.a.g(new com.aliexpress.android.aeaicart.usecase.m(2), "chunkCache_init");
        }
    }
}
