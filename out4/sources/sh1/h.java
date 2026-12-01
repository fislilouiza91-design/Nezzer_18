package sh1;

import com.aliexpress.module.payment.permission.CameraPermissionDispatcher;
import java.util.Iterator;
import nh1.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class h implements uh1.a.InterfaceC0132a, androidx.activity.result.a {
    public final /* synthetic */ Object a;

    public void c(Object obj) {
        Runnable runnable;
        Boolean bool = (Boolean) obj;
        CameraPermissionDispatcher cameraPermissionDispatcher = (CameraPermissionDispatcher) this.a;
        kotlin.jvm.internal.i.f(cameraPermissionDispatcher, "this$0");
        kotlin.jvm.internal.i.e(bool, "result");
        if (bool.booleanValue() && (runnable = cameraPermissionDispatcher.c) != null) {
            runnable.run();
        }
        cameraPermissionDispatcher.c = null;
    }

    @Override // uh1.a.InterfaceC0132a
    public Object execute() {
        i iVar = (i) this.a;
        Iterator<s> it = iVar.b.q().iterator();
        while (it.hasNext()) {
            iVar.c.a(it.next(), 1);
        }
        return null;
    }
}
