package x2;

import anet.channel.statist.RequestStatistic;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.v3.FalcoSpan;
import com.taobao.analysis.v3.FalcoTracer;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FalcoTracer f16857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FalcoNetworkAbilitySpan f16858c;

    public class a implements g3.b<FalcoNetworkAbilitySpan> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final FalcoNetworkAbilitySpan f16859a;

        public a(FalcoNetworkAbilitySpan falcoNetworkAbilitySpan) {
            this.f16859a = falcoNetworkAbilitySpan;
        }
    }

    public final void a(g3.b bVar, RequestStatistic requestStatistic) {
        String str;
        if (!this.f16856a || requestStatistic == null || bVar == null) {
            return;
        }
        c(bVar, "netReqStart", requestStatistic.netReqStart);
        c(bVar, "netReqProcessStart", requestStatistic.reqStart);
        c(bVar, "netReqSendStart", requestStatistic.sendStart);
        c(bVar, "serverRT", requestStatistic.serverRT);
        c(bVar, "netRspRecvStart", requestStatistic.rspStart);
        c(bVar, "netRspRecvEnd", requestStatistic.rspEnd);
        c(bVar, "netRspCbDispatch", requestStatistic.rspCbDispatch);
        c(bVar, "netRspCbStart", requestStatistic.rspCbStart);
        c(bVar, "netRspCbEnd", requestStatistic.rspCbEnd);
        FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = ((a) bVar).f16859a;
        FalcoNetworkAbilitySpan.HOST.set(falcoNetworkAbilitySpan, requestStatistic.host);
        FalcoNetworkAbilitySpan.URL.set(falcoNetworkAbilitySpan, requestStatistic.url);
        FalcoNetworkAbilitySpan.IP.set(falcoNetworkAbilitySpan, requestStatistic.ip);
        FalcoNetworkAbilitySpan.BIZ_ID.set(falcoNetworkAbilitySpan, requestStatistic.bizId);
        FalcoNetworkAbilitySpan.RETRY_TIMES.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.retryTimes));
        FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, requestStatistic.protocolType);
        FalcoSpan.ERROR_CODE.set(falcoNetworkAbilitySpan, String.valueOf(requestStatistic.statusCode));
        FalcoNetworkAbilitySpan.IS_CB_MAIN.set(falcoNetworkAbilitySpan, 0);
        FalcoNetworkAbilitySpan.IS_REQ_MAIN.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.isReqMain ? 1 : 0));
        FalcoNetworkAbilitySpan.IS_REQ_SYNC.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.isReqSync ? 1 : 0));
        FalcoNetworkAbilitySpan.RET.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.ret));
        FalcoNetworkAbilitySpan.NET_TYPE.set(falcoNetworkAbilitySpan, requestStatistic.netType);
        FalcoNetworkAbilitySpan.SEND_DATA_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.sendDataTime));
        FalcoNetworkAbilitySpan.FIRST_DATA_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.firstDataTime));
        FalcoNetworkAbilitySpan.REQ_DEFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.reqHeadDeflateSize + requestStatistic.reqBodyDeflateSize));
        FalcoNetworkAbilitySpan.REQ_INFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.reqHeadInflateSize + requestStatistic.reqBodyInflateSize));
        FalcoNetworkAbilitySpan.RSP_DEFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize));
        FalcoNetworkAbilitySpan.RSP_INFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.rspHeadInflateSize + requestStatistic.rspBodyInflateSize));
        JSONObject jSONObject = requestStatistic.extra;
        if (jSONObject != null) {
            falcoNetworkAbilitySpan.setTag("firstIp", jSONObject.optString("firstIp"));
        } else {
            falcoNetworkAbilitySpan.setTag("firstIp", requestStatistic.ip);
        }
        if (requestStatistic.retryTimes > 0) {
            falcoNetworkAbilitySpan.setTag("firstProtocol", requestStatistic.firstProtocol);
            falcoNetworkAbilitySpan.setTag("firstErrorCode", Integer.valueOf(requestStatistic.firstErrorCode));
        } else {
            falcoNetworkAbilitySpan.setTag("firstProtocol", requestStatistic.protocolType);
            falcoNetworkAbilitySpan.setTag("firstErrorCode", Integer.valueOf(requestStatistic.statusCode));
        }
        falcoNetworkAbilitySpan.setTag("isTunnel", Integer.valueOf(requestStatistic.isTunnel ? 1 : 0));
        falcoNetworkAbilitySpan.setTag("tunnelInfo", requestStatistic.tunnelInfo);
        falcoNetworkAbilitySpan.setTag(SearchPageParams.KEY_CID, requestStatistic.cid);
        falcoNetworkAbilitySpan.setTag("ipStackType", Integer.valueOf(requestStatistic.ipStackType));
        falcoNetworkAbilitySpan.setTag("isBg", Integer.valueOf(!"fg".equalsIgnoreCase(requestStatistic.isBg) ? 1 : 0));
        falcoNetworkAbilitySpan.setTag("falcoId", requestStatistic.falcoId);
        falcoNetworkAbilitySpan.setTag("httpMethod", requestStatistic.httpMethod);
        falcoNetworkAbilitySpan.setTag("connTimeoutInterval", Long.valueOf(requestStatistic.connTimeoutInterval));
        falcoNetworkAbilitySpan.setTag("socketTimeoutInterval", Long.valueOf(requestStatistic.socketTimeoutInterval));
        if (requestStatistic.ret == 0) {
            str = AHERecyclerLayout.LOAD_MORE_FAIL_STRING;
        } else {
            str = requestStatistic.ret == 1 ? "succeed" : "cancel";
        }
        falcoNetworkAbilitySpan.finish(str);
    }

    public final void b(String str, String str2) {
        if (this.f16856a) {
            if (this.f16858c == null) {
                this.f16858c = this.f16857b.buildSpan("network", "Network_App_Status").startNetworkAbilitySpan();
            }
            this.f16858c.log(str + "|" + str2);
        }
    }

    public final void c(g3.b bVar, String str, long j10) {
        if (this.f16856a && bVar != null) {
            boolean zEquals = "netReqStart".equals(str);
            FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = ((a) bVar).f16859a;
            if (zEquals) {
                falcoNetworkAbilitySpan.requestStart(Long.valueOf(j10));
                return;
            }
            if ("netReqProcessStart".equals(str)) {
                falcoNetworkAbilitySpan.requestProcessStart(Long.valueOf(j10));
                return;
            }
            if ("netReqSendStart".equals(str)) {
                falcoNetworkAbilitySpan.requestSendStart(Long.valueOf(j10));
                return;
            }
            if ("netRspRecvStart".equals(str)) {
                falcoNetworkAbilitySpan.responseReceiveStart(Long.valueOf(j10));
                return;
            }
            if ("netRspRecvEnd".equals(str)) {
                falcoNetworkAbilitySpan.responseReceiveEnd(Long.valueOf(j10));
                return;
            }
            if ("netRspCbDispatch".equals(str)) {
                falcoNetworkAbilitySpan.callbackDispatch(Long.valueOf(j10));
                return;
            }
            if ("netRspCbStart".equals(str)) {
                falcoNetworkAbilitySpan.callbackStart(Long.valueOf(j10));
            } else if ("netRspCbEnd".equals(str)) {
                falcoNetworkAbilitySpan.callbackEnd(Long.valueOf(j10));
            } else if ("serverRT".equals(str)) {
                falcoNetworkAbilitySpan.serverRT(j10);
            }
        }
    }
}
