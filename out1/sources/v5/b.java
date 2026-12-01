package v5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.videoc.AHEVideoControlConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import w5.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f16583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHEVideoControlConfig<c> f16584b;

    public b() {
        throw null;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204420523")) {
            iSurgeon.surgeon$dispatch("1204420523", new Object[]{this});
            return;
        }
        a aVar = this.f16583a;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624789344")) {
            iSurgeon.surgeon$dispatch("624789344", new Object[]{this});
        } else {
            if (this.f16583a != null) {
                return;
            }
            AHEVideoControlConfig<c> aHEVideoControlConfigH = this.f16584b;
            if (aHEVideoControlConfigH == null) {
                aHEVideoControlConfigH = AHEVideoControlConfig.h();
            }
            this.f16583a = new a(aHEVideoControlConfigH);
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098966106")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1098966106", new Object[]{this})).booleanValue();
        }
        return this.f16583a != null;
    }

    public final void d(@NonNull RecyclerView recyclerView, @NonNull AHEVideoControlConfig<c> aHEVideoControlConfig, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772234116")) {
            iSurgeon.surgeon$dispatch("-772234116", new Object[]{this, recyclerView, aHEVideoControlConfig, str});
            return;
        }
        a aVar = this.f16583a;
        if (aVar == null) {
            return;
        }
        aVar.b(recyclerView, aHEVideoControlConfig, str);
    }

    public final void e(@NonNull RecyclerView recyclerView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508693790")) {
            iSurgeon.surgeon$dispatch("1508693790", new Object[]{this, recyclerView, str});
            return;
        }
        a aVar = this.f16583a;
        if (aVar == null) {
            return;
        }
        aVar.c(recyclerView, str);
    }
}
