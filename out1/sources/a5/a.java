package a5;

import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f23a;

    public a(@NotNull x4.c cVar, @NotNull AHERuntimeContext aHERuntimeContext) {
        i.f(cVar, "snapshotInterface");
        this.f23a = new d(cVar, aHERuntimeContext);
    }

    @Override // a5.g
    public final void a(@Nullable String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393936879")) {
            iSurgeon.surgeon$dispatch("-1393936879", new Object[]{this, str, Boolean.valueOf(z10)});
        } else {
            this.f23a.i(str, z10);
        }
    }

    @Override // a5.g
    public final void b(long j10, long j11, @NotNull View view, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338843361")) {
            iSurgeon.surgeon$dispatch("338843361", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11), view, jSONObject});
        } else {
            this.f23a.h(j10, j11, view, jSONObject);
        }
    }

    @Override // a5.g
    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790509134")) {
            iSurgeon.surgeon$dispatch("790509134", new Object[]{this, str});
        } else {
            i.f(str, "key");
            this.f23a.g(str);
        }
    }
}
