package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003JA\u0010\u0011\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2&\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fj\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitUT;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Lkotlin/l;", "addDeviceInfoToGlobalProperty", "addCountryCodeToGlobalProperty", "addSystemLangToGlobalProperty", "addLaunchStatusToGlobalProperty", "addCountryCodeInUT", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitUT extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "UTAnalytics";

    public InitUT() {
        super(TAG);
        shouldRunImmediately(true);
    }

    private final void addCountryCodeInUT() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536366355")) {
            iSurgeon.surgeon$dispatch("-536366355", new Object[]{this});
            return;
        }
        addCountryCodeToGlobalProperty();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.aliexpress.app.init.tasks.InitUT$addCountryCodeInUT$countryChangedEventReceiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2041505066")) {
                    iSurgeon2.surgeon$dispatch("-2041505066", new Object[]{this, context, intent});
                    return;
                }
                kotlin.jvm.internal.i.f(context, "context");
                kotlin.jvm.internal.i.f(intent, "intent");
                this.this$0.addCountryCodeToGlobalProperty();
            }
        };
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            l2.a.b(baseInitApplication).c(broadcastReceiver, new IntentFilter("country_changed_broadcast_event"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addCountryCodeToGlobalProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211893986")) {
            iSurgeon.surgeon$dispatch("-1211893986", new Object[]{this});
        } else {
            try {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__shipToCountry", tg0.e.q().g());
            } catch (Exception unused) {
            }
        }
    }

    private final void addDeviceInfoToGlobalProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980902433")) {
            iSurgeon.surgeon$dispatch("-1980902433", new Object[]{this});
            return;
        }
        try {
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            a41.a aVar = a41.a.b;
            defaultTracker.setGlobalProperty("__newDeviceScore", String.valueOf(aVar.b()));
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__newDeviceLevel", String.valueOf(aVar.a()));
            UTTracker defaultTracker2 = UTAnalytics.getInstance().getDefaultTracker();
            DeviceEvaluateManager deviceEvaluateManager = DeviceEvaluateManager.a;
            defaultTracker2.setGlobalProperty("__oldDeviceScore", String.valueOf(deviceEvaluateManager.g()));
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__oldDeviceLevel", String.valueOf(deviceEvaluateManager.b()));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    private final void addLaunchStatusToGlobalProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410009442")) {
            iSurgeon.surgeon$dispatch("-410009442", new Object[]{this});
        } else {
            try {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__isNewLaunch", String.valueOf(dh0.p.h()));
            } catch (Exception unused) {
            }
        }
    }

    private final void addSystemLangToGlobalProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212450470")) {
            iSurgeon.surgeon$dispatch("1212450470", new Object[]{this});
            return;
        }
        try {
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("_systemLang", tg0.i.i() + '_' + tg0.e.q().t());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onExcute$lambda$0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-203754261") ? (String) iSurgeon.surgeon$dispatch("-203754261", new Object[0]) : tg0.i.e().getAppLanguage();
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227571085")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1227571085", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55637522")) {
            iSurgeon.surgeon$dispatch("55637522", new Object[]{this, app, params});
            return;
        }
        tf0.d.c();
        try {
            AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
            com.aliexpress.module.launcher.monitor.d.a.a.getClass();
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__firstInstall", android.taobao.windvane.connect.b.b ? "1" : "0");
        } catch (Exception unused) {
        }
        addCountryCodeInUT();
        ke.i.q = new w();
        addDeviceInfoToGlobalProperty();
        addSystemLangToGlobalProperty();
        addLaunchStatusToGlobalProperty();
    }
}
