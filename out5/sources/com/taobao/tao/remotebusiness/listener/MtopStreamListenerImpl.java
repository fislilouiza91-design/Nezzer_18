package com.taobao.tao.remotebusiness.listener;

import android.text.TextUtils;
import androidx.fragment.app.a;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopStreamListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.c;
import mtopsdk.mtop.util.d;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopStreamListenerImpl extends MtopBaseListener implements MtopCallback$MtopStreamListener {
    private static final String TAG = "mtopsdk.MtopStreamListenerImpl";

    public MtopStreamListenerImpl(MtopBusiness mtopBusiness, b bVar) {
        super(mtopBusiness, bVar);
    }

    private MtopResponse abnormalSituation(MtopFinishEvent mtopFinishEvent) {
        String seqNo = this.mtopBusiness.getSeqNo();
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.d(TAG, seqNo, "The request of MtopBusiness is canceled.");
            }
            commitFullTrace(mtopFinishEvent, seqNo);
            return null;
        }
        if (this.listener == null) {
            TBSdkLog.d(TAG, seqNo, "The listener of MtopBusiness is null.");
            return null;
        }
        if (mtopFinishEvent != null) {
            return mtopFinishEvent.getMtopResponse();
        }
        TBSdkLog.d(TAG, seqNo, "MtopFinishEvent is null.");
        return null;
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

    @Override // mtopsdk.mtop.common.MtopCallback$MtopStreamListener
    public void onFinish(MtopFinishEvent mtopFinishEvent, Object obj) {
        long jCurrentTimeMillis;
        f.b bVarI;
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "Mtop onFinished event received.");
        }
        MtopResponse mtopResponseAbnormalSituation = abnormalSituation(mtopFinishEvent);
        if (mtopResponseAbnormalSituation == null) {
            TBSdkLog.d(TAG, seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponseAbnormalSituation;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (mtopResponseAbnormalSituation.isApiSuccess() && this.mtopBusiness.clazz != null && mtopResponseAbnormalSituation.getStreamModeData() == null) {
            handlerMsg.pojo = d.b(mtopResponseAbnormalSituation, this.mtopBusiness.clazz);
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = jCurrentTimeMillis3;
        }
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis;
        f mtopStat = mtopResponseAbnormalSituation.getMtopStat();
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
        MtopNetworkProp mtopNetworkProp = this.mtopBusiness.mtopProp;
        if (!mtopNetworkProp.useThreadSwitchOpt && !mtopNetworkProp.isCustomCallbackThread()) {
            if (mtopStat != null) {
                c.b(mtopStat);
            }
            HandlerMgr.instance().obtainMessage(11, handlerMsg).sendToTarget();
            return;
        }
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "onReceive: ON_FINISHED in self-defined handler.");
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (mtopStat != null) {
            c.d(mtopStat);
        }
        handlerMsg.mtopBusiness.doStreamFinish(handlerMsg.mtopResponse, handlerMsg.pojo);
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

    @Override // mtopsdk.mtop.common.MtopCallback$MtopStreamListener
    public void onReceiveData(MtopFinishEvent mtopFinishEvent, Object obj) {
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "Mtop onReceiveData");
        }
        MtopResponse mtopResponseAbnormalSituation = abnormalSituation(mtopFinishEvent);
        if (mtopResponseAbnormalSituation == null) {
            TBSdkLog.d(TAG, seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        MtopBusiness mtopBusiness = this.mtopBusiness;
        if (mtopBusiness.onStreamFirstResReadyTime <= 0) {
            mtopBusiness.onStreamFirstResReadyTime = System.currentTimeMillis();
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponseAbnormalSituation;
        if (this.mtopBusiness.clazz != null) {
            if (TextUtils.isEmpty(mtopResponseAbnormalSituation.getRetCode())) {
                mtopResponseAbnormalSituation.parseJsonByte();
            }
            if (mtopResponseAbnormalSituation.isApiSuccess()) {
                handlerMsg.pojo = d.b(mtopResponseAbnormalSituation, this.mtopBusiness.clazz);
            }
        }
        MtopNetworkProp mtopNetworkProp = this.mtopBusiness.mtopProp;
        if (!mtopNetworkProp.useThreadSwitchOpt && !mtopNetworkProp.isCustomCallbackThread()) {
            HandlerMgr.instance().obtainMessage(10, handlerMsg).sendToTarget();
            return;
        }
        if (TBSdkLog.h(logEnable)) {
            TBSdkLog.g(TAG, seqNo, "onReceive: ON_FINISHED in self-defined handler.");
        }
        handlerMsg.mtopBusiness.doStreamReceiveData(handlerMsg.mtopResponse, handlerMsg.pojo);
    }
}
