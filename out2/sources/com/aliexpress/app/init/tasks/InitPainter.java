package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import com.alibaba.aliexpress.painter.cache.preFetch.PreFetchExecutor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.tools.HealthAbUtils;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import com.aliexpress.module.launcher.biz.util.OPainterConfigManager;
import com.aliexpress.module.launcher.biz.util.OPainterGABTaskBroadcastReceiver;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module.update.service.IUpdateService;
import com.aliexpress.service.utils.NetWorkUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitPainter;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitPainter extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "Painter";

    public static final class b implements ph0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String a() {
            List listSplit;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602223460")) {
                return (String) iSurgeon.surgeon$dispatch("602223460", new Object[]{this});
            }
            String appLanguage = LanguageUtil.getAppLanguage();
            if (appLanguage == null || (listSplit = new Regex("_").split(appLanguage, 0)) == null) {
                return null;
            }
            return (String) kotlin.collections.y.J(0, listSplit);
        }
    }

    public InitPainter() {
        super(TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$1(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301174875")) {
            iSurgeon.surgeon$dispatch("301174875", new Object[]{Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.b(TAG, "getTotalRAM: %sMB", new Object[]{Integer.valueOf(i)});
        if (i <= j) {
            te.g.n().D(1);
            te.g gVarN = te.g.n();
            Bitmap.Config config = Bitmap.Config.RGB_565;
            gVarN.G();
        }
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471868021")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1471868021", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093055190")) {
            iSurgeon.surgeon$dispatch("-2093055190", new Object[]{this, app, params});
            return;
        }
        int iD = a41.a.b.d();
        ph0.c.j = iD;
        if (1 <= iD && iD < 3) {
            ph0.c.j = 1;
        }
        ph0.c.b = false;
        ph0.c.d = HealthAbUtils.a.a();
        OPainterConfigManager.a.c(app);
        if (app != null && (applicationContext = app.getApplicationContext()) != null) {
            OPainterGABTaskBroadcastReceiver.c(applicationContext);
        }
        te.g.i(app, new com.aliexpress.framework.init.image.a(), new OkHttpClient3Factory());
        if (((za0.g) za0.k.d(za0.g.class)).v()) {
            ph0.d.d();
        }
        ph0.d.c();
        final long jM = StartupAB.G().m();
        NetWorkUtil.g(new NetWorkUtil.e() { // from class: com.aliexpress.app.init.tasks.i
            public final void a(int i) {
                InitPainter.onExcute$lambda$1(jM, i);
            }
        });
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        if (serviceInstance != null) {
            int deviceLevel = serviceInstance.getDeviceLevel();
            com.aliexpress.module.launcher.monitor.util.a.b(TAG, "new deviceLevel: %s", new Object[]{Integer.valueOf(deviceLevel)});
            if (deviceLevel != 0) {
                te.g.n().f();
            }
        }
        ph0.c.f(app, new b());
        ph0.c.k = tg0.e.q().g();
        PreFetchExecutor.a.l();
        com.alibaba.aliexpress.painter.cache.dns.a.g().k(new on0.c());
    }
}
