package u90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.task.service.ITaskCenterService;
import java.util.HashMap;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();

    public final void a(@Nullable android.taobao.windvane.webview.h hVar, @Nullable String str) {
        Object obj;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272716600")) {
            iSurgeon.surgeon$dispatch("-272716600", new Object[]{this, hVar, str});
            return;
        }
        if (str == null || !w.u(str, "task_instance_id", false)) {
            return;
        }
        try {
            ITaskCenterService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ITaskCenterService.class);
            HashMap<String, String> mapC = com.aliexpress.common.util.j.c(str);
            kotlin.jvm.internal.i.e(mapC, "getParams(...)");
            if (serviceInstance != null) {
                if (hVar == null) {
                    z = false;
                }
                if (serviceInstance.shouldShowTaskIcon(str, mapC, z)) {
                    serviceInstance.initTaskIcon(str, mapC);
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
