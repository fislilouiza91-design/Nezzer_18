package com.aliexpress.app.optimize.startup.tasks;

import android.app.Activity;
import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.tasks.InitWindVaneNoUcCoreAsync;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module.push.service.NotificationServiceImpl;
import d61.b;
import d61.d;
import d61.e;
import d61.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitWindVaneNoUcCoreAsync;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitWindVaneNoUcCoreAsync extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitWindVaneNoUcCoreAsync";

    public InitWindVaneNoUcCoreAsync() {
        super(TAG);
        shouldRunImmediately(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l onExcute$lambda$0(Application application, HashMap map, f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848056152")) {
            return (l) iSurgeon.surgeon$dispatch("-848056152", new Object[]{application, map, bVar});
        }
        new InitWindVaneNoUcCore().run(application, map);
        return l.a;
    }

    public void onExcute(@Nullable final Application app, @Nullable final HashMap<String, Object> params) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784511605")) {
            iSurgeon.surgeon$dispatch("1784511605", new Object[]{this, app, params});
        } else {
            e.b().c(new f.a() { // from class: ca0.c
                public final Object run(f.b bVar) {
                    switch (i) {
                        case 0:
                            return InitWindVaneNoUcCoreAsync.onExcute$lambda$0((Application) app, (HashMap) params, (f.e) bVar);
                        default:
                            return NotificationServiceImpl.1.a((Activity) app, (NotificationServiceImpl) params, (f.e) bVar);
                    }
                }
            }, (b) null, d.a.e);
        }
    }
}
