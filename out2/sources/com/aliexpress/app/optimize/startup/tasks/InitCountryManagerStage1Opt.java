package com.aliexpress.app.optimize.startup.tasks;

import a01.d;
import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.monitor.util.PerfTracer;
import com.aliexpress.module.launcher.monitor.util.a;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitCountryManagerStage1Opt;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitCountryManagerStage1Opt extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitCountryManagerStage1Opt";

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-109905241")) {
                iSurgeon.surgeon$dispatch("-109905241", new Object[]{this});
            } else {
                a.c(InitCountryManagerStage1Opt.TAG, "CountryManager, initStage1Sync, onLocalGet", new Object[0]);
            }
        }
    }

    public InitCountryManagerStage1Opt() {
        super(TAG);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278689712")) {
            iSurgeon.surgeon$dispatch("-278689712", new Object[]{this, app, params});
            return;
        }
        PerfTracer.TimeRecord timeRecordB = PerfTracer.b("CountryManager initStage1Sync");
        e.q().A(app, new b());
        PerfTracer.a(timeRecordB);
        PerfTracer.TimeRecord timeRecordB2 = PerfTracer.b("SilentSwitchLogic.silentSwitchShipTo");
        d.a.f();
        PerfTracer.a(timeRecordB2);
        String countryCode = ((za0.e) k.d(za0.e.class)).getCountryCode();
        i.e(countryCode, "getCountryCode(...)");
        String lowerCase = countryCode.toLowerCase(Locale.ROOT);
        i.e(lowerCase, "toLowerCase(...)");
        com.aliexpress.android.countryregion.sdk.a.a().e(lowerCase);
    }
}
