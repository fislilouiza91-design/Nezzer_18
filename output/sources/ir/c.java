package ir;

import android.annotation.SuppressLint;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sdk.AdcAdapter;
import com.aliexpress.app.AEApp;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SuppressLint({"StaticFieldLeak"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f56531a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f56532b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static AEApp f56533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static AdcAdapter f56534d;

    @JvmStatic
    @NotNull
    public static final AdcAdapter a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888338225")) {
            return (AdcAdapter) iSurgeon.surgeon$dispatch("888338225", new Object[0]);
        }
        if (!f56532b.get()) {
            throw new IllegalStateException("AdcSdk not initialized");
        }
        AdcAdapter adcAdapter = f56534d;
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
        if (!f56532b.get()) {
            throw new IllegalStateException("AdcSdk not initialized");
        }
        AEApp aEApp = f56533c;
        if (aEApp != null) {
            return aEApp;
        }
        i.o("context");
        throw null;
    }

    @JvmStatic
    public static final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1204205589") ? ((Boolean) iSurgeon.surgeon$dispatch("-1204205589", new Object[0])).booleanValue() : f56532b.get();
    }

    public final void c(@NotNull AEApp context, @NotNull AdcAdapter adapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843936")) {
            iSurgeon.surgeon$dispatch("-843936", new Object[]{this, context, adapter});
            return;
        }
        i.f(context, "context");
        i.f(adapter, "adapter");
        if (f56532b.compareAndSet(false, true)) {
            f56533c = context;
            f56534d = adapter;
        }
    }
}
