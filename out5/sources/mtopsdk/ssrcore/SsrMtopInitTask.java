package mtopsdk.ssrcore;

import android.content.Context;
import androidx.annotation.Keep;
import com.aidc.immortal.b;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import hy1.g;
import java.util.Objects;
import mtopsdk.common.util.TBSdkLog;
import ux1.a;
import vx1.c;
import zx1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class SsrMtopInitTask implements a {
    private static final String TAG = "ssr.SsrMtopInitTask";

    @Override // ux1.a
    public void executeCoreTask(tx1.a aVar) {
        b bVar = new b();
        boolean z = TBSdkLog.a;
        try {
            TBSdkLog.e = bVar;
        } catch (Throwable unused) {
        }
        Objects.toString(bVar);
        String str = aVar.a;
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, str + " [executeSsrCoreTask]MtopSDK initcore start. ");
        }
        try {
            if (aVar.r == null) {
                aVar.r = new e();
            }
            aVar.t = new c();
            mtopsdk.xstate.b.c(aVar.e);
            mtopsdk.xstate.b.f(str, MtopJSBridge.MtopJSParam.TTID, aVar.k);
            aVar.t.a(aVar.k);
            ey1.b bVar2 = aVar.j;
            if (bVar2 == null) {
                bVar2 = new ey1.b();
            }
            bVar2.l(aVar);
            aVar.j = bVar2;
            if (c3.d(aVar.h)) {
                aVar.h = bVar2.f(aVar.i, null);
            }
            aVar.E = new g();
            if (aVar.C == null) {
                Context context = aVar.e;
                ly1.b bVar3 = new ly1.b();
                bVar3.a = context;
                aVar.C = bVar3;
            }
        } catch (Throwable th) {
            TBSdkLog.e(TAG, null, str + " [executeInitCoreTask]MtopSDK initCore error", th);
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, null, str + " [executeInitCoreTask]MtopSDK initCore end");
        }
    }

    @Override // ux1.a
    public void executeExtraTask(tx1.a aVar) {
    }
}
