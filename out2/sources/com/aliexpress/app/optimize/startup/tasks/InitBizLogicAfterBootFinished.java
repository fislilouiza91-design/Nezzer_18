package com.aliexpress.app.optimize.startup.tasks;

import aa0.q;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.monitor.util.a;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.l;
import com.taobao.orange.service.OrangeApiService;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0010\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2&\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u0001`\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitBizLogicAfterBootFinished;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/l;", "enableOrangeApiService", "(Landroid/content/Context;)V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitBizLogicAfterBootFinished extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitBizLogicAfterBootFinished";

    public InitBizLogicAfterBootFinished() {
        super(TAG);
    }

    private final void enableOrangeApiService(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533263407")) {
            iSurgeon.surgeon$dispatch("533263407", new Object[]{this, context});
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                ComponentName componentName = new ComponentName(context, (Class<?>) OrangeApiService.class);
                if (context.getPackageManager().getComponentEnabledSetting(componentName) == 2) {
                    context.getPackageManager().setComponentEnabledSetting(componentName, 0, 1);
                    a.b(TAG, "enableOrangeApiService success", new Object[0]);
                }
            } catch (Throwable th) {
                l.b(TAG, "enableOrangeApiService occur error", th, new Object[0]);
            }
        }
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-901599004")) {
            iSurgeon.surgeon$dispatch("-901599004", new Object[]{this, app, params});
            return;
        }
        boolean zHasOpenActivity = BaseApplication.hasOpenActivity();
        a.b(TAG, "hasUiOpened: %s", new Object[]{Boolean.valueOf(zHasOpenActivity)});
        if (zHasOpenActivity) {
            q.a.a(app);
        }
        if (!StartupAB.G().k() || app == null) {
            return;
        }
        enableOrangeApiService(app);
    }
}
