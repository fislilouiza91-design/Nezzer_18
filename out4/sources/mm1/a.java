package mm1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.Cancelable;
import java.io.Closeable;
import nm1.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T> implements e<T>, Cancelable, Closeable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Cancelable a;

    public void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877530600")) {
            iSurgeon.surgeon$dispatch("-877530600", new Object[]{this});
            return;
        }
        Cancelable cancelable = this.a;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633449344")) {
            iSurgeon.surgeon$dispatch("633449344", new Object[]{this});
        } else {
            cancel();
        }
    }

    public final void f(@NotNull Cancelable cancelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229051979")) {
            iSurgeon.surgeon$dispatch("229051979", new Object[]{this, cancelable});
        } else {
            this.a = cancelable;
        }
    }

    public final boolean isCanceled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292002925")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1292002925", new Object[]{this})).booleanValue();
        }
        Cancelable cancelable = this.a;
        if (cancelable != null) {
            return cancelable.isCanceled();
        }
        return false;
    }
}
