package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.uc.WVUCWebView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitWindVaneBeforeActivity;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Lcom/aliexpress/module/aekernel/adapter/network/EnvConfig;", "netEnv", "Lkotlin/l;", "doInit", "(Landroid/app/Application;Lcom/aliexpress/module/aekernel/adapter/network/EnvConfig;)V", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitWindVaneBeforeActivity extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String SP_KEY_WV_INIT_BEFORE_ACTIVITY = "wv_init_before_activity";

    @NotNull
    public static final String TAG = "WindVaneSdkBA";

    public InitWindVaneBeforeActivity() {
        super(TAG);
    }

    private final void doInit(Application app, EnvConfig netEnv) {
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342847099")) {
            iSurgeon.surgeon$dispatch("342847099", new Object[]{this, app, netEnv});
            return;
        }
        j51.a.f(app, netEnv);
        if (v.b()) {
            new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.android.aesearch.category.module.content.floor.lv3.b(app, i), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doInit$lambda$2(Application application) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424274803")) {
            iSurgeon.surgeon$dispatch("-424274803", new Object[]{application});
        } else {
            d61.e.b().b(new y(application, i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.l doInit$lambda$2$lambda$1(Application application, d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407804225")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1407804225", new Object[]{application, bVar});
        }
        TimeTracer.TimeRecord timeRecordA = TimeTracer.a("initUCCore");
        WVUCWebView.initUCCore(application != null ? application.getApplicationContext() : null);
        TimeTracer.b(timeRecordA);
        return kotlin.l.a;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15948697")) {
            iSurgeon.surgeon$dispatch("15948697", new Object[]{this, app, params});
            return;
        }
        if (app != null) {
            TimeTracer.a("WV Init SharedPreference Time");
            SharedPreferences sharedPreferences = com.aidc.immortal.a.a.getSharedPreferences(InitRemoteLaunchConfig.SP_NS_REMOTE_LAUNCH_CONFIG, 0);
            boolean zEquals = "true".equals(sharedPreferences != null ? sharedPreferences.getString(SP_KEY_WV_INIT_BEFORE_ACTIVITY, "false") : null);
            com.aliexpress.service.utils.l.a(TAG, androidx.work.impl.utils.d.a("WV init before first activity: ", zEquals), new Object[0]);
            if (!zEquals) {
                com.aliexpress.service.utils.l.a(TAG, "windvane init after launch", new Object[0]);
            } else {
                doInit(app, InitNetwork.INSTANCE.a());
                com.aliexpress.service.utils.l.a(TAG, "Windvane Init before success", new Object[0]);
            }
        }
    }
}
