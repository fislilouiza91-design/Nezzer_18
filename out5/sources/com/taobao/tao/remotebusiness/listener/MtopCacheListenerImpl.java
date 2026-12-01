package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.d;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class MtopCacheListenerImpl extends MtopBaseListener implements MtopCallback$MtopCacheListener {
    private static final String TAG = "mtopsdk.MtopCacheListenerImpl";

    public MtopCacheListenerImpl(MtopBusiness mtopBusiness, b bVar) {
        super(mtopBusiness, bVar);
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        f.b bVarI;
        Class<?> cls;
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "Mtop onCached event received. apiKey=" + this.mtopBusiness.request.getKey());
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.h(logEnable)) {
                TBSdkLog.g(TAG, seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
            return;
        }
        if (this.listener == null) {
            TBSdkLog.d(TAG, seqNo, "The listener of MtopBusiness is null.");
            return;
        }
        if (mtopCacheEvent == null) {
            TBSdkLog.d(TAG, seqNo, "MtopCacheEvent is null.");
            return;
        }
        MtopResponse mtopResponse = mtopCacheEvent.getMtopResponse();
        if (mtopResponse == null) {
            TBSdkLog.d(TAG, seqNo, "The MtopResponse of MtopCacheEvent is null.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        BaseOutDo baseOutDoB = (!mtopResponse.isApiSuccess() || (cls = this.mtopBusiness.clazz) == null) ? null : d.b(mtopResponse, cls);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis3;
        f mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            bVarI = mtopStat.i();
            bVarI.e = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            bVarI.k = 1;
            MtopBusiness mtopBusiness = this.mtopBusiness;
            bVarI.a = jCurrentTimeMillis - mtopBusiness.sendStartTime;
            bVarI.d = mtopBusiness.onBgFinishTime - mtopBusiness.reqStartTime;
        } else {
            bVarI = null;
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopCacheEvent, this.mtopBusiness);
        handlerMsg.pojo = baseOutDoB;
        handlerMsg.mtopResponse = mtopResponse;
        MtopBusiness mtopBusiness2 = this.mtopBusiness;
        mtopBusiness2.isCached = true;
        if (!mtopBusiness2.mtopProp.isCustomCallbackThread()) {
            HandlerMgr.instance().obtainMessage(4, handlerMsg).sendToTarget();
            return;
        }
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "onReceive: ON_CACHED in self-defined handler.");
        }
        if (mtopStat != null) {
            if (bVarI != null && TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b(TAG, seqNo, bVarI.toString());
            }
            mtopStat.d();
        }
        try {
            if (handlerMsg.listener instanceof IRemoteCacheListener) {
                TBSdkLog.g(TAG, seqNo, "listener onCached callback");
                ((IRemoteCacheListener) handlerMsg.listener).onCached(mtopCacheEvent, handlerMsg.pojo, obj);
            } else {
                TBSdkLog.g(TAG, seqNo, "listener onCached transfer to onSuccess callback");
                ((IRemoteListener) handlerMsg.listener).onSuccess(handlerMsg.mtopBusiness.getRequestType(), handlerMsg.mtopResponse, handlerMsg.pojo, obj);
            }
        } catch (Throwable th) {
            TBSdkLog.e(TAG, seqNo, "listener onCached callback error in self-defined handler.", th);
        }
    }
}
