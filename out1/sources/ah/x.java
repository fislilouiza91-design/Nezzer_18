package ah;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.app.BaseApplication;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x implements BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f121a;

    public x(Application application) {
        this.f121a = application;
    }

    public final void onApplicationEnterBackground(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251246579")) {
            iSurgeon.surgeon$dispatch("251246579", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "application");
        sf.a.a("TrackNotificationSettingHelper", "onApplicationEnterBackground,process:" + ((Object) com.aliexpress.service.utils.u.c(application)) + ",thread:" + ((Object) Thread.currentThread().getName()));
        dh.a.b("exit");
    }

    public final void onApplicationEnterForeground(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236030600")) {
            iSurgeon.surgeon$dispatch("236030600", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "application");
        Application application2 = this.f121a;
        try {
            y.c(application2);
            y.b(application2);
            sf.a.a("TrackNotificationSettingHelper", "onApplicationEnterForeground,process:" + ((Object) com.aliexpress.service.utils.u.c(application)) + ",thread:" + ((Object) Thread.currentThread().getName()));
            dh.a.b("enter");
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
