package by1;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b implements c, d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f6184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f6185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f6186g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cy1.a f6187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Future f6189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6190d;

    public b(cy1.a aVar, Context context) {
        this.f6187a = aVar;
        if (aVar != null) {
            this.f6190d = aVar.f50536e;
        }
        this.f6188b = context;
        if (context != null) {
            boolean z12 = false;
            if (f6186g.compareAndSet(false, true)) {
                f6185f = mtopsdk.common.util.c.d(context);
                context = context == null ? mtopsdk.common.util.c.b() : context;
                if (context == null) {
                    TBSdkLog.d("mtopsdk.MtopUtils", null, "[isAppOpenMock] context is null!");
                } else {
                    try {
                        byte[] bArrG = mtopsdk.common.util.c.g(context.getFilesDir().getCanonicalPath() + "/mock/openMock.json");
                        if (bArrG != null) {
                            try {
                                z12 = new JSONObject(new String(bArrG)).getBoolean("openMock");
                            } catch (Exception e12) {
                                TBSdkLog.e("mtopsdk.MtopUtils", null, "[isAppOpenMock]parse openMock flag error in isOpenMock.json .", e12);
                            }
                        }
                    } catch (IOException e13) {
                        TBSdkLog.e("mtopsdk.MtopUtils", null, "[isAppOpenMock] parse ExternalFilesDir/mock/openMock.json filePath error.", e13);
                    }
                }
                f6184e = z12;
                TBSdkLog.g("mtopsdk.AbstractCallImpl", this.f6190d, "isDebugApk=" + f6185f + ",isOpenMock=" + f6184e);
            }
        }
    }

    public final void c() {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.AbstractCallImpl", null, "try to cancel call.");
        }
        Future future = this.f6189c;
        if (future != null) {
            future.cancel(true);
        }
    }
}
