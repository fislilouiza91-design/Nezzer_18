package fr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.router.process.dispatcher.RenderType;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public Uri a;

    @NotNull
    public Uri b;

    @Nullable
    public RenderType c;
    public boolean d;

    @NotNull
    public final Uri a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1363097022") ? (Uri) iSurgeon.surgeon$dispatch("1363097022", new Object[]{this}) : this.b;
    }

    @Nullable
    public final RenderType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-856757243") ? (RenderType) iSurgeon.surgeon$dispatch("-856757243", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Uri c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1220781304") ? (Uri) iSurgeon.surgeon$dispatch("1220781304", new Object[]{this}) : this.a;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-883610694") ? ((Boolean) iSurgeon.surgeon$dispatch("-883610694", new Object[]{this})).booleanValue() : this.d;
    }

    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155904866")) {
            iSurgeon.surgeon$dispatch("155904866", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void f(@Nullable RenderType renderType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425025383")) {
            iSurgeon.surgeon$dispatch("-1425025383", new Object[]{this, renderType});
        } else {
            this.c = renderType;
        }
    }

    public final void g(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516888346")) {
            iSurgeon.surgeon$dispatch("516888346", new Object[]{this, uri});
        } else {
            i.f(uri, "<set-?>");
            this.a = uri;
        }
    }
}
