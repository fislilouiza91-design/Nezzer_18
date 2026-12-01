package com.aliexpress.android.home.base.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;
    public boolean b;
    public boolean c;

    @Nullable
    public String d = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String e = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String f = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String g = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String h = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public String i = InitSecurityBridge.BLANK_STRING;
    public boolean j;

    public final void a() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119237709")) {
            iSurgeon.surgeon$dispatch("119237709", new Object[]{this});
            return;
        }
        if (i.a(this.d, this.g) && this.h.equals(this.i) && this.c && this.b && this.a) {
            z = true;
        }
        this.j = z;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1222041447") ? ((Boolean) iSurgeon.surgeon$dispatch("-1222041447", new Object[]{this})).booleanValue() : this.j;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767998810")) {
            iSurgeon.surgeon$dispatch("-1767998810", new Object[]{this});
            return;
        }
        this.j = false;
        this.c = false;
        this.b = false;
        this.a = false;
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447260159")) {
            iSurgeon.surgeon$dispatch("1447260159", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a = z;
        }
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608956107")) {
            iSurgeon.surgeon$dispatch("608956107", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void f(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355742969")) {
            iSurgeon.surgeon$dispatch("1355742969", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457430738")) {
            iSurgeon.surgeon$dispatch("1457430738", new Object[]{this, str});
        } else {
            this.g = str;
        }
    }

    public final void h(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041459308")) {
            iSurgeon.surgeon$dispatch("2041459308", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void i(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913856814")) {
            iSurgeon.surgeon$dispatch("-913856814", new Object[]{this, str});
        } else {
            this.i = str;
        }
    }

    public final void j(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067776097")) {
            iSurgeon.surgeon$dispatch("2067776097", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }

    public final void k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376346299")) {
            iSurgeon.surgeon$dispatch("-1376346299", new Object[]{this, str});
        } else {
            this.e = str;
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
            this.f = str;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953874711")) {
            return (String) iSurgeon.surgeon$dispatch("953874711", new Object[]{this});
        }
        return "mockCountry = " + ((Object) this.d) + ", requestCountry = " + ((Object) this.g) + ", requestPageId = " + ((Object) this.h) + ", responsePageId = " + ((Object) this.i) + "， previewTime = " + ((Object) this.f) + ", language = " + ((Object) this.e) + ", isGABRequestSuccess = " + this.c + ", isGopWhiteListSuccess = " + this.b + ", isAtmosphereWhiteListSuccess = " + this.a;
    }
}
