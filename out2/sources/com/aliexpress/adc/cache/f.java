package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final h b = new h("adcNetCache", 52428800);

    public static void d(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185518148")) {
            iSurgeon.surgeon$dispatch("-1185518148", new Object[]{str, bArr});
        } else {
            kotlin.jvm.internal.i.f(str, "$url");
            b.g(str, bArr);
        }
    }

    @Override // com.aliexpress.adc.cache.c
    @Nullable
    public final byte[] a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376110321")) {
            return (byte[]) iSurgeon.surgeon$dispatch("376110321", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (g()) {
            return b.a(str);
        }
        return null;
    }

    @Override // com.aliexpress.adc.cache.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786721070")) {
            iSurgeon.surgeon$dispatch("1786721070", new Object[]{this});
        } else {
            b.b();
        }
    }

    @Override // com.aliexpress.adc.cache.c
    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910393199")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("910393199", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (g()) {
            return b.c(str);
        }
        return false;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974767439")) {
            iSurgeon.surgeon$dispatch("1974767439", new Object[]{this});
        }
    }

    public final boolean f(@NotNull String str, @Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377520606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1377520606", new Object[]{this, str, bArr})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (!g()) {
            return false;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2097561881")) {
            iSurgeon2.surgeon$dispatch("2097561881", new Object[]{this, str, bArr});
        } else {
            j.a.c(new androidx.profileinstaller.h(str, bArr, 2));
        }
        return true;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1497627899") ? ((Boolean) iSurgeon.surgeon$dispatch("1497627899", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_net_cache", true);
    }
}
