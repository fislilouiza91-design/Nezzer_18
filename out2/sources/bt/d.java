package bt;

import android.app.Activity;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.INotificationService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public final void a(@Nullable Context context) {
        INotificationService serviceInstance;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515018641")) {
            iSurgeon.surgeon$dispatch("-1515018641", new Object[]{this, context, null});
        } else {
            if (!(context instanceof Activity) || (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class)) == null) {
                return;
            }
            serviceInstance.gotoPermissionSetting((Activity) context);
        }
    }
}
