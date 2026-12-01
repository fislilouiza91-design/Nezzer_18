package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitNetwork;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements Generator<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void genChannelAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156915895")) {
            iSurgeon.surgeon$dispatch("-156915895", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "Channel Attach");
        }
    }

    public final void genMainActivityCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265437465")) {
            iSurgeon.surgeon$dispatch("1265437465", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349399297")) {
            iSurgeon.surgeon$dispatch("-1349399297", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainAttach");
        }
    }

    public final void genMainAttachDebug(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-597589124")) {
            iSurgeon.surgeon$dispatch("-597589124", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainAttachDebug");
        }
    }

    public final void genMainAttachHead(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094893311")) {
            iSurgeon.surgeon$dispatch("1094893311", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainAttachTail(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870773105")) {
            iSurgeon.surgeon$dispatch("-870773105", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainBackground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457284042")) {
            iSurgeon.surgeon$dispatch("-457284042", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainBackground");
        }
    }

    public final void genMainBootFinished(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595021728")) {
            iSurgeon.surgeon$dispatch("-1595021728", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainBootFinished");
        }
    }

    public final void genMainBootFinished10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186110490")) {
            iSurgeon.surgeon$dispatch("186110490", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "genMainBootFinished10s");
        }
    }

    public final void genMainBootFinished3s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823307392")) {
            iSurgeon.surgeon$dispatch("-1823307392", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "genMainBootFinished3s");
        }
    }

    public final void genMainBootFinished5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118571522")) {
            iSurgeon.surgeon$dispatch("2118571522", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "genMainBootFinished5s");
        }
    }

    public final void genMainColdLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938248251")) {
            iSurgeon.surgeon$dispatch("-1938248251", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainColdLogin");
        }
    }

    public final void genMainCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84240472")) {
            iSurgeon.surgeon$dispatch("-84240472", new Object[]{this, dAGTaskChain});
        } else if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask(InitNetwork.TAG);
        }
    }

    public final void genMainFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091504245")) {
            iSurgeon.surgeon$dispatch("-1091504245", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainFirstActivity");
        }
    }

    public final void genMainForeground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "720203841")) {
            iSurgeon.surgeon$dispatch("720203841", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainForground");
        }
    }

    public final void genMainIdle(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836465392")) {
            iSurgeon.surgeon$dispatch("-1836465392", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainIdle");
        }
    }

    public final void genMainIdle10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408137066")) {
            iSurgeon.surgeon$dispatch("1408137066", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainIdle10s");
        }
    }

    public final void genMainIdle15s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622067537")) {
            iSurgeon.surgeon$dispatch("-1622067537", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainIdle15s");
        }
    }

    public final void genMainIdle30s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947668184")) {
            iSurgeon.surgeon$dispatch("-947668184", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainIdle30s");
        }
    }

    public final void genMainIdle5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019444402")) {
            iSurgeon.surgeon$dispatch("2019444402", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainIdle5s");
        }
    }

    public final void genMainLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182013249")) {
            iSurgeon.surgeon$dispatch("182013249", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainLogin");
        }
    }

    public final void genMainLogout(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "25506266")) {
            iSurgeon.surgeon$dispatch("25506266", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainLogout");
        }
    }

    public final void genMainSchemaWaked(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771418613")) {
            iSurgeon.surgeon$dispatch("-1771418613", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "MainSchemaWaked");
        }
    }

    public final void genSafeModeAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412782200")) {
            iSurgeon.surgeon$dispatch("-1412782200", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genUCAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51560362")) {
            iSurgeon.surgeon$dispatch("51560362", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "UCAttach");
        }
    }

    public final void genWindmillAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172570700")) {
            iSurgeon.surgeon$dispatch("-1172570700", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genWindmillCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92588125")) {
            iSurgeon.surgeon$dispatch("92588125", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEUCGenerator", "WindmillCreate");
        }
    }

    public final void genWindmillFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1338343734")) {
            iSurgeon.surgeon$dispatch("1338343734", new Object[]{this, dAGTaskChain});
        }
    }
}
