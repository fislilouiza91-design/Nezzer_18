package com.alibaba.aliexpress.gundam.ocean.mtop;

import android.os.SystemClock;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.ability.result.ExecuteError;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSON;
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
public final class h implements lc.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7819a = dn.a.a;

    public static JSONObject b(MtopResponse mtopResponse) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413432551")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1413432551", new Object[]{mtopResponse});
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!mtopResponse.isMtopSdkError() && !mtopResponse.isApiSuccess()) {
                l.e("Network.OptimizeMtopResponseParser", "error message " + mtopResponse.getRetMsg(), new Object[0]);
                if (!x.a(mtopResponse.getRetMsg(), "AE_DEFAULT_BIZ_ERROR_MSG")) {
                    jSONObject.put("message", (Object) mtopResponse.getRetMsg());
                }
            }
            boolean zIsApiSuccess = mtopResponse.isApiSuccess();
            String str2 = ExecuteError.abilityInternalError;
            String str3 = "200";
            if (zIsApiSuccess) {
                str = "200";
            } else {
                String retCode = mtopResponse.getRetCode();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1171489601")) {
                    str = (String) iSurgeon2.surgeon$dispatch("1171489601", new Object[]{retCode});
                } else {
                    str = mtopsdk.mtop.util.a.b(retCode) ? "1000" : ExecuteError.abilityInternalError;
                }
            }
            String strValueOf = String.valueOf(str);
            if (!mtopResponse.isApiSuccess()) {
                String retCode2 = mtopResponse.getRetCode();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1775033638")) {
                    str2 = (String) iSurgeon3.surgeon$dispatch("1775033638", new Object[]{retCode2});
                } else if (retCode2 != null) {
                    str2 = retCode2;
                }
                str3 = str2;
            }
            jSONObject.put("code", (Object) strValueOf);
            jSONObject.put("serverErrorCode", (Object) str3);
            Map headerFields = mtopResponse.getHeaderFields();
            if (headerFields != null) {
                if (headerFields.get("Date") != null) {
                    try {
                        jSONObject.put("serverTime", (Object) Long.valueOf(Date.parse((String) ((List) headerFields.get("Date")).get(0))));
                    } catch (Exception e10) {
                        l.d("Network.OptimizeMtopResponseParser", e10, new Object[0]);
                    }
                } else if (headerFields.get("date") != null) {
                    try {
                        jSONObject.put("serverTime", (Object) Long.valueOf(Date.parse((String) ((List) headerFields.get("date")).get(0))));
                    } catch (Exception e11) {
                        l.d("Network.OptimizeMtopResponseParser", e11, new Object[0]);
                    }
                }
            }
        } catch (Exception e12) {
            l.d("Network.OptimizeMtopResponseParser", e12, new Object[0]);
        }
        return jSONObject;
    }

    @Override // lc.b
    public final ec.f a(MtopResponse mtopResponse, GdmOceanNetScene gdmOceanNetScene) {
        long jUptimeMillis;
        boolean z10;
        long j10;
        long jUptimeMillis2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39850605")) {
            return (ec.f) iSurgeon.surgeon$dispatch("-39850605", new Object[]{this, mtopResponse, gdmOceanNetScene});
        }
        boolean z11 = f7819a;
        long jUptimeMillis3 = z11 ? SystemClock.uptimeMillis() : 0L;
        String reqId = gdmOceanNetScene.getReqId();
        mtopsdk.mtop.util.f mtopStat = mtopResponse.getMtopStat();
        ec.f fVar = new ec.f(8, mtopStat != null ? mtopStat.z : CodeInputView.EMPTY_TEXT);
        fVar.f13137l = mtopResponse;
        TaskStats taskStats = gdmOceanNetScene.getTaskStats();
        fVar.f13130e = 0;
        if (mtopResponse.isApiSuccess()) {
            StringBuilder sbA = androidx.appcompat.view.a.a("[", reqId, "] mtopResponse success ");
            sbA.append(mtopResponse.getRetCode());
            l.e("Network.OptimizeMtopResponseParser", sbA.toString(), new Object[0]);
            fVar.f13129d = 200;
            if (taskStats != null) {
                taskStats.mtopJsonParseTime = SystemClock.uptimeMillis();
            }
            byte[] bytedata = mtopResponse.getBytedata();
            if (bytedata == null || bytedata.length == 0) {
                jUptimeMillis2 = 0;
            } else {
                String str = new String(bytedata);
                jUptimeMillis2 = z11 ? SystemClock.uptimeMillis() : 0L;
                JSONObject object = JSON.parseObject(str);
                if (z11) {
                    long jUptimeMillis4 = SystemClock.uptimeMillis();
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(gdmOceanNetScene.getReqId());
                    sb2.append("] request api ");
                    sb2.append(gdmOceanNetScene.getApiName());
                    sb2.append(" JSON.parseObject cost ");
                    l.e("Network.OptimizeMtopResponseParser", a50.a.d(sb2, jUptimeMillis4 - jUptimeMillis2, "ms"), new Object[0]);
                }
                if (object != null) {
                    fVar.f13136k = object.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                }
            }
            if (taskStats != null) {
                taskStats.mtopJsonParseEndTime = SystemClock.uptimeMillis();
            }
            jUptimeMillis = jUptimeMillis2;
        } else {
            if (taskStats != null) {
                taskStats.mtopJsonParseTime = SystemClock.uptimeMillis();
            }
            StringBuilder sbA2 = androidx.appcompat.view.a.a("[", reqId, "] mtopResponse fail code : msg ");
            sbA2.append(mtopResponse.getRetCode());
            sbA2.append(" : ");
            sbA2.append(mtopResponse.getRetMsg());
            l.e("Network.OptimizeMtopResponseParser", sbA2.toString(), new Object[0]);
            if (mtopResponse.isSessionInvalid()) {
                fVar.f13129d = 401;
            } else {
                fVar.f13129d = mtopResponse.getResponseCode();
                fVar.f13132g = mtopResponse.getRetMsg();
            }
            if (taskStats != null) {
                taskStats.mtopJsonParseEndTime = SystemClock.uptimeMillis();
            }
            jUptimeMillis = 0;
        }
        if (z11) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        if (z11) {
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            StringBuilder sb3 = new StringBuilder("[");
            sb3.append(gdmOceanNetScene.getReqId());
            sb3.append("] request api ");
            sb3.append(gdmOceanNetScene.getApiName());
            sb3.append(" build head&body JsonObject cost ");
            l.e("Network.OptimizeMtopResponseParser", a50.a.d(sb3, jUptimeMillis5 - jUptimeMillis, "ms"), new Object[0]);
        }
        if (z11) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        ec.l lVar = new ec.l();
        fVar.f13128c = lVar;
        lVar.f13148a = gdmOceanNetScene.getMtopApiName();
        if (mtopStat != null) {
            long jE = mtopsdk.mtop.util.f.e();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ec.l lVar2 = fVar.f13128c;
            z10 = z11;
            j10 = jUptimeMillis;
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
            Map headerFields = mtopResponse.getHeaderFields();
            if (headerFields != null) {
                try {
                    if (headerFields.containsKey("eagleeye-traceid")) {
                        fVar.f13128c.f13161n = (String) ((List) headerFields.get("eagleeye-traceid")).get(0);
                    } else if (headerFields.containsKey("x-eagleeye-id")) {
                        fVar.f13128c.f13161n = (String) ((List) headerFields.get("x-eagleeye-id")).get(0);
                    } else if (headerFields.containsKey("EagleEye-TraceId")) {
                        fVar.f13128c.f13161n = (String) ((List) headerFields.get("EagleEye-TraceId")).get(0);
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
                } catch (Exception e10) {
                    l.d("Network.OptimizeMtopResponseParser", e10, new Object[0]);
                }
            }
        } else {
            z10 = z11;
            j10 = jUptimeMillis;
        }
        fVar.f13128c.f13151d = GdmEngineMode.MtopEngine;
        if (mtopResponse.getSource() == MtopResponse.ResponseSource.FRESH_CACHE || mtopResponse.getSource() == MtopResponse.ResponseSource.EXPIRED_CACHE) {
            fVar.f13128c.f13159l = true;
        } else {
            fVar.f13128c.f13159l = false;
        }
        if (z10) {
            long jUptimeMillis6 = SystemClock.uptimeMillis();
            StringBuilder sb4 = new StringBuilder("[");
            sb4.append(gdmOceanNetScene.getReqId());
            sb4.append("] request api ");
            sb4.append(gdmOceanNetScene.getApiName());
            sb4.append(" parse MtopStatistics cost ");
            l.e("Network.OptimizeMtopResponseParser", a50.a.d(sb4, jUptimeMillis6 - j10, "ms"), new Object[0]);
        }
        l.e("Network.OptimizeMtopResponseParser", "[" + gdmOceanNetScene.getReqId() + "] request api " + gdmOceanNetScene.getApiName() + " totalCostTime:" + fVar.f13128c.f13153f + "ms, apiTime:" + fVar.f13128c.f13152e + "ms, firstDataTime:" + fVar.f13128c.f13156i + "ms, serverRT:" + fVar.f13128c.f13162o + "ms, sendSize:" + fVar.f13128c.f13157j + ", recvSize:" + fVar.f13128c.f13158k, new Object[0]);
        if (z10) {
            long jUptimeMillis7 = SystemClock.uptimeMillis();
            StringBuilder sb5 = new StringBuilder("[");
            sb5.append(gdmOceanNetScene.getReqId());
            sb5.append("] request api ");
            sb5.append(gdmOceanNetScene.getApiName());
            sb5.append(" mtop2GundamResponse cost ");
            l.e("Network.OptimizeMtopResponseParser", a50.a.d(sb5, jUptimeMillis7 - jUptimeMillis3, "ms"), new Object[0]);
        }
        return fVar;
    }
}
