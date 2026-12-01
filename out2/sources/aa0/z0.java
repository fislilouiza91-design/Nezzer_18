package aa0;

import androidx.work.InitializationExceptionHandler;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class z0 implements InitializationExceptionHandler, xi1.c {
    public static String b(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String c(StringBuilder sb, String str, boolean z) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public void a(xi1.g gVar) {
        kotlin.jvm.internal.i.f(gVar, "task");
        kotlin.jvm.internal.i.l(com.alibaba.aliexpress.featuremanager.a0.d(gVar), "checkForActiveDownloads.onTaskComplete, task: ");
        if (gVar.o()) {
            for (com.google.android.play.core.splitinstall.d dVar : (List) gVar.k()) {
                kotlin.jvm.internal.i.e(dVar, "state");
                kotlin.jvm.internal.i.l(com.alibaba.aliexpress.featuremanager.a0.b(dVar), "\tstate: ");
            }
        }
    }

    public void handleException(Throwable th) {
        a1.a(th);
    }
}
