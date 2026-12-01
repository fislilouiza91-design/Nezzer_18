package ny1;

import android.os.Handler;
import android.text.TextUtils;
import com.taobao.mtop.SsrResponse;
import gy1.g;
import gy1.h;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.e;
import mtopsdk.ssrcore.callback.SsrFinishEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: ny1.a$a, reason: collision with other inner class name */
    public static class RunnableC0133a implements Runnable {
        public final /* synthetic */ g a;
        public final /* synthetic */ SsrResponse b;
        public final /* synthetic */ SsrFinishEvent c;

        public RunnableC0133a(g gVar, SsrResponse ssrResponse, SsrFinishEvent ssrFinishEvent) {
            this.a = gVar;
            this.b = ssrResponse;
            this.c = ssrFinishEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g gVar = this.a;
            gVar.d.M = fx1.a.a("x-s-traceid", gVar.f.headers);
            gVar.d.N = fx1.a.a("eagleeye-traceid", gVar.f.headers);
            gy1.b bVar = gVar.d;
            SsrResponse ssrResponse = this.b;
            bVar.q = ssrResponse.code;
            bVar.r = ssrResponse.netErrorCode;
            if (TextUtils.isEmpty(ssrResponse.retCode)) {
                String strA = fx1.a.a("x-sec-reason", ssrResponse.headers);
                if (!TextUtils.isEmpty(strA)) {
                    gVar.d.s = strA;
                }
            } else {
                gVar.d.s = ssrResponse.retCode;
            }
            gy1.b bVar2 = gVar.d;
            bVar2.E = System.currentTimeMillis();
            h.a(bVar2.P, "bizRspCbDispatch", "");
            gVar.d.u = 1;
            gVar.k.onFinish(this.c);
            TBSdkLog.d("ssr.SsrFilterUtils", gVar.b, "[handleExceptionCallBack].code=" + ssrResponse.code + ", retCode = " + ssrResponse.retCode + ", msg = " + ssrResponse.message);
            gVar.d.f();
        }
    }

    public static void a(hy1.g gVar, g gVar2) {
        if (gVar == null) {
            gVar2.f = new SsrResponse.Builder().code(417).netErrorCode(417).retCode("SSRE_MTOPSDK_INIT_ERROR").message("MTOPSDK初始化失败").build();
            b(gVar2);
        }
    }

    public static void b(g gVar) {
        try {
            SsrResponse ssrResponse = gVar.f;
            if (ssrResponse != null) {
                if (gVar.k != null) {
                    SsrFinishEvent ssrFinishEvent = new SsrFinishEvent(ssrResponse);
                    ssrFinishEvent.statistics = gVar.d;
                    RunnableC0133a runnableC0133a = new RunnableC0133a(gVar, ssrResponse, ssrFinishEvent);
                    Handler handler = gVar.a.handler;
                    gVar.b.getClass();
                    c(handler, runnableC0133a);
                }
            }
        } catch (Throwable th) {
            TBSdkLog.e("ssr.SsrFilterUtils", gVar.b, "[handleExceptionCallBack]", th);
        }
    }

    public static void c(Handler handler, Runnable runnable) {
        if (handler != null) {
            handler.post(runnable);
            return;
        }
        try {
            if (e.d == null) {
                synchronized (e.class) {
                    try {
                        if (e.d == null) {
                            e.d = e.a(1, 1, e.d(), 0, new e.a("SsrCallbackPool"));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            e.d.submit(runnable);
        } catch (Throwable th2) {
            anet.channel.session.h.e(th2, new StringBuilder("[submitSsrCallbackTask]submit runnable to SSR Callback ThreadPool error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
        }
    }
}
