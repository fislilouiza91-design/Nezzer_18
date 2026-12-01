package ir;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.AdcAdapter;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static AEApp c;
    public static AdcAdapter d;

    @JvmStatic
    @NotNull
    public static final AdcAdapter a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888338225")) {
            return (AdcAdapter) iSurgeon.surgeon$dispatch("888338225", new Object[0]);
        }
        if (!b.get()) {
            throw new IllegalStateException("AdcSdk not initialized");
        }
        AdcAdapter adcAdapter = d;
        if (adcAdapter != null) {
            return adcAdapter;
        }
        i.o("adapter");
        throw null;
    }

    @JvmStatic
    @NotNull
    public static final Context b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685834200")) {
            return (Context) iSurgeon.surgeon$dispatch("685834200", new Object[0]);
        }
        if (!b.get()) {
            throw new IllegalStateException("AdcSdk not initialized");
        }
        BaseInitApplication baseInitApplication = c;
        if (baseInitApplication != null) {
            return baseInitApplication;
        }
        i.o("context");
        throw null;
    }

    @JvmStatic
    public static final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1204205589") ? ((Boolean) iSurgeon.surgeon$dispatch("-1204205589", new Object[0])).booleanValue() : b.get();
    }

    public final void c(@NotNull AEApp aEApp, @NotNull AdcAdapter adcAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843936")) {
            iSurgeon.surgeon$dispatch("-843936", new Object[]{this, aEApp, adcAdapter});
            return;
        }
        i.f(aEApp, "context");
        i.f(adcAdapter, "adapter");
        if (b.compareAndSet(false, true)) {
            c = aEApp;
            d = adcAdapter;
        }
    }
}
