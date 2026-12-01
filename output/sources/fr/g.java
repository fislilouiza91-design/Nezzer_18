package fr;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.router.process.dispatcher.RenderType;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Uri f52972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public RenderType f52973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f52974d;

    public g(@Nullable Uri uri, boolean z12) {
        this.f52971a = z12;
        this.f52972b = uri;
    }

    @Nullable
    public final Uri a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "682308192") ? (Uri) iSurgeon.surgeon$dispatch("682308192", new Object[]{this}) : this.f52972b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "19867130") ? ((Boolean) iSurgeon.surgeon$dispatch("19867130", new Object[]{this})).booleanValue() : this.f52971a;
    }

    @Nullable
    public final RenderType c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218320014") ? (RenderType) iSurgeon.surgeon$dispatch("218320014", new Object[]{this}) : this.f52973c;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-903234749") ? ((Boolean) iSurgeon.surgeon$dispatch("-903234749", new Object[]{this})).booleanValue() : this.f52974d;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522942805")) {
            iSurgeon.surgeon$dispatch("-1522942805", new Object[]{this, Boolean.TRUE});
        } else {
            this.f52974d = true;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "951838287")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("951838287", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f52971a == gVar.f52971a && i.a(this.f52972b, gVar.f52972b);
    }

    public final void f(@Nullable RenderType renderType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837598512")) {
            iSurgeon.surgeon$dispatch("1837598512", new Object[]{this, renderType});
        } else {
            this.f52973c = renderType;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1239132154")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1239132154", new Object[]{this})).intValue();
        }
        boolean z12 = this.f52971a;
        int i12 = (z12 ? 1 : z12) * 31;
        Uri uri = this.f52972b;
        return i12 + (uri != null ? uri.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553892030")) {
            return (String) iSurgeon.surgeon$dispatch("553892030", new Object[]{this});
        }
        return "RenderProcessResult(processed=" + this.f52971a + ", processUri=" + this.f52972b + ')';
    }
}
