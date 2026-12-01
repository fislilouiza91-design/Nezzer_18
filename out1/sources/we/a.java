package we;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.request.SingleRequest;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import qe.e;
import rf1.i;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T extends qe.e<Z>, Z> extends com.bumptech.glide.request.e<Z> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final T f16764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f16767l;

    public a(T t7, b bVar) {
        super(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f16765j = Integer.MIN_VALUE;
        this.f16766k = Integer.MIN_VALUE;
        this.f16764i = t7;
        this.f16767l = bVar;
    }

    public final void c(SingleRequest singleRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194978349")) {
            iSurgeon.surgeon$dispatch("-194978349", new Object[]{this, singleRequest});
            return;
        }
        int i10 = this.f16765j;
        int i11 = this.f16766k;
        if (!m.i(i10, i11)) {
            throw new IllegalArgumentException(j.d(i10, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i11, " and height: ", ", either provide dimensions in the constructor or call override()"));
        }
        singleRequest.b(i10, i11);
    }

    public final boolean cancel(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959468059")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1959468059", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        return false;
    }

    public final void d(Z z10, sf1.f<? super Z> fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466709566")) {
            iSurgeon.surgeon$dispatch("-466709566", new Object[]{this, z10, fVar});
            return;
        }
        T t7 = this.f16764i;
        if (t7 != null) {
            t7.c(z10);
            this.f16767l.f16782m.remove(Integer.valueOf(t7.hashCode()));
        }
    }

    public final void e(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928426475")) {
            iSurgeon.surgeon$dispatch("-1928426475", new Object[]{this, iVar});
        }
    }

    public final void f(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218850725")) {
            iSurgeon.surgeon$dispatch("218850725", new Object[]{this, drawable});
        }
    }

    @Nullable
    public final com.bumptech.glide.request.d g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501400287")) {
            return (com.bumptech.glide.request.d) iSurgeon.surgeon$dispatch("-1501400287", new Object[]{this});
        }
        return null;
    }

    public final Z get() throws ExecutionException, InterruptedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1263589045")) {
            return (Z) iSurgeon.surgeon$dispatch("-1263589045", new Object[]{this});
        }
        return null;
    }

    public final void h(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679513626")) {
            iSurgeon.surgeon$dispatch("1679513626", new Object[]{this, drawable});
        }
    }

    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1279694209")) {
            iSurgeon.surgeon$dispatch("-1279694209", new Object[]{this, dVar});
        }
    }

    public final boolean isCancelled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150426938")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1150426938", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isDone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389361979")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-389361979", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void j(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195508335")) {
            iSurgeon.surgeon$dispatch("1195508335", new Object[]{this, drawable});
            return;
        }
        T t7 = this.f16764i;
        if (t7 != null) {
            t7.a();
            this.f16767l.f16782m.remove(Integer.valueOf(t7.hashCode()));
        }
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1728914146")) {
            iSurgeon.surgeon$dispatch("1728914146", new Object[]{this});
            return;
        }
        T t7 = this.f16764i;
        if (t7 != null) {
            this.f16767l.f16782m.remove(Integer.valueOf(t7.hashCode()));
        }
    }

    public final Z get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613515561")) {
            return (Z) iSurgeon.surgeon$dispatch("-613515561", new Object[]{this, Long.valueOf(j10), timeUnit});
        }
        return null;
    }
}
