package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.module.home.service.HomeEventConst;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.eventcenter.EventCenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitHomeFlowTask;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", "", "", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInitHomeFlowTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitHomeFlowTask.kt\ncom/aliexpress/app/init/tasks/InitHomeFlowTask\n+ 2 HomeFlowLog.kt\ncom/aliexpress/android/home/base/monitor/HomeFlowLog\n*L\n1#1,85:1\n31#2,8:86\n*S KotlinDebug\n*F\n+ 1 InitHomeFlowTask.kt\ncom/aliexpress/app/init/tasks/InitHomeFlowTask\n*L\n51#1:86,8\n*E\n"})
public final class InitHomeFlowTask extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "HomeFlowTask";

    public InitHomeFlowTask() {
        super("HomeFlowTask");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54498072")) {
            iSurgeon.surgeon$dispatch("-54498072", new Object[0]);
            return;
        }
        IHomeService iHomeService = (IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        if (iHomeService != null) {
            iHomeService.recordSendHomeUiInteractiveNoDelayEvent();
        }
        b.b.b(HomeEventConst.HOME_UI_INTERACTIVE_NO_DELAY_EVENT, 100, EventCenter.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54438490")) {
            iSurgeon.surgeon$dispatch("-54438490", new Object[0]);
            return;
        }
        o40.h hVar = o40.h.f63776a;
        String strC0 = o40.j.f63780a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": home flow task post delay 1000ms "));
            if (hVar.d()) {
                hVar.a().add("home flow task post delay 1000ms ");
            }
        }
        b.b.b(HomeEventConst.HOME_EVENT_UI_RENDER_DELAY_1000_EVENT, 1002, EventCenter.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$3(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686623889")) {
            iSurgeon.surgeon$dispatch("-1686623889", new Object[]{Boolean.valueOf(z12)});
            return;
        }
        if (!z12) {
            com.aliexpress.component.monitor.launch.a.f26396a.e();
        }
        b.b.b(HomeEventConst.HOME_EVENT_UI_INTERACTIVE_EVENT, 1001, EventCenter.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$4() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54378908")) {
            iSurgeon.surgeon$dispatch("-54378908", new Object[0]);
        } else {
            g.a();
        }
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        int i12 = 0;
        int i13 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296190817")) {
            iSurgeon.surgeon$dispatch("-296190817", new Object[]{this, app, params});
            return;
        }
        if (app == null) {
            return;
        }
        final boolean zI = x40.c.f72747a.i("optInteractiveTime", true);
        if (zI) {
            com.aliexpress.component.monitor.launch.a.f26396a.e();
        }
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new d());
        handler.postDelayed(new cd0.e(i13), 1000L);
        handler.postDelayed(new Runnable() { // from class: com.aliexpress.app.init.tasks.e
            @Override // java.lang.Runnable
            public final void run() {
                InitHomeFlowTask.onExcute$lambda$3(zI);
            }
        }, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        handler.postDelayed(new f(i12), 5000L);
    }
}
