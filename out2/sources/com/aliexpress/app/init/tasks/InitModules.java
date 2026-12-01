package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.monitor.util.PerfTracer;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitModules;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitModules extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "LoadModules";

    public InitModules() {
        super(TAG);
        shouldRunImmediately(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.l onExcute$lambda$1$lambda$0(Application application, d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385327750")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("385327750", new Object[]{application, bVar});
        }
        PerfTracer.TimeRecord timeRecordB = PerfTracer.b("execute allBaseModule");
        za0.g gVar = (za0.g) za0.k.d(za0.g.class);
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        kotlin.jvm.internal.i.e(launchRuntime, "getLaunchRuntime(...)");
        com.alibaba.droid.ripper.d dVar = com.alibaba.droid.ripper.d.f;
        launchRuntime.getStartTime();
        boolean zV = gVar.v();
        com.alibaba.droid.ripper.e eVar = new com.alibaba.droid.ripper.e();
        eVar.a = zV;
        dVar.c = eVar;
        dVar.b(application);
        PerfTracer.a(timeRecordB);
        com.aliexpress.module.launcher.monitor.util.a.d("InitModules", "allBaseModule" + dVar.c(), new Object[0]);
        return kotlin.l.a;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356342610")) {
            iSurgeon.surgeon$dispatch("-356342610", new Object[]{this, app, params});
        } else if (app != null) {
            d61.e.b().b(new com.alibaba.aliexpresshd.home.ui.n(app));
        }
    }
}
