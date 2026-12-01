package aa0;

import androidx.work.InitializationExceptionHandler;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class z0 implements InitializationExceptionHandler, xi1.c {
    public static String b(StringBuilder sb2, String str, char c12) {
        sb2.append(str);
        sb2.append(c12);
        return sb2.toString();
    }

    public static String c(StringBuilder sb2, String str, boolean z12) {
        sb2.append(z12);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // xi1.c
    public void a(xi1.g task) {
        kotlin.jvm.internal.i.f(task, "task");
        kotlin.jvm.internal.i.l(com.alibaba.aliexpress.featuremanager.a0.d(task), "checkForActiveDownloads.onTaskComplete, task: ");
        if (task.o()) {
            for (com.google.android.play.core.splitinstall.d state : (List) task.k()) {
                kotlin.jvm.internal.i.e(state, "state");
                kotlin.jvm.internal.i.l(com.alibaba.aliexpress.featuremanager.a0.b(state), "\tstate: ");
            }
        }
    }

    @Override // androidx.work.InitializationExceptionHandler
    public void handleException(Throwable th2) {
        a1.a(th2);
    }
}
