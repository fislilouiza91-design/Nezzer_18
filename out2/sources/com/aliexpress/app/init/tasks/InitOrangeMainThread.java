package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.config.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitOrangeMainThread;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitOrangeMainThread extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "OrangeMainThread";

    public static final class b implements kv.a.InterfaceC0155a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final AtomicBoolean a = new AtomicBoolean(false);
        public final /* synthetic */ Application b;

        public b(Application application) {
            this.b = application;
        }

        @Override // kv.a.InterfaceC0155a
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1010694421")) {
                iSurgeon.surgeon$dispatch("-1010694421", new Object[]{this});
                return;
            }
            if (this.a.getAndSet(true)) {
                return;
            }
            com.aliexpress.android.aeflash.utils.e.a.a(InitOrangeMainThread.TAG, " on enter SafemodeActivity: Init Network");
            InitNetwork.Companion companion = InitNetwork.INSTANCE;
            EnvConfig envConfigB = companion.b();
            boolean zC = companion.c();
            Application application = this.b;
            com.alibaba.aliexpress.gundam.init.b.f(application, envConfigB, zC, com.aliexpress.service.utils.u.a(application));
        }
    }

    public InitOrangeMainThread() {
        super(TAG);
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172274623")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-172274623", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067730016")) {
            iSurgeon.surgeon$dispatch("2067730016", new Object[]{this, app, params});
        } else {
            zg0.f.a();
            kv.a.a.b(new b(app));
        }
    }
}
