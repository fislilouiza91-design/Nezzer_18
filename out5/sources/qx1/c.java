package qx1;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements f {
    @Override // qx1.f
    public final void a(ResponseSource responseSource, Handler handler, ExecutorService executorService) {
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("mtopsdk.EmptyCacheParser", null, "[parse]EmptyCacheParser parse called");
        }
    }
}
