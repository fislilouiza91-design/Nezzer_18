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

    @NotNull
    public final HashMap<String, String> a = new HashMap<>();
    public long b = -1;
    public boolean c;

    @Nullable
    public String d;

    @Nullable
    public StackTraceElement[] e;

    @Nullable
    public LooperMonitor.SamplerType f;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "83390273") ? (String) iSurgeon.surgeon$dispatch("83390273", new Object[]{this}) : this.d;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "535250965") ? ((Long) iSurgeon.surgeon$dispatch("535250965", new Object[]{this})).longValue() : this.b;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "761815955") ? (Map) iSurgeon.surgeon$dispatch("761815955", new Object[]{this}) : this.a;
    }

    @Nullable
    public final LooperMonitor.SamplerType d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-116862044") ? (LooperMonitor.SamplerType) iSurgeon.surgeon$dispatch("-116862044", new Object[]{this}) : this.f;
    }

    @Nullable
    public final StackTraceElement[] e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "59162342") ? (StackTraceElement[]) iSurgeon.surgeon$dispatch("59162342", new Object[]{this}) : this.e;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "153558972") ? ((Boolean) iSurgeon.surgeon$dispatch("153558972", new Object[]{this})).booleanValue() : this.c;
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716434773")) {
            iSurgeon.surgeon$dispatch("716434773", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void h(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675638321")) {
            iSurgeon.surgeon$dispatch("-675638321", new Object[]{this, Long.valueOf(j)});
        } else {
            this.b = j;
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
            this.a.putAll(map);
        }
    }

    public final void j(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "592190872")) {
            iSurgeon.surgeon$dispatch("592190872", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }

    public final void k(@Nullable LooperMonitor.SamplerType samplerType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898863886")) {
            iSurgeon.surgeon$dispatch("898863886", new Object[]{this, samplerType});
        } else {
            this.f = samplerType;
        }
    }

    public final void l(@Nullable StackTraceElement[] stackTraceElementArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783558138")) {
            iSurgeon.surgeon$dispatch("-1783558138", new Object[]{this, stackTraceElementArr});
        } else {
            this.e = stackTraceElementArr;
        }
    }
}
