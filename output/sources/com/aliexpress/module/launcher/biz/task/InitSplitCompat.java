package com.aliexpress.module.launcher.biz.task;

import android.app.Application;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeOneTimeTask;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Deprecated(message = "Useless")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/module/launcher/biz/task/InitSplitCompat;", "Lcom/aliexpress/module/launcher/task/AeOneTimeTask;", "<init>", "()V", "Landroid/app/Application;", "application", "Ljava/util/HashMap;", "", "", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "module-launcher-biz_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InitSplitCompat extends AeOneTimeTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitSplitCompat";

    public InitSplitCompat() {
        super("InitSplitCompat");
        shouldRunImmediately(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onExcute$lambda-0, reason: not valid java name */
    public static final boolean m109onExcute$lambda0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920652202")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("920652202", new Object[0])).booleanValue();
        }
        dh.s.f51308a.a(true);
        return false;
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85049162")) {
            iSurgeon.surgeon$dispatch("85049162", new Object[]{this, application, params});
            return;
        }
        qr0.l lVarO = tr0.a.f69625a.o();
        if ((lVarO != null && lVarO.u()) || !com.aliexpress.service.utils.u.a(application)) {
            return;
        }
        Looper.getMainLooper().getQueue().addIdleHandler(new r());
    }
}
