package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.uploader.export.UploaderGlobal;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitAppConfigManager;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitAppConfigManager extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "AppConfigManager";

    public InitAppConfigManager() {
        super(TAG);
        shouldRunImmediately(true);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150008057")) {
            iSurgeon.surgeon$dispatch("-1150008057", new Object[]{this, app, params});
            return;
        }
        on0.b.e();
        if (app != null) {
            za0.g gVar = (za0.g) za0.k.d(za0.g.class);
            if (!gVar.v()) {
                i = 0;
            } else if (gVar.n()) {
                i = 1;
            } else if (gVar.i()) {
                i = 2;
            } else {
                i = 0;
            }
            Context applicationContext = app.getApplicationContext();
            Context context = UploaderGlobal.a;
            if (applicationContext != null) {
                UploaderGlobal.a = applicationContext.getApplicationContext();
            }
            if (q31.b.c()) {
                UploaderGlobal.c(new hu1.a(0, um.a.a, "arup-m.aliexpress.com", InitSecurityBridge.BLANK_STRING));
                UploaderGlobal.c(new hu1.a(1, um.a.a, "arup-wapa.aliexpress.com", InitSecurityBridge.BLANK_STRING));
                UploaderGlobal.c(new hu1.a(2, um.a.b, "arup-wapa.aliexpress.com", InitSecurityBridge.BLANK_STRING));
            } else {
                UploaderGlobal.b(0, um.a.a);
                UploaderGlobal.b(2, um.a.b);
                UploaderGlobal.b(1, um.a.a);
            }
            su1.b bVar = new su1.b(app.getApplicationContext());
            bVar.c = i;
            UploaderGlobal.a(new su1.a(app.getApplicationContext(), bVar));
        }
    }
}
