package t90;

import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.app.init.tasks.InitApm;
import com.aliexpress.app.init.tasks.InitAppConfigManager;
import com.aliexpress.app.init.tasks.InitAppMonitor;
import com.aliexpress.app.init.tasks.InitCombinedTask;
import com.aliexpress.app.init.tasks.InitConfigCache;
import com.aliexpress.app.init.tasks.InitConfigHelper;
import com.aliexpress.app.init.tasks.InitCountryManagerStage1;
import com.aliexpress.app.init.tasks.InitCurrencyStage0;
import com.aliexpress.app.init.tasks.InitDinamicx;
import com.aliexpress.app.init.tasks.InitDynamic;
import com.aliexpress.app.init.tasks.InitEventCenter;
import com.aliexpress.app.init.tasks.InitGdmCurrencyUtil;
import com.aliexpress.app.init.tasks.InitGdmSecurityGuard;
import com.aliexpress.app.init.tasks.InitGeoIpUtil;
import com.aliexpress.app.init.tasks.InitHomeFlowTask;
import com.aliexpress.app.init.tasks.InitJson;
import com.aliexpress.app.init.tasks.InitLanguageFont;
import com.aliexpress.app.init.tasks.InitLogger;
import com.aliexpress.app.init.tasks.InitModules;
import com.aliexpress.app.init.tasks.InitMotuCrashReporter;
import com.aliexpress.app.init.tasks.InitMultiProcess;
import com.aliexpress.app.init.tasks.InitNav;
import com.aliexpress.app.init.tasks.InitNetWorkUtil;
import com.aliexpress.app.init.tasks.InitNetwork;
import com.aliexpress.app.init.tasks.InitNetworkGcm;
import com.aliexpress.app.init.tasks.InitOpCmd;
import com.aliexpress.app.init.tasks.InitOrangeMainThread;
import com.aliexpress.app.init.tasks.InitPainter;
import com.aliexpress.app.init.tasks.InitPainterListener;
import com.aliexpress.app.init.tasks.InitPayment;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitPush;
import com.aliexpress.app.init.tasks.InitRemoteLaunchConfig;
import com.aliexpress.app.init.tasks.InitResourcePatch;
import com.aliexpress.app.init.tasks.InitRipper;
import com.aliexpress.app.init.tasks.InitScreenConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.init.tasks.InitSky;
import com.aliexpress.app.init.tasks.InitSplitCompat;
import com.aliexpress.app.init.tasks.InitTLog;
import com.aliexpress.app.init.tasks.InitTrafficSdk;
import com.aliexpress.app.init.tasks.InitUGCMTK;
import com.aliexpress.app.init.tasks.InitUT;
import com.aliexpress.app.init.tasks.InitUTAB;
import com.aliexpress.app.init.tasks.InitWindVane;
import com.aliexpress.app.init.tasks.InitWindVaneBeforeActivity;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements Generator<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void genChannelAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635934914")) {
            iSurgeon.surgeon$dispatch("-635934914", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "Channel Attach");
        }
    }

    public final void genMainActivityCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324153924")) {
            iSurgeon.surgeon$dispatch("1324153924", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "genMainActivityCreate");
        }
    }

    public final void genMainAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677439190")) {
            iSurgeon.surgeon$dispatch("-677439190", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.a.a("AEMainGenerator", "MainAttach at " + Thread.currentThread().getName());
        if (dAGTaskChain != null) {
            ah1.e.d(dAGTaskChain, InitLogger.TAG, InitJson.TAG, InitScreenConfig.TAG, InitOrangeMainThread.TAG);
            dAGTaskChain.createInitialTask(InitRipper.TAG);
            dAGTaskChain.createInitialTask(InitDynamic.TAG);
            dAGTaskChain.createInitialTask(InitNav.TAG);
            dAGTaskChain.createInitialTask(InitCurrencyStage0.TAG).then(InitGdmCurrencyUtil.TAG, new String[0]);
        }
    }

    public final void genMainAttachDebug(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373365711")) {
            iSurgeon.surgeon$dispatch("-1373365711", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainAttachDebug");
        }
    }

    public final void genMainAttachHead(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869794390")) {
            iSurgeon.surgeon$dispatch("-869794390", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainAttachTail(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459506490")) {
            iSurgeon.surgeon$dispatch("1459506490", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genMainBackground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872995553")) {
            iSurgeon.surgeon$dispatch("1872995553", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainBackground");
        }
    }

    public final void genMainBootFinished(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125707851")) {
            iSurgeon.surgeon$dispatch("125707851", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.a.a("AEMainGenerator", "MainBootFinished: " + Thread.currentThread().getName());
        if (dAGTaskChain != null) {
            ah1.e.d(dAGTaskChain, InitNetworkGcm.TAG, InitHomeFlowTask.TAG, InitWindVane.TAG, InitRemoteLaunchConfig.TAG);
            dAGTaskChain.createInitialTask(InitPayment.TAG);
            dAGTaskChain.createInitialTask(InitSplitCompat.TAG);
        }
    }

    public final void genMainBootFinished10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006320719")) {
            iSurgeon.surgeon$dispatch("2006320719", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "genMainBootFinished10s");
        }
    }

    public final void genMainBootFinished3s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764590933")) {
            iSurgeon.surgeon$dispatch("-1764590933", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "genMainBootFinished3s");
        }
    }

    public final void genMainBootFinished5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117679315")) {
            iSurgeon.surgeon$dispatch("-2117679315", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "genMainBootFinished5s");
        }
    }

    public final void genMainColdLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877700026")) {
            iSurgeon.surgeon$dispatch("1877700026", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainColdLogin");
        }
    }

    public final void genMainCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587719635")) {
            iSurgeon.surgeon$dispatch("587719635", new Object[]{this, dAGTaskChain});
            return;
        }
        yr0.b.a.a("AEMainGenerator", "MainCreate at " + Thread.currentThread().getName());
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask(InitApm.TAG);
            dAGTaskChain.createInitialTask(InitConfigHelper.TAG).then(InitSky.TAG, new String[]{InitUT.TAG, InitPainter.TAG});
            ah1.e.d(dAGTaskChain, InitEventCenter.TAG, InitConfigCache.TAG, InitCombinedTask.TAG, InitDinamicx.TAG);
            dAGTaskChain.createInitialTask(InitOpCmd.TAG);
            dAGTaskChain.createInitialTask(InitPush.TAG);
            dAGTaskChain.createTaskPair(InitEventCenter.TAG, InitNetwork.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitUT.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitCountryManagerStage1.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitUGCMTK.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitTrafficSdk.TAG);
            dAGTaskChain.createTaskPair(InitGdmSecurityGuard.TAG, InitTLog.TAG);
            dAGTaskChain.createTaskPair(InitPainter.TAG, InitNetWorkUtil.TAG);
            dAGTaskChain.createTaskPair(InitPainter.TAG, InitPainterListener.TAG);
            dAGTaskChain.createTaskPair(InitMultiProcess.TAG, InitUT.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitUTAB.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitMotuCrashReporter.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitModules.TAG);
            dAGTaskChain.createTaskPair(InitSky.TAG, InitModules.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitAppMonitor.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitPainterListener.TAG);
            dAGTaskChain.createTaskPair(InitSecurityBridge.TAG, InitLanguageFont.TAG);
            dAGTaskChain.createTaskPair(InitOpCmd.TAG, InitPoplayer.TAG);
            dAGTaskChain.createTaskPair(InitConfigCache.TAG, InitAppConfigManager.TAG);
            dAGTaskChain.createTaskPair(InitPainter.TAG, InitAppConfigManager.TAG);
            dAGTaskChain.createTaskPair(InitCountryManagerStage1.TAG, InitGeoIpUtil.TAG);
            dAGTaskChain.createTaskPair(InitUT.TAG, InitGeoIpUtil.TAG);
            dAGTaskChain.createTaskPair(InitNetWorkUtil.TAG, InitWindVaneBeforeActivity.TAG);
            dAGTaskChain.createTaskPair(InitAppConfigManager.TAG, InitSecurityBridge.TAG);
            dAGTaskChain.createInitialTask(InitResourcePatch.TAG);
        }
    }

    public final void genMainFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711505152")) {
            iSurgeon.surgeon$dispatch("711505152", new Object[]{this, dAGTaskChain});
            return;
        }
        String strN = h.a.n();
        yr0.b bVar = yr0.b.a;
        StringBuilder sbA = androidx.appcompat.view.a.a("MainFirstActivity: ", strN, " at ");
        sbA.append(Thread.currentThread().getName());
        bVar.a("AEMainGenerator", sbA.toString());
        if (kotlin.jvm.internal.i.a(strN, MainActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, AIProductDetailActivity.class.getName()) || dAGTaskChain == null) {
            return;
        }
        dAGTaskChain.createInitialTask(InitNetworkGcm.TAG);
        dAGTaskChain.createInitialTask(InitWindVane.TAG);
    }

    public final void genMainForeground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244483860")) {
            iSurgeon.surgeon$dispatch("-1244483860", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainForground");
        }
    }

    public final void genMainIdle(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121773563")) {
            iSurgeon.surgeon$dispatch("121773563", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainIdle");
        }
    }

    public final void genMainIdle10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "764063903")) {
            iSurgeon.surgeon$dispatch("764063903", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainIdle10s");
        }
    }

    public final void genMainIdle15s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028826596")) {
            iSurgeon.surgeon$dispatch("2028826596", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainIdle15s");
        }
    }

    public final void genMainIdle30s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591741347")) {
            iSurgeon.surgeon$dispatch("-1591741347", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainIdle30s");
        }
    }

    public final void genMainIdle5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603562787")) {
            iSurgeon.surgeon$dispatch("-1603562787", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainIdle5s");
        }
    }

    public final void genMainLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757878710")) {
            iSurgeon.surgeon$dispatch("757878710", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainLogin");
        }
    }

    public final void genMainLogout(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697466373")) {
            iSurgeon.surgeon$dispatch("697466373", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainLogout");
        }
    }

    public final void genMainSchemaWaked(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747772096")) {
            iSurgeon.surgeon$dispatch("1747772096", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "MainSchemaWaked");
        }
    }

    public final void genSafeModeAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917497395")) {
            iSurgeon.surgeon$dispatch("917497395", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genUCAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009799317")) {
            iSurgeon.surgeon$dispatch("2009799317", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "UCAttach");
        }
    }

    public final void genWindmillAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157708895")) {
            iSurgeon.surgeon$dispatch("1157708895", new Object[]{this, dAGTaskChain});
        }
    }

    public final void genWindmillCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872099576")) {
            iSurgeon.surgeon$dispatch("-1872099576", new Object[]{this, dAGTaskChain});
        } else {
            yr0.b.a.a("AEMainGenerator", "WindmillCreate");
        }
    }

    public final void genWindmillFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786282965")) {
            iSurgeon.surgeon$dispatch("-1786282965", new Object[]{this, dAGTaskChain});
        }
    }
}
