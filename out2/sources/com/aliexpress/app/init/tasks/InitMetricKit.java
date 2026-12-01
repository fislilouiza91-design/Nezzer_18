package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.task.AeOneTimeTask;
import com.taobao.metrickit.FlexaMetricLauncher;
import com.taobao.metrickit.MetricLauncher;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitMetricKit;", "Lcom/aliexpress/module/launcher/task/AeOneTimeTask;", "<init>", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "initMetricKit", "(Landroid/app/Application;)V", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitMetricKit extends AeOneTimeTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitMetricKit";

    public InitMetricKit() {
        super(TAG);
    }

    private final void initMetricKit(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1952785723")) {
            iSurgeon.surgeon$dispatch("1952785723", new Object[]{this, application});
            return;
        }
        String strC = ne.a.c(application);
        HashMap map = new HashMap();
        map.put("appVersion", wa0.b.c());
        map.put("deviceId", strC);
        map.put("process", com.aliexpress.service.utils.u.c(application));
        kotlin.jvm.internal.i.d(application, "null cannot be cast to non-null type com.aliexpress.module.launcher.BaseInitApplication");
        map.put("launchStartTime", Long.valueOf(((BaseInitApplication) application).getApplicationInitTimeForAPM()));
        FlexaMetricLauncher.sNeedHonorKit = false;
        MetricLauncher.init(application, map);
    }

    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116691569")) {
            iSurgeon.surgeon$dispatch("-116691569", new Object[]{this, application, params});
        } else if (StartupAB.G().l()) {
            initMetricKit(application);
        }
    }
}
