package com.taobao.tao.remotebusiness.listener;

import androidx.fragment.app.a;
import com.taobao.tao.remotebusiness.IRemoteParserListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.c;
import mtopsdk.mtop.util.d;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class MtopFinishListenerImpl extends MtopBaseListener implements MtopCallback$MtopFinishListener {
    private static final String TAG = "mtopsdk.MtopFinishListenerImpl";

    public MtopFinishListenerImpl(MtopBusiness mtopBusiness, b bVar) {
        super(mtopBusiness, bVar);
    }

    private void commitFullTrace(MtopFinishEvent mtopFinishEvent, String str) {
        f mtopStat;
        if (mtopFinishEvent != null) {
            try {
                MtopResponse mtopResponse = mtopFinishEvent.getMtopResponse();
                if (mtopResponse == null || (mtopStat = mtopResponse.getMtopStat()) == null) {
                    return;
                }
                mtopStat.w = true;
                c.d(mtopStat);
                c.c(mtopStat);
                mtopStat.b();
            } catch (Throwable th) {
                TBSdkLog.e(TAG, str, "commitFullTrace error.", th);
            }
        }
    }

    @Override // mtopsdk.mtop.common.MtopCallback$MtopFinishListener
    public void onFinished(MtopFinishEvent mtopFinishEvent, Object obj) {
        long jCurrentTimeMillis;
        f.b bVarI;
        Class<?> cls;
        String seqNo = this.mtopBusiness.getSeqNo();
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g(TAG, seqNo, "Mtop onFinished event received.");
        }
        if (this.listener == null) {
            TBSdkLog.d(TAG, seqNo, "The listener of MtopBusiness is null.");
            return;
        }
        if (mtopFinishEvent == null) {
            TBSdkLog.d(TAG, seqNo, "MtopFinishEvent is null.");
            return;
        }
        MtopResponse mtopResponse = mtopFinishEvent.getMtopResponse();
        if (mtopResponse == null) {
            TBSdkLog.d(TAG, seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        f mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            MtopNetworkProp mtopNetworkProp = this.mtopBusiness.mtopProp;
            mtopStat.Z1 = mtopNetworkProp.isLoginTimeout;
            mtopStat.a2 = mtopNetworkProp.loginTime;
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.d(TAG, seqNo, "The request of MtopBusiness is canceled.");
            }
            commitFullTrace(mtopFinishEvent, seqNo);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        b bVar = this.listener;
        if (bVar instanceof IRemoteParserListener) {
            try {
                ((IRemoteParserListener) bVar).parseResponse(mtopResponse);
            } catch (Exception e) {
                TBSdkLog.e(TAG, seqNo, "listener parseResponse callback error.", e);
            }
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponse;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (!mtopResponse.isApiSuccess() || (cls = this.mtopBusiness.clazz) == null) {
            jCurrentTimeMillis = jCurrentTimeMillis3;
        } else {
            handlerMsg.pojo = d.b(mtopResponse, cls);
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis;
        if (mtopStat != null) {
            bVarI = mtopStat.i();
            MtopBusiness mtopBusiness = this.mtopBusiness;
            long j = mtopBusiness.sendStartTime;
            long j2 = mtopBusiness.reqStartTime;
            bVarI.b = j - j2;
            bVarI.a = jCurrentTimeMillis2 - j;
            long j3 = mtopBusiness.onBgFinishTime;
            bVarI.c = j3 - jCurrentTimeMillis2;
            bVarI.f = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            bVarI.e = jCurrentTimeMillis - jCurrentTimeMillis3;
            bVarI.d = j3 - j2;
            bVarI.i = f.e() - mtopStat.M;
        } else {
            bVarI = null;
        }
        MtopNetworkProp mtopNetworkProp2 = this.mtopBusiness.mtopProp;
        if (!mtopNetworkProp2.useThreadSwitchOpt && !mtopNetworkProp2.isCustomCallbackThread() && (!this.mtopBusiness.isSycnRequest() || !tx1.c.q.m)) {
            if (mtopStat != null) {
                c.b(mtopStat);
            }
            HandlerMgr.instance().obtainMessage(3, handlerMsg).sendToTarget();
            return;
        }
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "onReceive: ON_FINISHED in self-defined handler.");
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (mtopStat != null) {
            c.d(mtopStat);
        }
        handlerMsg.mtopBusiness.doFinish(handlerMsg.mtopResponse, handlerMsg.pojo);
        if (mtopStat != null) {
            c.c(mtopStat);
            mtopStat.b();
        }
        if (TBSdkLog.h(logEnable)) {
            long length = handlerMsg.mtopResponse.getBytedata() != null ? handlerMsg.mtopResponse.getBytedata().length : 0L;
            StringBuilder sbA = a.a(128, "onReceive: ON_FINISHED in self-defined handler.doFinishTime=");
            sbA.append(System.currentTimeMillis() - jCurrentTimeMillis4);
            sbA.append(", dataSize=");
            sbA.append(length);
            sbA.append("; ");
            if (bVarI != null) {
                sbA.append(bVarI.toString());
            }
            TBSdkLog.g(TAG, seqNo, sbA.toString());
        }
        if (mtopStat != null) {
            mtopStat.d();
        }
    }
}
