package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Generator<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.android.launcher.config.Generator
    public final void genChannelAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852275774")) {
            iSurgeon.surgeon$dispatch("852275774", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "Channel Attach");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainActivityCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110413636")) {
            iSurgeon.surgeon$dispatch("1110413636", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "genMainActivityCreate");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924747734")) {
            iSurgeon.surgeon$dispatch("-1924747734", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.f74869a.a("AEChannelGenerator", "MainAttach");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Logger").then("Json", new String[0]);
            dAGTaskChain.createInitialTask("Ripper");
            dAGTaskChain.createInitialTask("OrangeMainThread");
            dAGTaskChain.createInitialTask("Dynamic").then("Nav", new String[0]);
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttachDebug(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427004111")) {
            iSurgeon.surgeon$dispatch("-1427004111", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainAttachDebug");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttachHead(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979903318")) {
            iSurgeon.surgeon$dispatch("-1979903318", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainAttachTail(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349397562")) {
            iSurgeon.surgeon$dispatch("349397562", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBackground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762886625")) {
            iSurgeon.surgeon$dispatch("762886625", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainBackground");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537082549")) {
            iSurgeon.surgeon$dispatch("-1537082549", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainBootFinished");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324660913")) {
            iSurgeon.surgeon$dispatch("-324660913", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "genMainBootFinished10s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished3s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978331221")) {
            iSurgeon.surgeon$dispatch("-1978331221", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "genMainBootFinished3s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainBootFinished5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963547693")) {
            iSurgeon.surgeon$dispatch("1963547693", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "genMainBootFinished5s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainColdLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929056582")) {
            iSurgeon.surgeon$dispatch("-929056582", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainColdLogin");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659588909")) {
            iSurgeon.surgeon$dispatch("-659588909", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.f74869a.a("AEChannelGenerator", "MainCreate");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Network");
            dAGTaskChain.createInitialTask("ConfigHelper").then("Sky", "UTAnalytics");
            dAGTaskChain.createInitialTask("AppConfigCacheManager");
            dAGTaskChain.createInitialTask("Push");
            dAGTaskChain.createTaskPair("Network", "TLog");
            dAGTaskChain.createTaskPair("Network", "UTAnalytics");
            dAGTaskChain.createTaskPair("UTAnalytics", "AppMonitor");
            dAGTaskChain.createTaskPair("UTAnalytics", "GeoIpUtil");
            dAGTaskChain.createTaskPair("Network", "gcmInitialize");
            dAGTaskChain.createInitialTask("Painter");
            dAGTaskChain.endWith("TrafficSdk");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704610304")) {
            iSurgeon.surgeon$dispatch("704610304", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainFirstActivity");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainForeground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940374508")) {
            iSurgeon.surgeon$dispatch("1940374508", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainForground");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144327429")) {
            iSurgeon.surgeon$dispatch("-1144327429", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainIdle");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752204703")) {
            iSurgeon.surgeon$dispatch("752204703", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainIdle10s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle15s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016967396")) {
            iSurgeon.surgeon$dispatch("2016967396", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainIdle15s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle30s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603600547")) {
            iSurgeon.surgeon$dispatch("-1603600547", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainIdle30s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainIdle5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444095965")) {
            iSurgeon.surgeon$dispatch("1444095965", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainIdle5s");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163453622")) {
            iSurgeon.surgeon$dispatch("163453622", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainLogin");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainLogout(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549842171")) {
            iSurgeon.surgeon$dispatch("-549842171", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainLogout");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genMainSchemaWaked(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694133696")) {
            iSurgeon.surgeon$dispatch("1694133696", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "MainSchemaWaked");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genSafeModeAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192611533")) {
            iSurgeon.surgeon$dispatch("-192611533", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genUCAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743698325")) {
            iSurgeon.surgeon$dispatch("743698325", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "UCAttach");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genWindmillAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47599967")) {
            iSurgeon.surgeon$dispatch("47599967", new Object[]{this, dAGTaskChain});
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genWindmillCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312758792")) {
            iSurgeon.surgeon$dispatch("1312758792", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.f74869a.a("AEChannelGenerator", "WindmillCreate");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public final void genWindmillFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113297195")) {
            iSurgeon.surgeon$dispatch("113297195", new Object[]{this, dAGTaskChain});
        }
    }
}
