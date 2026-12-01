package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitNav;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitNav extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "Nav";

    public InitNav() {
        super(TAG);
        shouldRunImmediately(true);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472712082")) {
            iSurgeon.surgeon$dispatch("472712082", new Object[]{this, app, params});
            return;
        }
        Nav.s(new u90.i());
        Nav.r(new u90.f(app));
        Nav.n(new u90.h());
        Nav.n(new u90.j());
        Nav.n(new u90.l());
        Nav.n(new u90.a());
        Nav.q(new s90.a());
        Nav.t(new s90.i());
        com.aliexpress.module.navigation.t.h().a();
        com.aliexpress.module.navigation.t.h().b("^/(s/|)item/[0-9]+\\.html$");
        com.aliexpress.module.navigation.t.h().b("^/(s/|)s/aidetail/[0-9]+\\.html$");
        if (app != null) {
            com.alibaba.aliexpress.featuremanager.p pVarA = com.alibaba.aliexpress.featuremanager.p.n.a(app);
            String string = app.getString(2131887874);
            kotlin.jvm.internal.i.e(string, "getString(...)");
            com.alibaba.aliexpress.featuremanager.f fVar = new com.alibaba.aliexpress.featuremanager.f("spain", string);
            LinkedHashMap linkedHashMap = pVarA.g;
            linkedHashMap.put("spain", fVar);
            String string2 = app.getString(2131887871);
            kotlin.jvm.internal.i.e(string2, "getString(...)");
            linkedHashMap.put("korea", new com.alibaba.aliexpress.featuremanager.f("korea", string2));
            String string3 = app.getString(2131887872);
            kotlin.jvm.internal.i.e(string3, "getString(...)");
            linkedHashMap.put("middleeast", new com.alibaba.aliexpress.featuremanager.f("middleeast", string3));
        }
    }
}
