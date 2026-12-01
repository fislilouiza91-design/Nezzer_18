package com.aliexpress.app.optimize.startup.tasks;

import android.app.Application;
import com.alibaba.droid.ripper.d;
import com.alibaba.droid.ripper.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.nav.AIDetailPreRequestModule;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.init.FrameworkConfigModule;
import com.aliexpress.module.addon.anc.biz.components.recommend.grid.data.AddOnModule;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module.membercenter.init.MemberCenterConfigModule;
import com.aliexpress.module.placeorder.service.internal.preload.PlaceOrderModule;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import za0.g;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitRipperModule;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitRipperModule extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitRipperModule";

    public InitRipperModule() {
        super(TAG);
        shouldRunImmediately(true);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643938973")) {
            iSurgeon.surgeon$dispatch("1643938973", new Object[]{this, app, params});
            return;
        }
        g gVar = (g) k.d(g.class);
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        i.e(launchRuntime, "getLaunchRuntime(...)");
        d dVar = d.f;
        launchRuntime.getStartTime();
        boolean zV = gVar.v();
        e eVar = new e();
        eVar.a = zV;
        dVar.c = eVar;
        d.h = true;
        try {
            dVar.a(new AddOnModule());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        try {
            dVar.a(new FrameworkConfigModule());
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        try {
            dVar.a(new MemberCenterConfigModule());
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
        try {
            dVar.a(new PlaceOrderModule());
            Result.constructor-impl(l.a);
        } catch (Throwable th4) {
            Result.constructor-impl(kotlin.g.a(th4));
        }
        try {
            dVar.a(new AIDetailPreRequestModule());
            Result.constructor-impl(l.a);
        } catch (Throwable th5) {
            Result.constructor-impl(kotlin.g.a(th5));
        }
    }
}
