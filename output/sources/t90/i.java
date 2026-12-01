package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Generator<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.android.launcher.config.Generator
    public final void genChannelAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595197514")) {
            iSurgeon.surgeon$dispatch("-595197514", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "Channel Attach");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainActivityCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605709004")) {
            iSurgeon.surgeon$dispatch("1605709004", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "genMainActivityCreate");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549736882")) {
            iSurgeon.surgeon$dispatch("549736882", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryAttach");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Logger");
            dAGTaskChain.createInitialTask("Json");
            dAGTaskChain.createInitialTask("Nav");
            dAGTaskChain.createInitialTask("CurrencyStage0").then("GdmCurrencyUtil", new String[0]);
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttachDebug(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879429975")) {
            iSurgeon.surgeon$dispatch("-879429975", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryAttachDebug");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttachHead(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393065010")) {
            iSurgeon.surgeon$dispatch("393065010", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttachTail(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572601406")) {
            iSurgeon.surgeon$dispatch("-1572601406", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBackground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159112343")) {
            iSurgeon.surgeon$dispatch("-1159112343", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryBackground");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742153517")) {
            iSurgeon.surgeon$dispatch("-1742153517", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryBootFinished");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144593607")) {
            iSurgeon.surgeon$dispatch("2144593607", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "genMainBootFinished10s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished3s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483035853")) {
            iSurgeon.surgeon$dispatch("-1483035853", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "genMainBootFinished3s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836124235")) {
            iSurgeon.surgeon$dispatch("-1836124235", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "genMainBootFinished5s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainColdLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1918437426")) {
            iSurgeon.surgeon$dispatch("1918437426", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryColdLogin");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814895707")) {
            iSurgeon.surgeon$dispatch("1814895707", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryCreate");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Sky");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357622408")) {
            iSurgeon.surgeon$dispatch("-1357622408", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryFirstActivity");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainForeground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18375540")) {
            iSurgeon.surgeon$dispatch("18375540", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryForground");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739518333")) {
            iSurgeon.surgeon$dispatch("-739518333", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryIdle");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151816471")) {
            iSurgeon.surgeon$dispatch("151816471", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryIdle10s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle15s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416579164")) {
            iSurgeon.surgeon$dispatch("1416579164", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryIdle15s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle30s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090978517")) {
            iSurgeon.surgeon$dispatch("2090978517", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryIdle30s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376386715")) {
            iSurgeon.surgeon$dispatch("-376386715", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryIdle5s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172366290")) {
            iSurgeon.surgeon$dispatch("-172366290", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryLogin");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainLogout(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1924642445")) {
            iSurgeon.surgeon$dispatch("1924642445", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanaryLogout");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainSchemaWaked(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053259464")) {
            iSurgeon.surgeon$dispatch("-2053259464", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "LeakCanarySchemaWaked");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genSafeModeAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2114610501")) {
            iSurgeon.surgeon$dispatch("-2114610501", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genUCAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148507421")) {
            iSurgeon.surgeon$dispatch("1148507421", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "UCAttach");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genWindmillAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874399001")) {
            iSurgeon.surgeon$dispatch("-1874399001", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genWindmillCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609240176")) {
            iSurgeon.surgeon$dispatch("-609240176", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AELeakCanaryGenerator", "WindmillCreate");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genWindmillFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050023773")) {
            iSurgeon.surgeon$dispatch("-2050023773", new Object[]{this, dAGTaskChain});
        }
    }
}
