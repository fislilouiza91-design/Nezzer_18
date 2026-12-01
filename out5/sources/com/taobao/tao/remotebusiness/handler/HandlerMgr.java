package com.taobao.tao.remotebusiness.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.IRemoteProcessListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.concurrent.ExecutorService;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopHeaderEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.MtopProgressEvent;
import mtopsdk.mtop.common.a;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.c;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HandlerMgr extends Handler {
    public static final int ON_CACHED = 4;
    public static final int ON_DATA_RECEIVED = 1;
    public static final int ON_FINISHED = 3;
    public static final int ON_HEADER = 2;
    public static final int ON_STREAM_FINISH = 11;
    public static final int ON_STREAM_RECEIVE_DATA = 10;
    private static final String TAG = "mtopsdk.HandlerMgr";
    private static volatile Handler mHandler;

    private HandlerMgr(Looper looper) {
        super(looper);
    }

    public static HandlerParam getHandlerMsg(b bVar, a aVar, MtopBusiness mtopBusiness) {
        return new HandlerParam(bVar, aVar, mtopBusiness);
    }

    public static Handler instance() {
        if (mHandler == null) {
            synchronized (HandlerMgr.class) {
                try {
                    if (mHandler == null) {
                        mHandler = new HandlerMgr(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mHandler;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0238 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x023a  */
    /* JADX WARN: Code duplicated, block: B:117:0x024d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0251  */
    /* JADX WARN: Code duplicated, block: B:120:0x0255  */
    /* JADX WARN: Code duplicated, block: B:122:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0268  */
    /* JADX WARN: Code duplicated, block: B:127:0x0277  */
    /* JADX WARN: Code duplicated, block: B:130:0x028a  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        f mtopStat;
        f.b bVarI;
        long jE;
        TBSdkLog.LogEnable logEnable;
        StringBuilder sbA;
        Runnable runnable;
        MtopNetworkProp mtopNetworkProp;
        Handler handler;
        ExecutorService executorService;
        f mtopStat2;
        f mtopStat3;
        f.b bVarI2;
        long jE2;
        long length;
        f mtopStat4;
        f.b bVarI3;
        StringBuilder sbA2;
        final HandlerParam handlerParam = (HandlerParam) message.obj;
        String seqNo = "";
        if (handlerParam == null) {
            TBSdkLog.d(TAG, "", "HandlerMsg is null.");
            return;
        }
        MtopBusiness mtopBusiness = handlerParam.mtopBusiness;
        if (mtopBusiness != null) {
            seqNo = mtopBusiness.getSeqNo();
            if (handlerParam.mtopBusiness.isTaskCanceled()) {
                TBSdkLog.g(TAG, seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
        }
        Object reqContext = handlerParam.mtopBusiness.getReqContext();
        int i = message.what;
        if (i == 1) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g(TAG, seqNo, "onReceive: ON_DATA_RECEIVED.");
            }
            try {
                ((IRemoteProcessListener) handlerParam.listener).onDataReceived((MtopProgressEvent) handlerParam.event, reqContext);
            } catch (Throwable th) {
                TBSdkLog.e(TAG, seqNo, "listener onDataReceived callback error.", th);
            }
        } else if (i == 2) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g(TAG, seqNo, "onReceive: ON_HEADER.");
            }
            try {
                ((IRemoteProcessListener) handlerParam.listener).onHeader((MtopHeaderEvent) handlerParam.event, reqContext);
            } catch (Throwable th2) {
                TBSdkLog.e(TAG, seqNo, "listener onHeader callback error.", th2);
            }
        } else if (i == 3) {
            long length2 = 0;
            TBSdkLog.LogEnable logEnable2 = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.h(logEnable2)) {
                TBSdkLog.g(TAG, seqNo, "onReceive: ON_FINISHED.");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            MtopResponse mtopResponse = handlerParam.mtopResponse;
            if (mtopResponse != null) {
                mtopStat = mtopResponse.getMtopStat();
                if (mtopStat != null) {
                    bVarI = mtopStat.i();
                    bVarI.g = jCurrentTimeMillis - handlerParam.mtopBusiness.onBgFinishTime;
                    length2 = handlerParam.mtopResponse.getBytedata() != null ? handlerParam.mtopResponse.getBytedata().length : 0L;
                }
                if (handlerParam.mtopBusiness.mtopProp.isCustomCallbackThread()) {
                    if (mtopStat != null) {
                        c.d(mtopStat);
                        c.c(mtopStat);
                    }
                    runnable = new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HandlerParam handlerParam2 = handlerParam;
                            handlerParam2.mtopBusiness.doFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
                        }
                    };
                    mtopNetworkProp = handlerParam.mtopBusiness.mtopProp;
                    handler = mtopNetworkProp.handler;
                    if (handler != null) {
                        handler.post(runnable);
                    } else {
                        executorService = mtopNetworkProp.executorService;
                        if (executorService != null) {
                            executorService.submit(runnable);
                        }
                    }
                    logEnable = logEnable2;
                } else {
                    if (bVarI != null) {
                        mtopStat.getClass();
                        jE = f.e();
                        c.d(mtopStat);
                    } else {
                        jE = 0;
                    }
                    logEnable = logEnable2;
                    handlerParam.mtopBusiness.doFinish(handlerParam.mtopResponse, handlerParam.pojo);
                    if (bVarI != null) {
                        mtopStat.getClass();
                        bVarI.j = f.e() - jE;
                        c.c(mtopStat);
                    }
                }
                if (TBSdkLog.h(logEnable)) {
                    sbA = androidx.fragment.app.a.a(128, "onReceive: ON_FINISHED. doFinishTime=");
                    sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sbA.append("; dataSize=");
                    sbA.append(length2);
                    sbA.append("; ");
                    if (bVarI != null) {
                        sbA.append(bVarI.toString());
                    }
                    TBSdkLog.g(TAG, seqNo, sbA.toString());
                }
                if (mtopStat != null) {
                    mtopStat.d();
                    mtopStat.b();
                }
            } else {
                mtopStat = null;
            }
            bVarI = null;
            if (handlerParam.mtopBusiness.mtopProp.isCustomCallbackThread()) {
                if (mtopStat != null) {
                    c.d(mtopStat);
                    c.c(mtopStat);
                }
                runnable = new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.1
                    @Override // java.lang.Runnable
                    public void run() {
                        HandlerParam handlerParam2 = handlerParam;
                        handlerParam2.mtopBusiness.doFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
                    }
                };
                mtopNetworkProp = handlerParam.mtopBusiness.mtopProp;
                handler = mtopNetworkProp.handler;
                if (handler != null) {
                    handler.post(runnable);
                } else {
                    executorService = mtopNetworkProp.executorService;
                    if (executorService != null) {
                        executorService.submit(runnable);
                    }
                }
                logEnable = logEnable2;
            } else {
                if (bVarI != null) {
                    mtopStat.getClass();
                    jE = f.e();
                    c.d(mtopStat);
                } else {
                    jE = 0;
                }
                logEnable = logEnable2;
                handlerParam.mtopBusiness.doFinish(handlerParam.mtopResponse, handlerParam.pojo);
                if (bVarI != null) {
                    mtopStat.getClass();
                    bVarI.j = f.e() - jE;
                    c.c(mtopStat);
                }
            }
            if (TBSdkLog.h(logEnable)) {
                sbA = androidx.fragment.app.a.a(128, "onReceive: ON_FINISHED. doFinishTime=");
                sbA.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sbA.append("; dataSize=");
                sbA.append(length2);
                sbA.append("; ");
                if (bVarI != null) {
                    sbA.append(bVarI.toString());
                }
                TBSdkLog.g(TAG, seqNo, sbA.toString());
            }
            if (mtopStat != null) {
                mtopStat.d();
                mtopStat.b();
            }
        } else if (i == 4) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g(TAG, seqNo, "onReceive: ON_CACHED");
            }
            MtopCacheEvent mtopCacheEvent = (MtopCacheEvent) handlerParam.event;
            if (mtopCacheEvent == null) {
                TBSdkLog.d(TAG, seqNo, "HandlerMsg.event is null.");
                return;
            }
            if (mtopCacheEvent.getMtopResponse() != null && (mtopStat2 = mtopCacheEvent.getMtopResponse().getMtopStat()) != null) {
                f.b bVarI4 = mtopStat2.i();
                bVarI4.g = System.currentTimeMillis() - handlerParam.mtopBusiness.onBgFinishTime;
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b(TAG, seqNo, bVarI4.toString());
                }
                mtopStat2.d();
            }
            try {
                if (handlerParam.listener instanceof IRemoteCacheListener) {
                    TBSdkLog.g(TAG, seqNo, "listener onCached callback");
                    ((IRemoteCacheListener) handlerParam.listener).onCached(mtopCacheEvent, handlerParam.pojo, reqContext);
                } else {
                    TBSdkLog.g(TAG, handlerParam.mtopBusiness.getSeqNo(), "listener onCached transfer to onSuccess callback");
                    ((IRemoteListener) handlerParam.listener).onSuccess(handlerParam.mtopBusiness.getRequestType(), handlerParam.mtopResponse, handlerParam.pojo, reqContext);
                }
            } catch (Throwable th3) {
                TBSdkLog.e(TAG, seqNo, "listener onCached callback error.", th3);
            }
        } else if (i == 10) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g(TAG, seqNo, "onReceive: ON_STREAM_RECEIVE_DATA.");
            }
            MtopResponse mtopResponse2 = handlerParam.mtopResponse;
            if (mtopResponse2 != null && (mtopStat3 = mtopResponse2.getMtopStat()) != null && (bVarI2 = mtopStat3.i()) != null && bVarI2.h <= 0) {
                bVarI2.h = System.currentTimeMillis() - handlerParam.mtopBusiness.onStreamFirstResReadyTime;
            }
            MtopBusiness mtopBusiness2 = handlerParam.mtopBusiness;
            Handler handler2 = mtopBusiness2.mtopProp.handler;
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.2
                    @Override // java.lang.Runnable
                    public void run() {
                        HandlerParam handlerParam2 = handlerParam;
                        handlerParam2.mtopBusiness.doStreamReceiveData(handlerParam2.mtopResponse, handlerParam2.pojo);
                    }
                });
            } else {
                mtopBusiness2.doStreamReceiveData(handlerParam.mtopResponse, handlerParam.pojo);
            }
        } else if (i == 11) {
            TBSdkLog.LogEnable logEnable3 = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.h(logEnable3)) {
                TBSdkLog.g(TAG, seqNo, "onReceive: ON_STREAM_FINISHED.");
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            MtopResponse mtopResponse3 = handlerParam.mtopResponse;
            if (mtopResponse3 != null) {
                mtopStat4 = mtopResponse3.getMtopStat();
                if (mtopStat4 != null) {
                    bVarI3 = mtopStat4.i();
                    jE2 = 0;
                    bVarI3.g = jCurrentTimeMillis2 - handlerParam.mtopBusiness.onBgFinishTime;
                    length = handlerParam.mtopResponse.getBytedata() != null ? handlerParam.mtopResponse.getBytedata().length : 0L;
                } else {
                    jE2 = 0;
                    length = 0;
                }
                if (handlerParam.mtopBusiness.mtopProp.handler != null) {
                    if (mtopStat4 != null) {
                        c.d(mtopStat4);
                        c.c(mtopStat4);
                    }
                    handlerParam.mtopBusiness.mtopProp.handler.post(new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.3
                        @Override // java.lang.Runnable
                        public void run() {
                            HandlerParam handlerParam2 = handlerParam;
                            handlerParam2.mtopBusiness.doStreamFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
                        }
                    });
                } else {
                    if (mtopStat4 != null) {
                        jE2 = f.e();
                        c.d(mtopStat4);
                    }
                    handlerParam.mtopBusiness.doStreamFinish(handlerParam.mtopResponse, handlerParam.pojo);
                    if (bVarI3 != null) {
                        mtopStat4.getClass();
                        bVarI3.j = f.e() - jE2;
                        c.c(mtopStat4);
                    }
                    if (TBSdkLog.h(logEnable3)) {
                        sbA2 = androidx.fragment.app.a.a(128, "onReceive: ON_STREAM_FINISHED. doFinishTime=");
                        sbA2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        sbA2.append("; dataSize=");
                        sbA2.append(length);
                        sbA2.append("; ");
                        if (bVarI3 != null) {
                            sbA2.append(bVarI3.toString());
                        }
                        TBSdkLog.g(TAG, seqNo, sbA2.toString());
                    }
                    if (mtopStat4 != null) {
                        mtopStat4.d();
                        mtopStat4.b();
                    }
                }
                if (TBSdkLog.h(logEnable3)) {
                    sbA2 = androidx.fragment.app.a.a(128, "onReceive: ON_STREAM_FINISHED. doFinishTime=");
                    sbA2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    sbA2.append("; dataSize=");
                    sbA2.append(length);
                    sbA2.append("; ");
                    if (bVarI3 != null) {
                        sbA2.append(bVarI3.toString());
                    }
                    TBSdkLog.g(TAG, seqNo, sbA2.toString());
                }
                if (mtopStat4 != null) {
                    mtopStat4.d();
                    mtopStat4.b();
                }
            } else {
                jE2 = 0;
                length = 0;
                mtopStat4 = null;
            }
            bVarI3 = null;
            if (handlerParam.mtopBusiness.mtopProp.handler != null) {
                if (mtopStat4 != null) {
                    c.d(mtopStat4);
                    c.c(mtopStat4);
                }
                handlerParam.mtopBusiness.mtopProp.handler.post(new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.3
                    @Override // java.lang.Runnable
                    public void run() {
                        HandlerParam handlerParam2 = handlerParam;
                        handlerParam2.mtopBusiness.doStreamFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
                    }
                });
            } else {
                if (mtopStat4 != null) {
                    jE2 = f.e();
                    c.d(mtopStat4);
                }
                handlerParam.mtopBusiness.doStreamFinish(handlerParam.mtopResponse, handlerParam.pojo);
                if (bVarI3 != null) {
                    mtopStat4.getClass();
                    bVarI3.j = f.e() - jE2;
                    c.c(mtopStat4);
                }
                if (TBSdkLog.h(logEnable3)) {
                    sbA2 = androidx.fragment.app.a.a(128, "onReceive: ON_STREAM_FINISHED. doFinishTime=");
                    sbA2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    sbA2.append("; dataSize=");
                    sbA2.append(length);
                    sbA2.append("; ");
                    if (bVarI3 != null) {
                        sbA2.append(bVarI3.toString());
                    }
                    TBSdkLog.g(TAG, seqNo, sbA2.toString());
                }
                if (mtopStat4 != null) {
                    mtopStat4.d();
                    mtopStat4.b();
                }
            }
            if (TBSdkLog.h(logEnable3)) {
                sbA2 = androidx.fragment.app.a.a(128, "onReceive: ON_STREAM_FINISHED. doFinishTime=");
                sbA2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                sbA2.append("; dataSize=");
                sbA2.append(length);
                sbA2.append("; ");
                if (bVarI3 != null) {
                    sbA2.append(bVarI3.toString());
                }
                TBSdkLog.g(TAG, seqNo, sbA2.toString());
            }
            if (mtopStat4 != null) {
                mtopStat4.d();
                mtopStat4.b();
            }
        }
        message.obj = null;
    }
}
