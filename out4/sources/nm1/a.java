package nm1;

import androidx.annotation.CallSuper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import lm1.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T> extends mm1.a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<h> b;

    @Override // mm1.a
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026271101")) {
            iSurgeon.surgeon$dispatch("-1026271101", new Object[]{this});
        } else {
            super.cancel();
            i();
        }
    }

    @Override // mm1.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865200715")) {
            iSurgeon.surgeon$dispatch("-1865200715", new Object[]{this});
        } else {
            super.close();
        }
    }

    @NotNull
    public final void h(@NotNull h hVar) {
        h hVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764320594")) {
            return;
        }
        WeakReference<h> weakReference = this.b;
        if (weakReference != null && (hVar2 = weakReference.get()) != null) {
            hVar2.b(this);
        }
        hVar.a(this);
        this.b = new WeakReference<>(hVar);
        new WeakReference(this);
    }

    public final void i() {
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127238976")) {
            iSurgeon.surgeon$dispatch("2127238976", new Object[]{this});
            return;
        }
        WeakReference<h> weakReference = this.b;
        if (weakReference != null && (hVar = weakReference.get()) != null) {
            hVar.b(this);
        }
        this.b = null;
    }

    @Override // nm1.e
    @CallSuper
    public void onError(@Nullable String str, @Nullable String str2, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785221740")) {
            iSurgeon.surgeon$dispatch("-785221740", new Object[]{this, str, str2, obj});
        } else {
            i();
        }
    }

    @Override // nm1.e
    @CallSuper
    public void onSuccess(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181914789")) {
            iSurgeon.surgeon$dispatch("181914789", new Object[]{this, t});
        } else {
            i();
        }
    }
}
