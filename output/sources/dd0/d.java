package dd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f51211a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f51212b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f51213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f51214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public StackTraceElement[] f51215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public LooperMonitor.SamplerType f51216f;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "83390273") ? (String) iSurgeon.surgeon$dispatch("83390273", new Object[]{this}) : this.f51214d;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "535250965") ? ((Long) iSurgeon.surgeon$dispatch("535250965", new Object[]{this})).longValue() : this.f51212b;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "761815955") ? (Map) iSurgeon.surgeon$dispatch("761815955", new Object[]{this}) : this.f51211a;
    }

    @Nullable
    public final LooperMonitor.SamplerType d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-116862044") ? (LooperMonitor.SamplerType) iSurgeon.surgeon$dispatch("-116862044", new Object[]{this}) : this.f51216f;
    }

    @Nullable
    public final StackTraceElement[] e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "59162342") ? (StackTraceElement[]) iSurgeon.surgeon$dispatch("59162342", new Object[]{this}) : this.f51215e;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "153558972") ? ((Boolean) iSurgeon.surgeon$dispatch("153558972", new Object[]{this})).booleanValue() : this.f51213c;
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716434773")) {
            iSurgeon.surgeon$dispatch("716434773", new Object[]{this, str});
        } else {
            this.f51214d = str;
        }
    }

    public final void h(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675638321")) {
            iSurgeon.surgeon$dispatch("-675638321", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f51212b = j12;
        }
    }

    public final void i(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138947931")) {
            iSurgeon.surgeon$dispatch("2138947931", new Object[]{this, map});
        } else {
            if (map == null) {
                return;
            }
            this.f51211a.putAll(map);
        }
    }

    public final void j(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "592190872")) {
            iSurgeon.surgeon$dispatch("592190872", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f51213c = z12;
        }
    }

    public final void k(@Nullable LooperMonitor.SamplerType samplerType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898863886")) {
            iSurgeon.surgeon$dispatch("898863886", new Object[]{this, samplerType});
        } else {
            this.f51216f = samplerType;
        }
    }

    public final void l(@Nullable StackTraceElement[] stackTraceElementArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783558138")) {
            iSurgeon.surgeon$dispatch("-1783558138", new Object[]{this, stackTraceElementArr});
        } else {
            this.f51215e = stackTraceElementArr;
        }
    }
}
