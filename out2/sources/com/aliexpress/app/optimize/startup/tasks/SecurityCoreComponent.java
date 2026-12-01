package com.aliexpress.app.optimize.startup.tasks;

import aa0.s0;
import android.app.Application;
import com.alibaba.aliexpress.gundam.init.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.tasks.SecurityCoreComponent;
import com.aliexpress.module.launcher.monitor.util.a;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import d61.d;
import d61.e;
import d61.f;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u000e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/SecurityCoreComponent;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecurityCoreComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurityCoreComponent.kt\ncom/aliexpress/app/optimize/startup/tasks/SecurityCoreComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class SecurityCoreComponent extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "SecurityCoreComponent";

    public SecurityCoreComponent() {
        super(TAG);
        shouldRunImmediately(true);
    }

    private final void init(Application app) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498031709")) {
            iSurgeon.surgeon$dispatch("-498031709", new Object[]{this, app});
            return;
        }
        if (app != null) {
            s0.a.b(app);
        }
        if (b.o()) {
            a.c(TAG, "NetworkInitHelper.willInitMtopNow true, return", new Object[0]);
        } else if (app != null) {
            s0.a.c(app);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l onExcute$lambda$0(SecurityCoreComponent securityCoreComponent, Application application, f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110040462")) {
            return (l) iSurgeon.surgeon$dispatch("-110040462", new Object[]{securityCoreComponent, application, bVar});
        }
        securityCoreComponent.init(application);
        return l.a;
    }

    public void onExcute(@Nullable final Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020700725")) {
            iSurgeon.surgeon$dispatch("-1020700725", new Object[]{this, app, params});
        } else {
            e.b().c(new f.a() { // from class: ca0.d
                public Object run(f.b bVar) {
                    return SecurityCoreComponent.onExcute$lambda$0((SecurityCoreComponent) this, (Application) app, (f.e) bVar);
                }
            }, (d61.b) null, d.a.c);
        }
    }
}
