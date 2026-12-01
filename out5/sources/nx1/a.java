package nx1;

import android.os.Handler;
import com.braintreepayments.api.c3;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.concurrent.ExecutorService;
import jx1.c;
import lx1.h;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopCallback$MtopStreamListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.e;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public static final c a = new c();
    public static final h b = new h();

    /* JADX INFO: renamed from: nx1.a$a, reason: collision with other inner class name */
    public static class RunnableC0132a implements Runnable {
        public final /* synthetic */ hx1.a a;
        public final /* synthetic */ MtopResponse b;
        public final /* synthetic */ MtopFinishEvent c;

        public RunnableC0132a(hx1.a aVar, MtopResponse mtopResponse, MtopFinishEvent mtopFinishEvent) {
            this.a = aVar;
            this.b = mtopResponse;
            this.c = mtopFinishEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MtopResponse mtopResponse = this.b;
            hx1.a aVar = this.a;
            try {
                aVar.g.i1 = fx1.a.a("x-s-traceid", mtopResponse.getHeaderFields());
                aVar.g.j1 = fx1.a.a("eagleeye-traceid", mtopResponse.getHeaderFields());
                aVar.g.t = mtopResponse.getResponseCode();
                aVar.g.u = mtopResponse.getNetErrorCode();
                aVar.g.v = mtopResponse.getRetCode();
                aVar.g.y = mtopResponse.getMappingCode();
                if (mtopResponse.isApiSuccess()) {
                    f fVar = aVar.g;
                    if (3 == fVar.p) {
                        fVar.t = MsgSubType.userToken;
                        fVar.u = MsgSubType.userToken;
                    }
                }
                boolean z = aVar.n instanceof MtopBusiness;
                if (!z) {
                    mtopsdk.mtop.util.c.d(aVar.g);
                }
                b bVar = aVar.e;
                boolean z2 = bVar instanceof MtopCallback$MtopFinishListener;
                MtopFinishEvent mtopFinishEvent = this.c;
                if (z2) {
                    ((MtopCallback$MtopFinishListener) bVar).onFinished(mtopFinishEvent, aVar.d.reqContext);
                } else {
                    ((MtopCallback$MtopStreamListener) bVar).onFinish(mtopFinishEvent, aVar.d.reqContext);
                }
                aVar.g.j();
                if (z) {
                    return;
                }
                mtopsdk.mtop.util.c.c(aVar.g);
                aVar.g.b();
            } catch (Exception unused) {
            }
        }
    }

    public static void a(mx1.b bVar, hx1.a aVar) {
        if (bVar == null) {
            MtopResponse mtopResponse = new MtopResponse("ANDROID_SYS_MTOPSDK_INIT_ERROR", "MTOPSDK初始化失败");
            MtopRequest mtopRequest = aVar.b;
            if (mtopRequest != null) {
                mtopResponse.setApi(mtopRequest.getApiName());
                mtopResponse.setV(aVar.b.getVersion());
            }
            aVar.c = mtopResponse;
            b(aVar);
        }
    }

    public static void b(hx1.a aVar) {
        MtopResponse mtopResponse = aVar.c;
        if (mtopResponse != null) {
            b bVar = aVar.e;
            if ((bVar instanceof MtopCallback$MtopFinishListener) || (bVar instanceof MtopCallback$MtopStreamListener)) {
                mtopResponse.setMtopStat(aVar.g);
                MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
                mtopFinishEvent.seqNo = aVar.h;
                mtopsdk.mtop.util.c.b(aVar.g);
                b.a(aVar);
                a.a(aVar);
                RunnableC0132a runnableC0132a = new RunnableC0132a(aVar, mtopResponse, mtopFinishEvent);
                MtopNetworkProp mtopNetworkProp = aVar.d;
                d(mtopNetworkProp.handler, mtopNetworkProp.executorService, runnableC0132a, aVar.h.hashCode());
            }
        }
    }

    public static void c(MtopResponse mtopResponse) {
        if (mtopResponse == null) {
            return;
        }
        String strA = fx1.a.a("x-retcode", mtopResponse.getHeaderFields());
        mtopResponse.mappingCodeSuffix = fx1.a.a("x-mapping-code", mtopResponse.getHeaderFields());
        if (c3.e(strA)) {
            mtopResponse.setRetCode(strA);
        } else {
            mtopResponse.parseJsonByte();
        }
    }

    public static void d(Handler handler, ExecutorService executorService, Runnable runnable, int i) {
        if (handler != null) {
            handler.post(runnable);
        } else if (executorService != null) {
            executorService.submit(runnable);
        } else {
            e.i(i, runnable);
        }
    }

    public static void e(Handler handler, Runnable runnable) {
        if (handler != null) {
            handler.post(runnable);
            return;
        }
        try {
            if (e.i == null) {
                synchronized (e.class) {
                    try {
                        if (e.i == null) {
                            e.i = e.a(1, 1, e.d(), 0, new e.a("StreamCallbackPool"));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            e.i.submit(runnable);
        } catch (Throwable th2) {
            anet.channel.session.h.e(th2, new StringBuilder("[submitCallbackTask]submit runnable to Mtop Callback ThreadPool error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
        }
    }
}
