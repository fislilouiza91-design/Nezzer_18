package x2;

import android.text.TextUtils;
import anet.channel.statist.RequestStatistic;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.scene.SceneIdentifier;
import java.util.HashMap;
import vq1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16855b;

    public final void a(RequestStatistic requestStatistic, String str) {
        vq1.b bVarA;
        if (this.f16854a) {
            if (requestStatistic == null || TextUtils.isEmpty(str)) {
                return;
            }
            RequestInfo requestInfo = new RequestInfo();
            requestInfo.host = requestStatistic.host;
            requestInfo.bizId = requestStatistic.bizId;
            requestInfo.url = requestStatistic.url;
            requestInfo.retryTimes = requestStatistic.retryTimes;
            requestInfo.netType = requestStatistic.netType;
            requestInfo.protocolType = requestStatistic.protocolType;
            requestInfo.ret = requestStatistic.ret;
            requestInfo.isCbMain = false;
            requestInfo.isReqMain = requestStatistic.isReqMain;
            requestInfo.isReqSync = requestStatistic.isReqSync;
            if (requestStatistic.statusCode == -304) {
                requestInfo.netErrorCode = String.valueOf(requestStatistic.tnetErrorCode);
            } else {
                requestInfo.netErrorCode = String.valueOf(requestStatistic.statusCode);
            }
            requestInfo.pTraceId = requestStatistic.pTraceId;
            requestInfo.netReqStart = requestStatistic.netReqStart;
            requestInfo.netReqServiceBindEnd = requestStatistic.reqServiceTransmissionEnd;
            requestInfo.netReqProcessStart = requestStatistic.reqStart;
            requestInfo.netReqSendStart = requestStatistic.sendStart;
            requestInfo.netRspRecvEnd = requestStatistic.rspEnd;
            requestInfo.netRspCbDispatch = requestStatistic.rspCbDispatch;
            requestInfo.netRspCbStart = requestStatistic.rspCbStart;
            requestInfo.netRspCbEnd = requestStatistic.rspCbEnd;
            requestInfo.reqDeflateSize = requestStatistic.reqHeadDeflateSize + requestStatistic.reqBodyDeflateSize;
            requestInfo.reqInflateSize = requestStatistic.reqHeadInflateSize + requestStatistic.reqBodyInflateSize;
            requestInfo.rspDeflateSize = requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize;
            requestInfo.rspInflateSize = requestStatistic.rspHeadInflateSize + requestStatistic.rspBodyInflateSize;
            requestInfo.serverRT = requestStatistic.serverRT;
            requestInfo.sendDataTime = requestStatistic.sendDataTime;
            requestInfo.firstDataTime = requestStatistic.firstDataTime;
            requestInfo.recvDataTime = requestStatistic.recDataTime;
            requestInfo.useMultiPath = requestStatistic.useMultiPath;
            requestInfo.multiNetworkStatus = requestStatistic.multiNetworkStatus;
            requestInfo.pageReferer = requestStatistic.pageReferer;
            FullTraceAnalysis.getInstance().commitRequest(str, "network", requestInfo);
        }
        if (!this.f16855b || (bVarA = e.a()) == null) {
            return;
        }
        bVarA.b();
        HashMap map = new HashMap();
        map.put("host", requestStatistic.host);
        map.put("url", requestStatistic.url);
        map.put("serverRT", Long.valueOf(requestStatistic.serverRT));
        map.put("protocol", requestStatistic.protocolType);
        map.put("ip", requestStatistic.ip);
        map.put("eagleEyeId", requestStatistic.eagleEyeId);
        map.put("code", Integer.valueOf(requestStatistic.statusCode));
        throw null;
    }

    public final g3.c b() {
        if (!this.f16854a) {
            return null;
        }
        g3.c cVar = new g3.c();
        cVar.f13440b = SceneIdentifier.isUrlLaunch();
        cVar.f13441c = SceneIdentifier.getAppLaunchTime();
        cVar.f13442d = SceneIdentifier.getLastLaunchTime();
        cVar.f13443e = SceneIdentifier.getDeviceLevel();
        cVar.f13439a = SceneIdentifier.getStartType();
        cVar.f13444f = SceneIdentifier.getBucketInfo();
        cVar.f13445g = ABTestCenter.getUTABTestBucketId("networksdk");
        return cVar;
    }
}
