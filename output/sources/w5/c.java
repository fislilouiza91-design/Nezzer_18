package w5;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f71874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final WeakReference<View> f71875c;

    public c(int i12, long j12, @NonNull WeakReference<View> weakReference) {
        this.f71873a = i12;
        this.f71874b = j12;
        this.f71875c = weakReference;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "737746999") ? ((Long) iSurgeon.surgeon$dispatch("737746999", new Object[]{this})).longValue() : this.f71874b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "912870103") ? ((Integer) iSurgeon.surgeon$dispatch("912870103", new Object[]{this})).intValue() : this.f71873a;
    }

    @Nullable
    public final View c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833937519") ? (View) iSurgeon.surgeon$dispatch("-833937519", new Object[]{this}) : this.f71875c.get();
    }
}
