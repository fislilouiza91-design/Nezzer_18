package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.os.SystemClock;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import java.util.Date;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements lc.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7818a = dn.a.a;

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258873687")) {
            return (String) iSurgeon.surgeon$dispatch("-258873687", new Object[]{str});
        }
        return str == null ? ExecuteError.abilityInternalError : str;
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279593634")) {
            return (String) iSurgeon.surgeon$dispatch("-279593634", new Object[]{str});
        }
        return mtopsdk.mtop.util.a.b(str) ? "1000" : ExecuteError.abilityInternalError;
    }

    @Override // lc.b
    public final ec.f a(MtopResponse mtopResponse, GdmOceanNetScene gdmOceanNetScene) {
        boolean z10;
        long j10;
        long jUptimeMillis;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128593194")) {
            return (ec.f) iSurgeon.surgeon$dispatch("-2128593194", new Object[]{this, mtopResponse, gdmOceanNetScene});
        }
        boolean z11 = f7818a;
        long jUptimeMillis2 = z11 ? SystemClock.uptimeMillis() : 0L;
        String reqId = gdmOceanNetScene.getReqId();
        mtopsdk.mtop.util.f mtopStat = mtopResponse.getMtopStat();
        ec.f fVar = new ec.f(8, mtopStat != null ? mtopStat.z : CodeInputView.EMPTY_TEXT);
        fVar.f13137l = mtopResponse;
        TaskStats taskStats = gdmOceanNetScene.getTaskStats();
        fVar.f13130e = 0;
        JSONObject jSONObject2 = null;
        if (mtopResponse.isApiSuccess()) {
            z10 = z11;
            StringBuilder sbA = androidx.appcompat.view.a.a("[", reqId, "] mtopResponse success ");
            sbA.append(mtopResponse.getRetCode());
            j10 = jUptimeMillis2;
            l.e("Network.MtopResponseParser", sbA.toString(), new Object[0]);
            fVar.f13129d = 200;
            if (taskStats != null) {
                taskStats.mtopJsonParseTime = SystemClock.uptimeMillis();
            }
            byte[] bytedata = mtopResponse.getBytedata();
            if (bytedata == null || bytedata.length == 0) {
                jUptimeMillis = 0;
            } else {
                String str = new String(bytedata);
                jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
                JSONObject object = JSON.parseObject(str);
                if (z10) {
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(gdmOceanNetScene.getReqId());
                    sb2.append("] request api ");
                    sb2.append(gdmOceanNetScene.getApiName());
                    sb2.append(" JSON.parseObject cost ");
                    l.e("Network.MtopResponseParser", a50.a.d(sb2, jUptimeMillis3 - jUptimeMillis, "ms"), new Object[0]);
                }
                if (object != null) {
                    JSONObject jSONObject3 = object.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                    fVar.f13136k = jSONObject3;
                    jSONObject2 = jSONObject3;
                }
            }
            if (taskStats != null) {
                taskStats.mtopJsonParseEndTime = SystemClock.uptimeMillis();
            }
        } else {
            z10 = z11;
            j10 = jUptimeMillis2;
            if (taskStats != null) {
                taskStats.mtopJsonParseTime = SystemClock.uptimeMillis();
            }
            StringBuilder sbA2 = androidx.appcompat.view.a.a("[", reqId, "] mtopResponse fail code : msg ");
            sbA2.append(mtopResponse.getRetCode());
            sbA2.append(" : ");
            sbA2.append(mtopResponse.getRetMsg());
            l.e("Network.MtopResponseParser", sbA2.toString(), new Object[0]);
            if (mtopResponse.isSessionInvalid()) {
                fVar.f13129d = 401;
            } else {
                fVar.f13129d = mtopResponse.getResponseCode();
                fVar.f13132g = mtopResponse.getRetMsg();
            }
            byte[] bytedata2 = mtopResponse.getBytedata();
            if (bytedata2 == null || bytedata2.length == 0) {
                jUptimeMillis = 0;
            } else {
                String str2 = new String(bytedata2);
                jUptimeMillis = z10 ? SystemClock.uptimeMillis() : 0L;
                JSONObject object2 = JSON.parseObject(str2);
                if (z10) {
                    long jUptimeMillis4 = SystemClock.uptimeMillis();
                    StringBuilder sb3 = new StringBuilder("[");
                    sb3.append(gdmOceanNetScene.getReqId());
                    sb3.append("] request api ");
                    sb3.append(gdmOceanNetScene.getApiName());
                    sb3.append(" JSON.parseObject cost ");
                    l.e("Network.MtopResponseParser", a50.a.d(sb3, jUptimeMillis4 - jUptimeMillis, "ms"), new Object[0]);
                }
                if (object2 != null) {
                    jSONObject2 = object2.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                }
            }
            if (taskStats != null) {
                taskStats.mtopJsonParseEndTime = SystemClock.uptimeMillis();
            }
        }
        JSONObject jSONObject4 = jSONObject2;
        if (z10) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-549406780")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-549406780", new Object[]{this, mtopResponse});
        } else {
            JSONObject jSONObject5 = new JSONObject();
            try {
                if (!mtopResponse.isMtopSdkError() && !mtopResponse.isApiSuccess()) {
                    l.e("Network.MtopResponseParser", "error message " + mtopResponse.getRetMsg(), new Object[0]);
                    if (!x.a(mtopResponse.getRetMsg(), "AE_DEFAULT_BIZ_ERROR_MSG")) {
                        jSONObject5.put("message", (Object) mtopResponse.getRetMsg());
                    }
                }
                String strB = "200";
                String strValueOf = String.valueOf(mtopResponse.isApiSuccess() ? "200" : c(mtopResponse.getRetCode()));
                if (!mtopResponse.isApiSuccess()) {
                    strB = b(mtopResponse.getRetCode());
                }
                jSONObject5.put("code", (Object) strValueOf);
                jSONObject5.put("serverErrorCode", (Object) strB);
                Map headerFields = mtopResponse.getHeaderFields();
                if (headerFields != null) {
                    if (headerFields.get("Date") != null) {
                        try {
                            jSONObject5.put("serverTime", (Object) Long.valueOf(Date.parse((String) ((List) headerFields.get("Date")).get(0))));
                        } catch (Exception e10) {
                            l.d("Network.MtopResponseParser", e10, new Object[0]);
                        }
                    } else if (headerFields.get("date") != null) {
                        try {
                            jSONObject5.put("serverTime", (Object) Long.valueOf(Date.parse((String) ((List) headerFields.get("date")).get(0))));
                        } catch (Exception e11) {
                            l.d("Network.MtopResponseParser", e11, new Object[0]);
                        }
                    }
                    if (headerFields.get("MTOP-utab") != null && !((List) headerFields.get("MTOP-utab")).isEmpty()) {
                        try {
                            jSONObject5.put("ab", ((List) headerFields.get("MTOP-utab")).get(0));
                            l.a("ut-ab", "header has ut-ab" + ((String) ((List) headerFields.get("MTOP-utab")).get(0)), new Object[0]);
                        } catch (Exception e12) {
                            l.d("Network.MtopResponseParser", e12, new Object[0]);
                        }
                    } else if (headerFields.get("mtop-utab") != null && !((List) headerFields.get("mtop-utab")).isEmpty()) {
                        try {
                            jSONObject5.put("ab", ((List) headerFields.get("mtop-utab")).get(0));
                            l.a("ut-ab", "header has ut-ab" + ((String) ((List) headerFields.get("mtop-utab")).get(0)), new Object[0]);
                        } catch (Exception e13) {
                            l.d("Network.MtopResponseParser", e13, new Object[0]);
                        }
                    }
                }
            } catch (Exception e14) {
                l.d("Network.MtopResponseParser", e14, new Object[0]);
            }
            jSONObject = jSONObject5;
        }
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("head", (Object) jSONObject);
            jSONObject6.put("body", (Object) jSONObject4);
            fVar.f13133h = jSONObject6.toString();
        } catch (JSONException e15) {
            l.c("Network.MtopResponseParser", "construct original head & body error ", new Object[0]);
            e15.printStackTrace();
        }
        if (z10) {
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            StringBuilder sb4 = new StringBuilder("[");
            sb4.append(gdmOceanNetScene.getReqId());
            sb4.append("] request api ");
            sb4.append(gdmOceanNetScene.getApiName());
            sb4.append(" build head&body JsonObject cost ");
            l.e("Network.MtopResponseParser", a50.a.d(sb4, jUptimeMillis5 - jUptimeMillis, "ms"), new Object[0]);
        }
        if (z10) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        ec.l lVar = new ec.l();
        fVar.f13128c = lVar;
        lVar.f13148a = gdmOceanNetScene.getMtopApiName();
        if (mtopStat != null) {
            long jE = mtopsdk.mtop.util.f.e();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ec.l lVar2 = fVar.f13128c;
            lVar2.f13164q = jCurrentTimeMillis - (jE - mtopStat.E);
            lVar2.f13165r = jCurrentTimeMillis - (jE - mtopStat.L);
            lVar2.f13153f = mtopStat.c;
            lVar2.f13152e = mtopStat.d;
            NetworkStats networkStats = mtopStat.Z0;
            if (networkStats != null) {
                lVar2.f13171x = networkStats.oneWayTime_ANet;
                lVar2.f13150c = networkStats.connectionType;
                lVar2.f13154g = networkStats.ip_port;
                lVar2.f13158k = networkStats.recvSize;
                lVar2.f13157j = networkStats.sendSize;
                lVar2.f13156i = networkStats.firstDataTime;
            }
            Map headerFields2 = mtopResponse.getHeaderFields();
            if (headerFields2 != null) {
                try {
                    if (headerFields2.containsKey("eagleeye-traceid")) {
                        fVar.f13128c.f13161n = (String) ((List) headerFields2.get("eagleeye-traceid")).get(0);
                    } else if (headerFields2.containsKey("x-eagleeye-id")) {
                        fVar.f13128c.f13161n = (String) ((List) headerFields2.get("x-eagleeye-id")).get(0);
                    } else if (headerFields2.containsKey("EagleEye-TraceId")) {
                        fVar.f13128c.f13161n = (String) ((List) headerFields2.get("EagleEye-TraceId")).get(0);
                    }
                    fVar.f13128c.f13162o = (String) ((List) mtopResponse.getHeaderFields().get("s-rt")).get(0);
                    List list = (List) mtopResponse.getHeaderFields().get("s-rt2");
                    if (list != null) {
                        if (list.size() == 1) {
                            fVar.f13128c.f13163p = (String) list.get(0);
                            fVar.f13128c.f13167t = (String) list.get(0);
                        } else if (list.size() == 2) {
                            fVar.f13128c.f13163p = ((String) list.get(0)) + "," + ((String) list.get(1));
                            fVar.f13128c.f13167t = (String) list.get(0);
                            fVar.f13128c.f13168u = (String) list.get(1);
                        }
                    }
                } catch (Exception e16) {
                    l.d("Network.MtopResponseParser", e16, new Object[0]);
                }
            }
        }
        fVar.f13128c.f13151d = GdmEngineMode.MtopEngine;
        if (mtopResponse.getSource() == MtopResponse.ResponseSource.FRESH_CACHE || mtopResponse.getSource() == MtopResponse.ResponseSource.EXPIRED_CACHE) {
            fVar.f13128c.f13159l = true;
        } else {
            fVar.f13128c.f13159l = false;
        }
        if (z10) {
            long jUptimeMillis6 = SystemClock.uptimeMillis();
            StringBuilder sb5 = new StringBuilder("[");
            sb5.append(gdmOceanNetScene.getReqId());
            sb5.append("] request api ");
            sb5.append(gdmOceanNetScene.getApiName());
            sb5.append(" parse MtopStatistics cost ");
            l.e("Network.MtopResponseParser", a50.a.d(sb5, jUptimeMillis6 - jUptimeMillis, "ms"), new Object[0]);
        }
        l.e("Network.MtopResponseParser", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " totalCostTime:" + fVar.f13128c.f13153f + "ms, apiTime:" + fVar.f13128c.f13152e + "ms, firstDataTime:" + fVar.f13128c.f13156i + "ms, serverRT:" + fVar.f13128c.f13162o + "ms, sendSize:" + fVar.f13128c.f13157j + ", recvSize:" + fVar.f13128c.f13158k, new Object[0]);
        if (z10) {
            long jUptimeMillis7 = SystemClock.uptimeMillis();
            StringBuilder sb6 = new StringBuilder("[");
            sb6.append(gdmOceanNetScene.getReqId());
            sb6.append("] request api ");
            sb6.append(gdmOceanNetScene.getApiName());
            sb6.append(" mtop2GundamResponse cost ");
            l.e("Network.MtopResponseParser", a50.a.d(sb6, jUptimeMillis7 - j10, "ms"), new Object[0]);
        }
        return fVar;
    }
}
