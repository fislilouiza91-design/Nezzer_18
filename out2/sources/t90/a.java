package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitAppMonitor;
import com.aliexpress.app.init.tasks.InitConfigCache;
import com.aliexpress.app.init.tasks.InitConfigHelper;
import com.aliexpress.app.init.tasks.InitDynamic;
import com.aliexpress.app.init.tasks.InitGeoIpUtil;
import com.aliexpress.app.init.tasks.InitJson;
import com.aliexpress.app.init.tasks.InitLogger;
import com.aliexpress.app.init.tasks.InitNav;
import com.aliexpress.app.init.tasks.InitNetwork;
import com.aliexpress.app.init.tasks.InitNetworkGcm;
import com.aliexpress.app.init.tasks.InitOrangeMainThread;
import com.aliexpress.app.init.tasks.InitPainter;
import com.aliexpress.app.init.tasks.InitPush;
import com.aliexpress.app.init.tasks.InitRipper;
import com.aliexpress.app.init.tasks.InitSky;
import com.aliexpress.app.init.tasks.InitTLog;
import com.aliexpress.app.init.tasks.InitTrafficSdk;
import com.aliexpress.app.init.tasks.InitUT;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Generator<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void genChannelAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852275774")) {
            iSurgeon.surgeon$dispatch("852275774", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "Channel Attach");
        }
    }

    public final void genMainActivityCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110413636")) {
            iSurgeon.surgeon$dispatch("1110413636", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "genMainActivityCreate");
        }
    }

    public final void genMainAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924747734")) {
            iSurgeon.surgeon$dispatch("-1924747734", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.a.a("AEChannelGenerator", "MainAttach");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask(InitLogger.TAG).then(InitJson.TAG, new String[0]);
            dAGTaskChain.createInitialTask(InitRipper.TAG);
            dAGTaskChain.createInitialTask(InitOrangeMainThread.TAG);
            dAGTaskChain.createInitialTask(InitDynamic.TAG).then(InitNav.TAG, new String[0]);
        }
    }

    public final void genMainAttachDebug(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427004111")) {
            iSurgeon.surgeon$dispatch("-1427004111", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainAttachDebug");
        }
    }

    public final void genMainAttachHead(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979903318")) {
            iSurgeon.surgeon$dispatch("-1979903318", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainAttachTail(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349397562")) {
            iSurgeon.surgeon$dispatch("349397562", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainBackground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762886625")) {
            iSurgeon.surgeon$dispatch("762886625", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainBackground");
        }
    }

    public final void genMainBootFinished(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537082549")) {
            iSurgeon.surgeon$dispatch("-1537082549", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainBootFinished");
        }
    }

    public final void genMainBootFinished10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-324660913")) {
            iSurgeon.surgeon$dispatch("-324660913", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "genMainBootFinished10s");
        }
    }

    public final void genMainBootFinished3s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978331221")) {
            iSurgeon.surgeon$dispatch("-1978331221", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "genMainBootFinished3s");
        }
    }

    public final void genMainBootFinished5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963547693")) {
            iSurgeon.surgeon$dispatch("1963547693", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "genMainBootFinished5s");
        }
    }

    public final void genMainColdLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929056582")) {
            iSurgeon.surgeon$dispatch("-929056582", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainColdLogin");
        }
    }

    public final void genMainCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659588909")) {
            iSurgeon.surgeon$dispatch("-659588909", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.a.a("AEChannelGenerator", "MainCreate");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask(InitNetwork.TAG);
            dAGTaskChain.createInitialTask(InitConfigHelper.TAG).then(InitSky.TAG, new String[]{InitUT.TAG});
            dAGTaskChain.createInitialTask(InitConfigCache.TAG);
            dAGTaskChain.createInitialTask(InitPush.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitTLog.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitUT.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitAppMonitor.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitGeoIpUtil.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitNetworkGcm.TAG);
            dAGTaskChain.createInitialTask(InitPainter.TAG);
            dAGTaskChain.endWith(InitTrafficSdk.TAG);
        }
    }

    public final void genMainFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704610304")) {
            iSurgeon.surgeon$dispatch("704610304", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainFirstActivity");
        }
    }

    public final void genMainForeground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940374508")) {
            iSurgeon.surgeon$dispatch("1940374508", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainForground");
        }
    }

    public final void genMainIdle(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144327429")) {
            iSurgeon.surgeon$dispatch("-1144327429", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainIdle");
        }
    }

    public final void genMainIdle10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752204703")) {
            iSurgeon.surgeon$dispatch("752204703", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainIdle10s");
        }
    }

    public final void genMainIdle15s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016967396")) {
            iSurgeon.surgeon$dispatch("2016967396", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainIdle15s");
        }
    }

    public final void genMainIdle30s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603600547")) {
            iSurgeon.surgeon$dispatch("-1603600547", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainIdle30s");
        }
    }

    public final void genMainIdle5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444095965")) {
            iSurgeon.surgeon$dispatch("1444095965", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainIdle5s");
        }
    }

    public final void genMainLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163453622")) {
            iSurgeon.surgeon$dispatch("163453622", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainLogin");
        }
    }

    public final void genMainLogout(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549842171")) {
            iSurgeon.surgeon$dispatch("-549842171", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainLogout");
        }
    }

    public final void genMainSchemaWaked(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694133696")) {
            iSurgeon.surgeon$dispatch("1694133696", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "MainSchemaWaked");
        }
    }

    public final void genSafeModeAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192611533")) {
            iSurgeon.surgeon$dispatch("-192611533", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genUCAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "743698325")) {
            iSurgeon.surgeon$dispatch("743698325", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "UCAttach");
        }
    }

    public final void genWindmillAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47599967")) {
            iSurgeon.surgeon$dispatch("47599967", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genWindmillCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312758792")) {
            iSurgeon.surgeon$dispatch("1312758792", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEChannelGenerator", "WindmillCreate");
        }
    }

    public final void genWindmillFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113297195")) {
            iSurgeon.surgeon$dispatch("113297195", new Object[]{this, dAGTaskChain});
        }
    }
}
