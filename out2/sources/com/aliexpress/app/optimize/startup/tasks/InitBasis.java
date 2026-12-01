package com.aliexpress.app.optimize.startup.tasks;

import aa0.o;
import aa0.p;
import android.app.Application;
import anet.channel.b;
import cj0.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitRipper;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.utils.u;
import dh0.f;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitBasis;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitBasis extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitBasis";

    public InitBasis() {
        super(TAG);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "465052283")) {
            iSurgeon.surgeon$dispatch("465052283", new Object[]{this, app, params});
            return;
        }
        b.p3();
        a.a(app, u.a(app));
        int i = ie.a.a;
        o.a.a(app, params);
        p.a.a(app, params);
        EventCenter.b().c(app);
        xi0.a.a(u.a(app));
        LanguageUtil.setAppLanageManager(i.e());
        new InitRipper().run(app, params);
        new InitAVFS().run(app, params);
        f.c();
    }
}
