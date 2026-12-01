package z90;

import ah1.e;
import android.taobao.windvane.extra.uc.i;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.aliexpresshd.NotificationDispatcherActivity;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelActivity;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.app.FirstActivity;
import com.aliexpress.app.init.tasks.InitAddressPreload;
import com.aliexpress.app.init.tasks.InitApm;
import com.aliexpress.app.init.tasks.InitAppConfigManager;
import com.aliexpress.app.init.tasks.InitAppMonitor;
import com.aliexpress.app.init.tasks.InitCodeTrackTask;
import com.aliexpress.app.init.tasks.InitCombinedTask;
import com.aliexpress.app.init.tasks.InitConfigCache;
import com.aliexpress.app.init.tasks.InitDaiTask;
import com.aliexpress.app.init.tasks.InitDinamicx;
import com.aliexpress.app.init.tasks.InitDownloadFontTask;
import com.aliexpress.app.init.tasks.InitEmojiCompat;
import com.aliexpress.app.init.tasks.InitFontTask;
import com.aliexpress.app.init.tasks.InitGeoIpUtil;
import com.aliexpress.app.init.tasks.InitHealthWatcherTask;
import com.aliexpress.app.init.tasks.InitHomeFlowTask;
import com.aliexpress.app.init.tasks.InitHomePrerequest;
import com.aliexpress.app.init.tasks.InitLIvePreload;
import com.aliexpress.app.init.tasks.InitMemoryMonitor;
import com.aliexpress.app.init.tasks.InitMessageSDKAsync;
import com.aliexpress.app.init.tasks.InitMessageSDKSync;
import com.aliexpress.app.init.tasks.InitMetricKit;
import com.aliexpress.app.init.tasks.InitMultiProcess;
import com.aliexpress.app.init.tasks.InitNativeWhiteDetect;
import com.aliexpress.app.init.tasks.InitNetwork;
import com.aliexpress.app.init.tasks.InitNetworkGcm;
import com.aliexpress.app.init.tasks.InitNetworkMultiPath;
import com.aliexpress.app.init.tasks.InitOpCmd;
import com.aliexpress.app.init.tasks.InitOrangeMainThread;
import com.aliexpress.app.init.tasks.InitPageFlash;
import com.aliexpress.app.init.tasks.InitPainter;
import com.aliexpress.app.init.tasks.InitPayment;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitPush;
import com.aliexpress.app.init.tasks.InitQuickFeedbackTask;
import com.aliexpress.app.init.tasks.InitRemoteLaunchConfig;
import com.aliexpress.app.init.tasks.InitResourcePatch;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.init.tasks.InitShakeFeatureTask;
import com.aliexpress.app.init.tasks.InitSky;
import com.aliexpress.app.init.tasks.InitSkyAfterBoot;
import com.aliexpress.app.init.tasks.InitSplitCompat;
import com.aliexpress.app.init.tasks.InitTLog;
import com.aliexpress.app.init.tasks.InitTechReach;
import com.aliexpress.app.init.tasks.InitTradeModules;
import com.aliexpress.app.init.tasks.InitTrafficSdk;
import com.aliexpress.app.init.tasks.InitUGCMTK;
import com.aliexpress.app.init.tasks.InitUT;
import com.aliexpress.app.init.tasks.InitUserGrowthLifeCycleListener;
import com.aliexpress.app.init.tasks.InitWidget;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.app.optimize.startup.tasks.InitABTest;
import com.aliexpress.app.optimize.startup.tasks.InitANRHacker;
import com.aliexpress.app.optimize.startup.tasks.InitAccsAgoo;
import com.aliexpress.app.optimize.startup.tasks.InitAccsAgooAsync;
import com.aliexpress.app.optimize.startup.tasks.InitAgooForeBackManager;
import com.aliexpress.app.optimize.startup.tasks.InitBasis;
import com.aliexpress.app.optimize.startup.tasks.InitBizLogicAfterBootFinished;
import com.aliexpress.app.optimize.startup.tasks.InitChannel;
import com.aliexpress.app.optimize.startup.tasks.InitCookieManager;
import com.aliexpress.app.optimize.startup.tasks.InitCountryManagerStage1Opt;
import com.aliexpress.app.optimize.startup.tasks.InitCrashReport;
import com.aliexpress.app.optimize.startup.tasks.InitDeviceId;
import com.aliexpress.app.optimize.startup.tasks.InitLanguageConfig;
import com.aliexpress.app.optimize.startup.tasks.InitNetworkStatusHelper;
import com.aliexpress.app.optimize.startup.tasks.InitNetworkStrategy;
import com.aliexpress.app.optimize.startup.tasks.InitPainterExtra;
import com.aliexpress.app.optimize.startup.tasks.InitRipperModule;
import com.aliexpress.app.optimize.startup.tasks.InitSpFile;
import com.aliexpress.app.optimize.startup.tasks.InitTNet;
import com.aliexpress.app.optimize.startup.tasks.InitTbNetworkSdk;
import com.aliexpress.app.optimize.startup.tasks.InitThirdSDK;
import com.aliexpress.app.optimize.startup.tasks.InitWindVaneComplete;
import com.aliexpress.app.optimize.startup.tasks.InitWindVaneNoUcCore;
import com.aliexpress.app.optimize.startup.tasks.InitWindVaneNoUcCoreAsync;
import com.aliexpress.app.optimize.startup.tasks.InitWrappedAdID;
import com.aliexpress.app.optimize.startup.tasks.SecurityCoreComponent;
import com.aliexpress.app.optimize.startup.tasks.SecurityManager;
import com.aliexpress.module.picview.PicViewActivity;
import com.aliexpress.module.picview.SkuPicViewActivity;
import com.aliexpress.module.view.im.ImConversationDetailActivity;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import com.aliexpress.module.wish.ui.MyFavoritesActivity;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;
import t90.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Generator<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void genChannelAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384571603")) {
            iSurgeon.surgeon$dispatch("-384571603", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genChannelAttach--------------------", new Object[0]);
        }
    }

    public final void genMainActivityCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273030219")) {
            iSurgeon.surgeon$dispatch("-1273030219", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainActivityCreate--------------------", new Object[0]);
        }
    }

    public final void genMainAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258328677")) {
            iSurgeon.surgeon$dispatch("-258328677", new Object[]{this, dAGTaskChain});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainAttach--------------------", new Object[0]);
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask(SecurityManager.TAG);
            if (StartupAB.G().C()) {
                dAGTaskChain.createTaskPair(SecurityManager.TAG, InitTNet.TAG);
            } else {
                dAGTaskChain.createTaskPair(SecurityManager.TAG, SecurityCoreComponent.TAG);
                dAGTaskChain.createTaskPair(SecurityCoreComponent.TAG, InitTNet.TAG);
            }
            dAGTaskChain.createInitialTask(InitSpFile.TAG);
            dAGTaskChain.createTaskPair(InitSpFile.TAG, InitDeviceId.TAG);
            dAGTaskChain.createTaskPair(InitSpFile.TAG, InitChannel.TAG);
            dAGTaskChain.createTaskPair(InitSpFile.TAG, InitANRHacker.TAG);
            dAGTaskChain.createInitialTask(InitBasis.TAG);
            dAGTaskChain.createInitialTask(InitOrangeMainThread.TAG);
            dAGTaskChain.createInitialTask(InitNetworkStatusHelper.TAG);
            if (x90.b.a.e()) {
                dAGTaskChain.startWith(InitWrappedAdID.TAG);
            }
        }
    }

    public final void genMainAttachDebug(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331392416")) {
            iSurgeon.surgeon$dispatch("-331392416", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainAttachDebug--------------------", new Object[0]);
        }
    }

    public final void genMainAttachHead(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667466341")) {
            iSurgeon.surgeon$dispatch("-1667466341", new Object[]{this, dAGTaskChain});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainAttachHead--------------------", new Object[0]);
        if (dAGTaskChain != null) {
            e.d(dAGTaskChain, InitCookieManager.TAG, InitNetworkStrategy.TAG, InitTbNetworkSdk.TAG, InitPainter.TAG);
            e.d(dAGTaskChain, InitApm.TAG, InitCrashReport.TAG, InitConfigCache.TAG, InitCountryManagerStage1Opt.TAG);
            dAGTaskChain.createTaskPair(InitCountryManagerStage1Opt.TAG, InitABTest.TAG);
            dAGTaskChain.createInitialTask(InitMultiProcess.TAG);
            dAGTaskChain.createTaskPair(InitMultiProcess.TAG, InitUT.TAG);
        }
    }

    public final void genMainAttachTail(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661834539")) {
            iSurgeon.surgeon$dispatch("661834539", new Object[]{this, dAGTaskChain});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainAttachTail--------------------", new Object[0]);
        if (dAGTaskChain != null) {
            e.d(dAGTaskChain, InitNetwork.TAG, InitDinamicx.TAG, InitOpCmd.TAG, InitCombinedTask.TAG);
            dAGTaskChain.createInitialTask(InitAppMonitor.TAG);
            dAGTaskChain.createInitialTask(InitPainterExtra.TAG);
            dAGTaskChain.createTaskPair(InitNetwork.TAG, InitSky.TAG);
        }
    }

    public final void genMainBackground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075323602")) {
            iSurgeon.surgeon$dispatch("1075323602", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainBackground--------------------", new Object[0]);
        }
    }

    public final void genMainBootFinished(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1932858372")) {
            iSurgeon.surgeon$dispatch("-1932858372", new Object[]{this, dAGTaskChain});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainBootFinished--------------------", new Object[0]);
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask(InitNetworkGcm.TAG);
            dAGTaskChain.createTaskPair(InitNetworkGcm.TAG, InitMessageSDKAsync.TAG);
            dAGTaskChain.createInitialTask(InitHomeFlowTask.TAG);
            e.d(dAGTaskChain, InitDownloadFontTask.TAG, InitDaiTask.TAG, InitWindVaneComplete.TAG, InitRemoteLaunchConfig.TAG);
            e.d(dAGTaskChain, InitPayment.TAG, InitSplitCompat.TAG, InitLIvePreload.TAG, InitAddressPreload.TAG);
            dAGTaskChain.createInitialTask(InitTechReach.TAG);
            dAGTaskChain.createInitialTask(InitTradeModules.TAG);
            dAGTaskChain.createInitialTask(InitPageFlash.TAG);
            dAGTaskChain.beginWith(InitAccsAgoo.TAG).then(InitNetworkGcm.TAG, new String[]{InitUGCMTK.TAG, InitTLog.TAG});
            e.d(dAGTaskChain, InitPush.TAG, InitThirdSDK.TAG, "AEDowngrade", InitBizLogicAfterBootFinished.TAG);
            e.d(dAGTaskChain, InitSkyAfterBoot.TAG, InitShakeFeatureTask.TAG, InitHealthWatcherTask.TAG, InitCodeTrackTask.TAG);
            e.d(dAGTaskChain, InitMetricKit.TAG, InitMemoryMonitor.TAG, InitEmojiCompat.TAG, InitNetworkMultiPath.TAG);
            dAGTaskChain.createInitialTask(InitWidget.TAG);
        }
    }

    public final void genMainBootFinished10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196976386")) {
            iSurgeon.surgeon$dispatch("-1196976386", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainBootFinished10s--------------------", new Object[0]);
        }
    }

    public final void genMainBootFinished3s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66807780")) {
            iSurgeon.surgeon$dispatch("-66807780", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainBootFinished3s--------------------", new Object[0]);
        }
    }

    public final void genMainBootFinished5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419896162")) {
            iSurgeon.surgeon$dispatch("-419896162", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainBootFinished5s--------------------", new Object[0]);
        }
    }

    public final void genMainColdLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2129063337")) {
            iSurgeon.surgeon$dispatch("2129063337", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainColdLogin--------------------", new Object[0]);
        }
    }

    public final void genMainCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1006830148")) {
            iSurgeon.surgeon$dispatch("1006830148", new Object[]{this, dAGTaskChain});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainCreate--------------------", new Object[0]);
        if (dAGTaskChain != null) {
            e.d(dAGTaskChain, InitTrafficSdk.TAG, InitResourcePatch.TAG, InitPoplayer.TAG, InitSecurityBridge.TAG);
            e.d(dAGTaskChain, InitMessageSDKSync.TAG, InitHomePrerequest.TAG, InitRipperModule.TAG, InitLanguageConfig.TAG);
            e.d(dAGTaskChain, InitAppConfigManager.TAG, InitGeoIpUtil.TAG, InitAgooForeBackManager.TAG, InitFontTask.TAG);
            dAGTaskChain.createInitialTask(InitQuickFeedbackTask.TAG);
            dAGTaskChain.createInitialTask(InitUserGrowthLifeCycleListener.TAG);
            dAGTaskChain.createInitialTask(InitNativeWhiteDetect.TAG);
        }
    }

    public final void genMainFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320461679")) {
            iSurgeon.surgeon$dispatch("1320461679", new Object[]{this, dAGTaskChain});
            return;
        }
        String strN = h.a.n();
        com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", i.b("--------------------genMainFirstActivity: ", strN, "--------------------"), new Object[0]);
        if (kotlin.jvm.internal.i.a(strN, MainActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, AIProductDetailActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, AISkuPanelActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, OrderListActivity.class.getName())) {
            return;
        }
        if (kotlin.jvm.internal.i.a(strN, ImConversationDetailActivity.class.getName())) {
            if (dAGTaskChain != null) {
                dAGTaskChain.createInitialTask(InitAccsAgooAsync.TAG);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(strN, SearchActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, PicViewActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, MyFavoritesActivity.class.getName()) || kotlin.jvm.internal.i.a(strN, SkuPicViewActivity.class.getName())) {
            return;
        }
        if (kotlin.jvm.internal.i.a(strN, SimpleWebViewActivity.class.getName())) {
            if (dAGTaskChain != null) {
                dAGTaskChain.createInitialTask(InitWindVaneComplete.TAG);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.i.a(strN, FirstActivity.class.getName()) && StartupAB.G().t0()) {
            com.aliexpress.module.launcher.monitor.util.a.c("OptimizeAEMainGenerator", "Do nothing when FirstActivity#onCreated method was invoked", new Object[0]);
            return;
        }
        if (strN != null) {
            if (!x90.b.a.h(strN)) {
                String strD = StartupAB.G().D();
                kotlin.jvm.internal.i.e(strD, "getAccsInitBackupValue(...)");
                if (!w.u(strD, strN, false)) {
                    z = false;
                }
            }
            z2 = z;
        }
        if (dAGTaskChain != null) {
            if (z2) {
                dAGTaskChain.createInitialTask(InitAccsAgooAsync.TAG);
            }
            if (StartupAB.G().k0()) {
                dAGTaskChain.createInitialTask(InitWindVaneComplete.TAG);
            } else if (kotlin.jvm.internal.i.a(strN, NotificationDispatcherActivity.class.getName()) && StartupAB.G().Q()) {
                dAGTaskChain.createInitialTask(InitWindVaneNoUcCoreAsync.TAG);
            } else {
                dAGTaskChain.createInitialTask(InitWindVaneNoUcCore.TAG);
            }
        }
    }

    public final void genMainForeground(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042155811")) {
            iSurgeon.surgeon$dispatch("-2042155811", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainForeground--------------------", new Object[0]);
        }
    }

    public final void genMainIdle(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257678164")) {
            iSurgeon.surgeon$dispatch("-257678164", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainIdle--------------------", new Object[0]);
        }
    }

    public final void genMainIdle10s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871587918")) {
            iSurgeon.surgeon$dispatch("871587918", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainIdle10s--------------------", new Object[0]);
        }
    }

    public final void genMainIdle15s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136350611")) {
            iSurgeon.surgeon$dispatch("2136350611", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainIdle15s--------------------", new Object[0]);
        }
    }

    public final void genMainIdle30s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484217332")) {
            iSurgeon.surgeon$dispatch("-1484217332", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainIdle30s--------------------", new Object[0]);
        }
    }

    public final void genMainIdle5s(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184452274")) {
            iSurgeon.surgeon$dispatch("-1184452274", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainIdle5s--------------------", new Object[0]);
        }
    }

    public final void genMainLogin(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879777061")) {
            iSurgeon.surgeon$dispatch("1879777061", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainLogin--------------------", new Object[0]);
        }
    }

    public final void genMainLogout(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116576886")) {
            iSurgeon.surgeon$dispatch("1116576886", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainLogout--------------------", new Object[0]);
        }
    }

    public final void genMainSchemaWaked(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1505221905")) {
            iSurgeon.surgeon$dispatch("-1505221905", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genMainSchemaWaked--------------------", new Object[0]);
        }
    }

    public final void genSafeModeAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119825444")) {
            iSurgeon.surgeon$dispatch("119825444", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genSafeModeAttach--------------------", new Object[0]);
        }
    }

    public final void genUCAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630347590")) {
            iSurgeon.surgeon$dispatch("1630347590", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genUCAttach--------------------", new Object[0]);
        }
    }

    public final void genWindmillAttach(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360036944")) {
            iSurgeon.surgeon$dispatch("360036944", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genWindmillAttach--------------------", new Object[0]);
        }
    }

    public final void genWindmillCreate(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625195769")) {
            iSurgeon.surgeon$dispatch("1625195769", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genWindmillCreate--------------------", new Object[0]);
        }
    }

    public final void genWindmillFirstActivity(@Nullable DAGTaskChain<String> dAGTaskChain) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-663249638")) {
            iSurgeon.surgeon$dispatch("-663249638", new Object[]{this, dAGTaskChain});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.d("OptimizeAEMainGenerator", "--------------------genWindmillFirstActivity--------------------", new Object[0]);
        }
    }
}
