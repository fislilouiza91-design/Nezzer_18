package jy1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.g0;
import gy1.f;
import gy1.h;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.common.util.c;
import mtopsdk.mtop.util.e;
import mtopsdk.ssrcore.callback.SsrFinishEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends Handler {
    public static volatile a a;

    public static Handler a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String str;
        gy1.b bVar;
        gy1.b.C0072b c0072bE;
        long jC;
        f fVar;
        f fVar2;
        b bVar2 = (b) message.obj;
        if (bVar2 == null) {
            TBSdkLog.d("ssr.SsrHandlerMgr", "", "SsrHandlerMgr is null");
            return;
        }
        f fVar3 = bVar2.b;
        if (fVar3 != null) {
            str = fVar3.c;
            if (fVar3.i) {
                TBSdkLog.g("ssr.SsrHandlerMgr", str, "The request of SsrBusiness is cancelled.");
                return;
            }
        } else {
            str = "";
        }
        int i = message.what;
        if (i == 0 && (fVar2 = bVar2.b) != null) {
            fVar2.d(bVar2.d, bVar2.e, bVar2.f);
            message.obj = null;
            return;
        }
        if (i == 1 && (fVar = bVar2.b) != null) {
            fVar.c(bVar2.d, bVar2.g);
            message.obj = null;
            return;
        }
        if (i == 2) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("ssr.SsrHandlerMgr", str, "onReceive: ON_FINISHED.");
            }
            SsrFinishEvent ssrFinishEvent = bVar2.a;
            if (g0.b(ssrFinishEvent)) {
                bVar = ssrFinishEvent.statistics;
                c0072bE = bVar != null ? bVar.e() : null;
            } else {
                bVar = null;
                c0072bE = null;
            }
            if (c0072bE != null) {
                bVar.getClass();
                jC = gy1.b.c();
                bVar.F = System.currentTimeMillis();
                h.a(bVar.P, "bizRspCbStart", "");
            } else {
                jC = 0;
            }
            bVar2.b.b(bVar2.c);
            if (c0072bE != null) {
                bVar.getClass();
                c0072bE.c = gy1.b.c() - jC;
                bVar.G = System.currentTimeMillis();
                h.a(bVar.P, "bizRspCbEnd", "");
            }
            if (bVar != null) {
                bVar.a = true;
                if (c.f()) {
                    e.h(new gy1.c(bVar, 0));
                } else {
                    bVar.d();
                }
                bVar.b();
            }
        }
        message.obj = null;
    }
}
