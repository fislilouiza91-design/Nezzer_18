package com.aliexpress.android.home.base.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f20790d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f20791e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f20792f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f20793g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f20794h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f20795i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20796j;

    public final void a() {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119237709")) {
            iSurgeon.surgeon$dispatch("119237709", new Object[]{this});
            return;
        }
        if (i.a(this.f20790d, this.f20793g) && this.f20794h.equals(this.f20795i) && this.f20789c && this.f20788b && this.f20787a) {
            z12 = true;
        }
        this.f20796j = z12;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1222041447") ? ((Boolean) iSurgeon.surgeon$dispatch("-1222041447", new Object[]{this})).booleanValue() : this.f20796j;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767998810")) {
            iSurgeon.surgeon$dispatch("-1767998810", new Object[]{this});
            return;
        }
        this.f20796j = false;
        this.f20789c = false;
        this.f20788b = false;
        this.f20787a = false;
    }

    public final void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447260159")) {
            iSurgeon.surgeon$dispatch("1447260159", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20787a = z12;
        }
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608956107")) {
            iSurgeon.surgeon$dispatch("608956107", new Object[]{this, str});
        } else {
            this.f20790d = str;
        }
    }

    public final void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355742969")) {
            iSurgeon.surgeon$dispatch("1355742969", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20789c = z12;
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457430738")) {
            iSurgeon.surgeon$dispatch("1457430738", new Object[]{this, str});
        } else {
            this.f20793g = str;
        }
    }

    public final void h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041459308")) {
            iSurgeon.surgeon$dispatch("2041459308", new Object[]{this, str});
        } else {
            this.f20794h = str;
        }
    }

    public final void i(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913856814")) {
            iSurgeon.surgeon$dispatch("-913856814", new Object[]{this, str});
        } else {
            this.f20795i = str;
        }
    }

    public final void j(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067776097")) {
            iSurgeon.surgeon$dispatch("2067776097", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20788b = z12;
        }
    }

    public final void k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376346299")) {
            iSurgeon.surgeon$dispatch("-1376346299", new Object[]{this, str});
        } else {
            this.f20791e = str;
        }
    }

    public final void l(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052935108")) {
            iSurgeon.surgeon$dispatch("-2052935108", new Object[]{this, str});
        }
    }

    public final void m(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971546100")) {
            iSurgeon.surgeon$dispatch("-1971546100", new Object[]{this, str});
        } else {
            this.f20792f = str;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953874711")) {
            return (String) iSurgeon.surgeon$dispatch("953874711", new Object[]{this});
        }
        return "mockCountry = " + ((Object) this.f20790d) + ", requestCountry = " + ((Object) this.f20793g) + ", requestPageId = " + ((Object) this.f20794h) + ", responsePageId = " + ((Object) this.f20795i) + "， previewTime = " + ((Object) this.f20792f) + ", language = " + ((Object) this.f20791e) + ", isGABRequestSuccess = " + this.f20789c + ", isGopWhiteListSuccess = " + this.f20788b + ", isAtmosphereWhiteListSuccess = " + this.f20787a;
    }
}
