package by1;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b implements c, d {
    public static volatile boolean e;
    public static volatile boolean f;
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public final cy1.a a;
    public final Context b;
    public Future c;
    public final String d;

    public b(cy1.a aVar, Context context) {
        this.a = aVar;
        if (aVar != null) {
            this.d = aVar.e;
        }
        this.b = context;
        if (context != null) {
            boolean z = false;
            if (g.compareAndSet(false, true)) {
                f = mtopsdk.common.util.c.d(context);
                context = context == null ? mtopsdk.common.util.c.b() : context;
                if (context == null) {
                    TBSdkLog.d("mtopsdk.MtopUtils", null, "[isAppOpenMock] context is null!");
                } else {
                    try {
                        byte[] bArrG = mtopsdk.common.util.c.g(context.getFilesDir().getCanonicalPath() + "/mock/openMock.json");
                        if (bArrG != null) {
                            try {
                                z = new JSONObject(new String(bArrG)).getBoolean("openMock");
                            } catch (Exception e2) {
                                TBSdkLog.e("mtopsdk.MtopUtils", null, "[isAppOpenMock]parse openMock flag error in isOpenMock.json .", e2);
                            }
                        }
                    } catch (IOException e3) {
                        TBSdkLog.e("mtopsdk.MtopUtils", null, "[isAppOpenMock] parse ExternalFilesDir/mock/openMock.json filePath error.", e3);
                    }
                }
                e = z;
                TBSdkLog.g("mtopsdk.AbstractCallImpl", this.d, "isDebugApk=" + f + ",isOpenMock=" + e);
            }
        }
    }

    public final void c() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.AbstractCallImpl", null, "try to cancel call.");
        }
        Future future = this.c;
        if (future != null) {
            future.cancel(true);
        }
    }
}
