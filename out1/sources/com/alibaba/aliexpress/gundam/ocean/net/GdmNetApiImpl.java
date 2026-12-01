package com.alibaba.aliexpress.gundam.ocean.net;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.config.GdmEngineMode;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.gundam.ocean.GdmHttpItemCache;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.mtop.d;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.gundam.ocean.netscene.g;
import com.alibaba.aliexpress.gundam.ocean.netscene.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.pageflashservice.IPageFlashService;
import com.aliexpress.service.task.task.TaskStats;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import dc.o;
import dn.a;
import ec.e;
import ec.f;
import ec.l;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Properties;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.network.domain.NetworkStats;
import oc.b;
import oc.h;
import rc.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmNetApiImpl implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f7832a = a.a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f7833b = u.a(com.aidc.immortal.a.f6247a);

    public static String c(GdmNetApiImpl gdmNetApiImpl, lc.a aVar) {
        gdmNetApiImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684054548")) {
            return (String) iSurgeon.surgeon$dispatch("1684054548", new Object[]{gdmNetApiImpl, aVar});
        }
        if (aVar != null) {
            try {
                if (aVar.b() != null && aVar.b().mtopProp != null && aVar.b().mtopProp.customDomain != null) {
                    return aVar.b().mtopProp.customDomain;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        tx1.a aVar2 = Mtop.g("INNER").d;
        return aVar2.F.a(aVar2.c);
    }

    public static Properties d(GdmNetApiImpl gdmNetApiImpl, GdmOceanNetScene gdmOceanNetScene, f fVar) {
        String apiName;
        String str;
        gdmNetApiImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134930286")) {
            return (Properties) iSurgeon.surgeon$dispatch("1134930286", new Object[]{gdmNetApiImpl, gdmOceanNetScene, fVar});
        }
        Properties properties = new Properties();
        try {
            l lVar = fVar.f13128c;
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-683798289");
            String str2 = CodeInputView.EMPTY_TEXT;
            if (zSupport) {
                apiName = (String) iSurgeon2.surgeon$dispatch("-683798289", new Object[]{fVar, gdmOceanNetScene});
            } else {
                try {
                    l lVar2 = fVar.f13128c;
                    try {
                        String strJ = j(gdmOceanNetScene);
                        if (!TextUtils.isEmpty(strJ) || lVar2 == null || (str = lVar2.f13148a) == null) {
                            str = strJ;
                        }
                        apiName = TextUtils.isEmpty(str) ? gdmOceanNetScene.getCustomUrl() : str;
                    } catch (Exception unused) {
                        apiName = gdmOceanNetScene.getApiName();
                    }
                } catch (Throwable unused2) {
                    apiName = CodeInputView.EMPTY_TEXT;
                }
            }
            properties.put(AHECanIUseDataParser.AHE_API_TYPE, apiName);
            gdmNetApiImpl.h(properties, fVar);
            if (lVar != null) {
                str2 = lVar.f13150c;
            }
            if (!TextUtils.isEmpty(str2)) {
                properties.put("connectionType", str2);
            }
            gdmNetApiImpl.i(properties, fVar);
        } catch (Throwable unused3) {
        }
        return properties;
    }

    public static void e(GdmNetApiImpl gdmNetApiImpl, String str, String str2, String str3) {
        gdmNetApiImpl.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201992004")) {
            iSurgeon.surgeon$dispatch("-1201992004", new Object[]{gdmNetApiImpl, str, str2, str3});
            return;
        }
        c cVarG = ic.a.c().g();
        if (cVarG != null) {
            cVarG.a(str, str2, str3);
        }
    }

    public static String f(String str, Properties properties) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609565429")) {
            return (String) iSurgeon.surgeon$dispatch("-609565429", new Object[]{str, properties});
        }
        Object obj = properties.get(str);
        return obj instanceof String ? (String) obj : CodeInputView.EMPTY_TEXT;
    }

    public static String j(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837728390")) {
            return (String) iSurgeon.surgeon$dispatch("-1837728390", new Object[]{gdmOceanNetScene});
        }
        return x.f(gdmOceanNetScene.getMtopApiName()) ? gdmOceanNetScene.getMtopApiName() : gdmOceanNetScene.getApiName();
    }

    @Override // oc.b
    public final boolean a(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1960298605") ? ((Boolean) iSurgeon.surgeon$dispatch("1960298605", new Object[]{this, gdmOceanNetScene})).booleanValue() : d.a(gdmOceanNetScene).a();
    }

    /* JADX WARN: Code duplicated, block: B:140:0x050e  */
    /* JADX WARN: Code duplicated, block: B:199:0x06bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x050e, please report this as an issue */
    @Override // oc.b
    public final Object b(GdmOceanNetScene gdmOceanNetScene) throws GdmBaseException {
        e.a aVar;
        String str;
        long j10;
        String str2;
        String str3;
        TaskStats taskStats;
        long jUptimeMillis;
        long j11;
        int i10;
        f fVarC;
        long jNanoTime;
        GdmNetApiImpl gdmNetApiImpl;
        f fVar;
        MtopResponse mtopResponse;
        mtopsdk.mtop.util.f mtopStat;
        NetworkStats networkStats;
        String strB;
        String str4;
        String str5;
        f fVarA;
        String str6;
        String str7;
        l lVar;
        f fVar2;
        e eVarC;
        f fVar3;
        GdmOceanNetScene gdmOceanNetScene2 = gdmOceanNetScene;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584272468")) {
            return iSurgeon.surgeon$dispatch("1584272468", new Object[]{this, gdmOceanNetScene2});
        }
        oc.a.f15058a.a();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        boolean z10 = f7832a;
        long jUptimeMillis3 = z10 ? SystemClock.uptimeMillis() : 0L;
        String strA = com.alibaba.aliexpress.gundam.ocean.c.a();
        String str8 = "[";
        long jUptimeMillis4 = jUptimeMillis3;
        StringBuilder sbA = androidx.appcompat.view.a.a("[", strA, "] request api ");
        sbA.append(gdmOceanNetScene2.getApiName());
        com.aliexpress.service.utils.l.j("Network.GdmNetApiImpl", sbA.toString(), new Object[0]);
        if (z10) {
            long jUptimeMillis5 = SystemClock.uptimeMillis();
            StringBuilder sbA2 = androidx.appcompat.view.a.a("[", strA, "] request api ");
            sbA2.append(gdmOceanNetScene2.getApiName());
            sbA2.append(" getRequestId cost ");
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sbA2, jUptimeMillis5 - jUptimeMillis4, "ms"), new Object[0]);
        }
        gdmOceanNetScene2.setReqId(strA);
        if (z10) {
            jUptimeMillis4 = SystemClock.uptimeMillis();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "15710066")) {
            aVar = (e.a) iSurgeon2.surgeon$dispatch("15710066", new Object[]{this, gdmOceanNetScene2});
        } else {
            aVar = new e.a();
            aVar.i(new oc.c(gdmOceanNetScene2));
        }
        if (z10) {
            jUptimeMillis4 = SystemClock.uptimeMillis();
        }
        String strB2 = com.alibaba.aliexpress.gundam.ocean.mtop.a.c().b(gdmOceanNetScene2.getApiName(), gdmOceanNetScene2.getApiVersion());
        if (z10) {
            long jUptimeMillis6 = SystemClock.uptimeMillis();
            StringBuilder sbA3 = androidx.appcompat.view.a.a("[", strA, "] request api ");
            sbA3.append(gdmOceanNetScene2.getApiName());
            sbA3.append(" getApiParseValue ");
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sbA3, jUptimeMillis6 - jUptimeMillis4, "ms"), new Object[0]);
        }
        boolean zIsMtopForce = gdmOceanNetScene2.isMtopForce();
        TaskStats taskStats2 = gdmOceanNetScene2.getTaskStats();
        boolean zF = com.alibaba.aliexpress.gundam.ocean.mtop.a.f(gdmOceanNetScene2.getApiName(), gdmOceanNetScene2.getApiVersion());
        if (!zF) {
            str = strB2;
            if (str == null && taskStats2 != null) {
                taskStats2.setName(gdmOceanNetScene2.getApiName() + "$" + gdmOceanNetScene2.getApiVersion());
            }
        } else if (taskStats2 != null) {
            StringBuilder sb2 = new StringBuilder();
            str = strB2;
            sb2.append(gdmOceanNetScene2.getApiName());
            sb2.append("$");
            sb2.append(gdmOceanNetScene2.getApiVersion());
            taskStats2.setName(sb2.toString());
        } else {
            str = strB2;
        }
        g gVarInterceptRequest = i.b().interceptRequest(gdmOceanNetScene2);
        if (gVarInterceptRequest != null) {
            String strA2 = gVarInterceptRequest.a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "179448954")) {
                fVar3 = (f) iSurgeon3.surgeon$dispatch("179448954", new Object[]{this, strA2});
            } else {
                f fVar4 = new f(8, 200, 0, CodeInputView.EMPTY_TEXT);
                fVar4.f13133h = strA2;
                try {
                    fVar4.f13136k = JSON.parseObject(strA2);
                } catch (Throwable unused) {
                }
                MtopResponse mtopResponse2 = new MtopResponse();
                mtopResponse2.setRetCode("SUCCESS");
                mtopResponse2.setRetMsg("调用成功");
                mtopResponse2.setResponseCode(200);
                try {
                    mtopResponse2.setBytedata(strA2.getBytes());
                } catch (Throwable unused2) {
                }
                fVar4.f13137l = mtopResponse2;
                fVar3 = fVar4;
            }
            i.b().onPostExecute((com.alibaba.aliexpress.gundam.ocean.netscene.e) gdmOceanNetScene2, fVar3);
            Object response = gdmOceanNetScene2.parseResponse(fVar3);
            i.b().onPostExecute(gdmOceanNetScene2, response);
            return response;
        }
        if (str != null || zF || zIsMtopForce || o.b()) {
            str8 = str8;
            j10 = jUptimeMillis2;
            str2 = "] request api ";
            str3 = strA;
            z10 = z10;
            taskStats = taskStats2;
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene2.getLogReqId() + "mtop request", new Object[0]);
            if (taskStats != null) {
                taskStats.doMtopRequestTime = SystemClock.uptimeMillis();
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-829660624")) {
                fVar = (f) iSurgeon4.surgeon$dispatch("-829660624", new Object[]{this, gdmOceanNetScene2});
                gdmNetApiImpl = this;
            } else {
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                    j11 = jUptimeMillis;
                } else {
                    jUptimeMillis = 0;
                    j11 = 0;
                }
                lc.a aVarA = d.a(gdmOceanNetScene2);
                if (z10) {
                    long jUptimeMillis7 = SystemClock.uptimeMillis();
                    StringBuilder sb3 = new StringBuilder(str8);
                    sb3.append(gdmOceanNetScene2.getReqId());
                    sb3.append(str2);
                    sb3.append(gdmOceanNetScene2.getApiName());
                    sb3.append(" new MtopRequestBusiness cost ");
                    String strD = a50.a.d(sb3, jUptimeMillis7 - jUptimeMillis, "ms");
                    i10 = 0;
                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", strD, new Object[0]);
                } else {
                    i10 = 0;
                }
                try {
                    fVarC = aVarA.c();
                } catch (IllegalArgumentException e10) {
                    com.aliexpress.service.utils.l.c("Network.GdmNetApiImpl", "some else for NetScene define", new Object[i10]);
                    String apiName = gdmOceanNetScene2.getApiName();
                    String str9 = "mtop request IllegalArgumentException: " + e10.getMessage();
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "2012990921")) {
                        fVarC = (f) iSurgeon5.surgeon$dispatch("2012990921", new Object[]{this, apiName, str9});
                    } else {
                        f fVar5 = new f(8, CodeInputView.EMPTY_TEXT);
                        l lVar2 = new l();
                        fVar5.f13128c = lVar2;
                        lVar2.f13148a = apiName;
                        lVar2.f13151d = GdmEngineMode.MtopEngine;
                        lVar2.f13149b = str9;
                        fVarC = fVar5;
                    }
                }
                f fVar6 = fVarC;
                if (z10) {
                    jUptimeMillis = SystemClock.uptimeMillis();
                }
                long j12 = jUptimeMillis;
                String str10 = (fVar6 == null || (mtopResponse = fVar6.f13137l) == null || (mtopStat = mtopResponse.getMtopStat()) == null || (networkStats = mtopStat.Z0) == null) ? null : networkStats.connectionType;
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-254095347")) {
                    jNanoTime = ((Long) iSurgeon6.surgeon$dispatch("-254095347", new Object[]{this, fVar6, gdmOceanNetScene2})).longValue();
                } else {
                    try {
                        long jNanoTime2 = System.nanoTime();
                        IPageFlashService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IPageFlashService.class);
                        if (serviceInstance != null && serviceInstance.enableLocalDataFromNet() && fVar6 != null) {
                            MtopResponse mtopResponse3 = fVar6.f13137l;
                            if (mtopResponse3 != null) {
                                String str11 = mtopResponse3.getMtopStat() != null ? mtopResponse3.getMtopStat().j1 : null;
                                if (serviceInstance.enableGetRequestParam()) {
                                    serviceInstance.saveLocalDataFromNetIfNeed(fVar6.f13136k, mtopResponse3.getApi(), str11, gdmOceanNetScene2.rr.f7836a.e());
                                } else {
                                    serviceInstance.saveLocalDataFromNetIfNeed(fVar6.f13136k, mtopResponse3.getApi(), str11);
                                }
                            }
                        }
                        jNanoTime = System.nanoTime() - jNanoTime2;
                        if (z10) {
                            com.aliexpress.service.utils.l.e("PFApiTime", jNanoTime + "ns", new Object[0]);
                        }
                    } catch (Throwable th2) {
                        HashMap map = new HashMap();
                        map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.toString());
                        ke.i.u("PageFlashNetAPi", map);
                        jNanoTime = -1;
                    }
                }
                gdmNetApiImpl = this;
                gdmNetApiImpl.k(gdmOceanNetScene2, "mtop", aVarA, str10, jNanoTime, fVar6);
                if (z10) {
                    long jUptimeMillis8 = SystemClock.uptimeMillis();
                    StringBuilder sb4 = new StringBuilder(str8);
                    sb4.append(gdmOceanNetScene2.getReqId());
                    sb4.append(str2);
                    sb4.append(gdmOceanNetScene2.getApiName());
                    sb4.append(" trackStartRequest cost ");
                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sb4, jUptimeMillis8 - j12, "ms"), new Object[0]);
                }
                if (z10) {
                    long jUptimeMillis9 = SystemClock.uptimeMillis();
                    StringBuilder sb5 = new StringBuilder(str8);
                    sb5.append(gdmOceanNetScene2.getReqId());
                    sb5.append(str2);
                    sb5.append(gdmOceanNetScene2.getApiName());
                    sb5.append(" doMtopRequest cost ");
                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sb5, jUptimeMillis9 - j11, "ms"), new Object[0]);
                }
                fVar = fVar6;
            }
            if (taskStats != null) {
                taskStats.doMtopRequestEndTime = SystemClock.uptimeMillis();
            }
            if (fVar != null && fVar.c()) {
                if (z10) {
                    jUptimeMillis4 = SystemClock.uptimeMillis();
                }
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "796226321")) {
                    iSurgeon7.surgeon$dispatch("796226321", new Object[]{gdmNetApiImpl, fVar});
                } else if (fVar.f13128c != null) {
                    GdmHttpItemCache.a(fVar.f13129d, fVar.f13128c.f13152e, com.alibaba.aliexpress.gundam.ocean.c.a());
                }
                if (z10) {
                    long jUptimeMillis10 = SystemClock.uptimeMillis();
                    StringBuilder sbA4 = androidx.appcompat.view.a.a(str8, str3, str2);
                    sbA4.append(gdmOceanNetScene2.getApiName());
                    sbA4.append(" addToItemCachecost ");
                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sbA4, jUptimeMillis10 - jUptimeMillis4, "ms"), new Object[0]);
                }
            }
        } else {
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-37005834")) {
                fVar = (f) iSurgeon8.surgeon$dispatch("-37005834", new Object[]{this, gdmOceanNetScene2, aVar});
                str8 = str8;
                j10 = jUptimeMillis2;
                str2 = "] request api ";
                str3 = strA;
                z10 = z10;
                taskStats = taskStats2;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                i.b().onPreExecute(gdmOceanNetScene2);
                if (x.c(gdmOceanNetScene2.getCustomUrl())) {
                    aVar.j(gdmOceanNetScene2.getUrl());
                } else {
                    aVar.j(gdmOceanNetScene2.getCustomUrl());
                }
                ec.a aVarD = aVar.d();
                if ("POST".equalsIgnoreCase(gdmOceanNetScene2.getNetType())) {
                    aVar.h(Method.POST);
                } else {
                    aVar.h(Method.GET);
                }
                com.aliexpress.service.utils.l.h("Network.GdmNetApiImpl", gdmOceanNetScene2.getLogReqId() + "cosmos " + gdmOceanNetScene2.getApiName() + " request start", new Object[0]);
                ISurgeon iSurgeon9 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon9, "-1252049369")) {
                    taskStats = taskStats2;
                    iSurgeon9.surgeon$dispatch("-1252049369", new Object[]{this, gdmOceanNetScene2, aVarD, aVar});
                } else {
                    taskStats = taskStats2;
                    if (gdmOceanNetScene2.rr.f7836a.b().size() > 0) {
                        for (Map.Entry<String, String> entry : gdmOceanNetScene2.rr.f7836a.d().entrySet()) {
                            if (entry.getValue() != null) {
                                aVar.b(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    if (aVarD.f13106c) {
                        aVar.b("_aop_nonce", com.alibaba.aliexpress.gundam.ocean.c.a());
                        if (gdmOceanNetScene2.isNeedSignature() && (strB = qc.a.b(com.aidc.immortal.a.f6247a, y51.c.b().c().c(), aVarD.f13104a, aVar.e())) != null && strB.length() > 0) {
                            aVar.b(qc.a.a(), strB);
                        }
                    }
                }
                LinkedList<com.alibaba.aliexpress.gundam.ocean.d> linkedListB = GdmDnsDispatcher.c().b(aVarD.f13104a);
                StringBuilder sb6 = new StringBuilder();
                boolean z11 = aVarD.f13106c;
                String str12 = aVarD.f13104a;
                if (z11) {
                    if (linkedListB != null && linkedListB.size() > 0) {
                        str4 = "] request api ";
                        str5 = strA;
                        int i11 = 0;
                        fVar2 = null;
                        while (true) {
                            if (i11 >= linkedListB.size()) {
                                str6 = str12;
                                break;
                            }
                            com.alibaba.aliexpress.gundam.ocean.d dVar = linkedListB.get(i11);
                            LinkedList<com.alibaba.aliexpress.gundam.ocean.d> linkedList = linkedListB;
                            aVarD.f13108e = dVar.f7787a;
                            boolean z12 = dVar.f7790d;
                            aVarD.f13109f = z12;
                            ec.g.a aVar2 = new ec.g.a();
                            kc.a.c(com.aidc.immortal.a.f6247a, gdmOceanNetScene2, str12, CodeInputView.EMPTY_TEXT, aVar2);
                            aVar.g(aVar2);
                            if (GdmNetConfig.e().m()) {
                                e eVarC2 = aVar.c();
                                if (aVarD.f13109f && z12) {
                                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene.getLogReqId() + "Router tnet engine", new Object[0]);
                                    aVar.f(0);
                                } else {
                                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene.getLogReqId() + "Router http engine", new Object[0]);
                                    aVar.f(1);
                                }
                                eVarC = eVarC2;
                            } else {
                                if (aVarD.f13109f && z12) {
                                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene.getLogReqId() + "Router tnet engine", new Object[0]);
                                    aVar.f(0);
                                } else {
                                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene.getLogReqId() + "Router http engine", new Object[0]);
                                    aVar.f(1);
                                }
                                eVarC = aVar.c();
                            }
                            f fVarA2 = ec.d.a(eVarC);
                            ec.a aVar3 = aVarD;
                            str6 = str12;
                            if ((fVarA2.f13126a & 2) == 2) {
                                sb6.append(fVarA2.f13127b);
                                sb6.append(":accs|");
                            } else {
                                if (eVarC.b() == 0) {
                                    sb6.append(fVarA2.f13127b);
                                    sb6.append(":accs|");
                                }
                                sb6.append(fVarA2.f13127b);
                                sb6.append("|");
                            }
                            if (fVarA2.c()) {
                                GdmDnsDispatcher.c().e(fVarA2.f13127b, true);
                                g(eVarC, fVarA2);
                                fVar2 = fVarA2;
                                break;
                            }
                            GdmDnsDispatcher.c().e(fVarA2.f13127b, false);
                            i11++;
                            fVar2 = fVarA2;
                            linkedListB = linkedList;
                            aVarD = aVar3;
                            str12 = str6;
                            gdmOceanNetScene2 = gdmOceanNetScene;
                        }
                    } else {
                        str6 = str12;
                        str4 = "] request api ";
                        str5 = strA;
                        fVar2 = null;
                    }
                    ISurgeon iSurgeon10 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon10, "426064954")) {
                        iSurgeon10.surgeon$dispatch("426064954", new Object[]{this, gdmOceanNetScene, "cosmos", null});
                        gdmOceanNetScene2 = gdmOceanNetScene;
                    } else {
                        gdmOceanNetScene2 = gdmOceanNetScene;
                        k(gdmOceanNetScene2, "cosmos", null, null, -1L, null);
                    }
                    fVarA = fVar2;
                } else {
                    str4 = "] request api ";
                    str5 = strA;
                    if (av0.b.a()) {
                        ec.g.a aVar4 = new ec.g.a();
                        kc.a.c(com.aidc.immortal.a.f6247a, gdmOceanNetScene2, str12, CodeInputView.EMPTY_TEXT, aVar4);
                        aVar.g(aVar4);
                    }
                    aVar.f(1);
                    e eVarC3 = aVar.c();
                    fVarA = ec.d.a(eVarC3);
                    if (fVarA.c()) {
                        g(eVarC3, fVarA);
                    }
                    ISurgeon iSurgeon11 = $surgeonFlag;
                    str6 = str12;
                    if (InstrumentAPI.support(iSurgeon11, "426064954")) {
                        iSurgeon11.surgeon$dispatch("426064954", new Object[]{this, gdmOceanNetScene2, "null", null});
                    } else {
                        sb6 = sb6;
                        z10 = z10;
                        str3 = str5;
                        str7 = str6;
                        j10 = jUptimeMillis2;
                        str2 = str4;
                        k(gdmOceanNetScene2, "null", null, null, -1L, null);
                    }
                    lVar = fVarA.f13128c;
                    if (lVar != null) {
                        lVar.f13154g = sb6.toString();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        fVarA.f13128c.f13153f = jCurrentTimeMillis2;
                        com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene2.getLogReqId() + str7 + " take time:" + jCurrentTimeMillis2, new Object[0]);
                    }
                    fVar = fVarA;
                }
                str3 = str5;
                str7 = str6;
                j10 = jUptimeMillis2;
                str2 = str4;
                lVar = fVarA.f13128c;
                if (lVar != null) {
                    lVar.f13154g = sb6.toString();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    fVarA.f13128c.f13153f = jCurrentTimeMillis3;
                    com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", gdmOceanNetScene2.getLogReqId() + str7 + " take time:" + jCurrentTimeMillis3, new Object[0]);
                }
                fVar = fVarA;
            }
            gdmNetApiImpl = this;
        }
        if (z10) {
            long jUptimeMillis11 = SystemClock.uptimeMillis();
            StringBuilder sbA5 = androidx.appcompat.view.a.a(str8, str3, "]request api ");
            sbA5.append(gdmOceanNetScene2.getApiName());
            sbA5.append(" doRequest cost ");
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sbA5, jUptimeMillis11 - jUptimeMillis4, "ms"), new Object[0]);
        }
        if (z10) {
            jUptimeMillis4 = SystemClock.uptimeMillis();
        }
        i.b().onPostExecute((com.alibaba.aliexpress.gundam.ocean.netscene.e) gdmOceanNetScene2, fVar);
        if (z10) {
            long jUptimeMillis12 = SystemClock.uptimeMillis();
            StringBuilder sbA6 = androidx.appcompat.view.a.a(str8, str3, str2);
            sbA6.append(gdmOceanNetScene2.getApiName());
            sbA6.append(" InterceptorManager.get().onPostExecute cost ");
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", a50.a.d(sbA6, jUptimeMillis12 - jUptimeMillis4, "ms"), new Object[0]);
        }
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar2 = gdmOceanNetScene2.rr.f7837b;
        dVar2.f7841b = fVar.f13128c;
        dVar2.f7842c = fVar.f13137l;
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "886273939")) {
            iSurgeon12.surgeon$dispatch("886273939", new Object[]{gdmNetApiImpl, fVar});
        } else {
            com.alibaba.aliexpress.gundam.ocean.a.a().b(new oc.e(fVar));
        }
        if (!fVar.c()) {
            if (com.alibaba.aliexpress.gundam.init.b.k()) {
                ISurgeon iSurgeon13 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon13, "2118401909")) {
                    iSurgeon13.surgeon$dispatch("2118401909", new Object[]{gdmNetApiImpl, gdmOceanNetScene2, fVar});
                } else {
                    com.alibaba.aliexpress.gundam.ocean.a.a().b(new oc.g(gdmNetApiImpl, gdmOceanNetScene2, fVar));
                }
            } else {
                ISurgeon iSurgeon14 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon14, "-1830240157")) {
                    iSurgeon14.surgeon$dispatch("-1830240157", new Object[]{gdmNetApiImpl, gdmOceanNetScene2, fVar});
                } else {
                    com.alibaba.aliexpress.gundam.ocean.a.a().b(new h(gdmNetApiImpl, gdmOceanNetScene2, fVar));
                }
            }
            if (!fVar.a() || fVar.b()) {
                GdmRequestException gdmRequestException = new GdmRequestException(fVar.f13130e, fVar.f13132g, gdmOceanNetScene2.getApiName());
                gdmRequestException.setTrackURL(gdmOceanNetScene2.getApiName() + "/" + gdmOceanNetScene2.getApiVersion());
                throw gdmRequestException;
            }
            GdmServerStatusException gdmServerStatusException = new GdmServerStatusException(fVar.f13129d, fVar.f13132g, gdmOceanNetScene2.getCustomUrl() == null ? gdmOceanNetScene2.getApiName() : gdmOceanNetScene2.getCustomUrl());
            if (com.alibaba.aliexpress.gundam.ocean.mtop.b.b(fVar.f13129d)) {
                gdmServerStatusException.setNeedRefreshToken(true);
            }
            gdmServerStatusException.setTrackURL(gdmOceanNetScene2.getApiName() + "/" + gdmOceanNetScene2.getApiVersion());
            throw gdmServerStatusException;
        }
        MtopResponse mtopResponse4 = fVar.f13137l;
        if (mtopResponse4 == null) {
            ISurgeon iSurgeon15 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon15, "-485600824")) {
                iSurgeon15.surgeon$dispatch("-485600824", new Object[]{gdmNetApiImpl, fVar, gdmOceanNetScene2});
            } else {
                com.alibaba.aliexpress.gundam.ocean.a.a().b(new oc.f(gdmNetApiImpl, gdmOceanNetScene2, fVar));
            }
        } else if (!mtopResponse4.isApiSuccess()) {
            ISurgeon iSurgeon16 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon16, "-1830240157")) {
                iSurgeon16.surgeon$dispatch("-1830240157", new Object[]{gdmNetApiImpl, gdmOceanNetScene2, fVar});
            } else {
                com.alibaba.aliexpress.gundam.ocean.a.a().b(new h(gdmNetApiImpl, gdmOceanNetScene2, fVar));
            }
        }
        if (z10) {
            try {
                jUptimeMillis4 = SystemClock.uptimeMillis();
            } catch (GdmBaseException e11) {
                e11.setTrackURL(gdmOceanNetScene2.getApiName() + "/" + gdmOceanNetScene2.getApiVersion());
                long jUptimeMillis13 = SystemClock.uptimeMillis();
                StringBuilder sbA7 = androidx.appcompat.view.a.a(str8, str3, str2);
                sbA7.append(gdmOceanNetScene2.getApiName());
                sbA7.append(" total cost ");
                com.aliexpress.service.utils.l.c("Network.GdmNetApiImpl", a50.a.d(sbA7, jUptimeMillis13 - j10, "ms"), new Object[0]);
                throw e11;
            }
        }
        if (taskStats != null) {
            taskStats.parseResponseTime = SystemClock.uptimeMillis();
        }
        Object response2 = gdmOceanNetScene2.parseResponse(fVar);
        if (taskStats != null) {
            taskStats.parseResponseEndTime = SystemClock.uptimeMillis();
        }
        if (z10) {
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", str8 + str3 + "]request api " + gdmOceanNetScene2.getApiName() + " parseResponse cost " + (SystemClock.uptimeMillis() - jUptimeMillis4) + "ms", new Object[0]);
        }
        l lVar3 = fVar.f13128c;
        if (lVar3 != null) {
            lVar3.f13166s = System.currentTimeMillis();
        }
        if (z10) {
            jUptimeMillis4 = SystemClock.uptimeMillis();
        }
        i.b().onPostExecute(gdmOceanNetScene2, response2);
        if (z10) {
            com.aliexpress.service.utils.l.e("Network.GdmNetApiImpl", str8 + str3 + str2 + gdmOceanNetScene2.getApiName() + " InterceptorManager.get().onPostExecute2 cost " + (SystemClock.uptimeMillis() - jUptimeMillis4) + "ms", new Object[0]);
        }
        long jUptimeMillis14 = SystemClock.uptimeMillis();
        StringBuilder sbA8 = androidx.appcompat.view.a.a(str8, str3, str2);
        sbA8.append(gdmOceanNetScene2.getApiName());
        sbA8.append(" total cost ");
        com.aliexpress.service.utils.l.j("Network.GdmNetApiImpl", a50.a.d(sbA8, jUptimeMillis14 - j10, "ms"), new Object[0]);
        return response2;
    }

    public final void g(e eVar, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167703834")) {
            iSurgeon.surgeon$dispatch("167703834", new Object[]{this, eVar, fVar});
            return;
        }
        if (eVar.g() != null) {
            if ((fVar.f13126a & 2) != 2) {
                GdmHttpItemCache.a(fVar.f13129d, fVar.f13128c.f13152e, eVar.g());
            } else {
                String strG = eVar.g();
                l lVar = fVar.f13128c;
                GdmHttpItemCache.b(strG, lVar.f13152e, fVar.f13129d, lVar.f13156i);
            }
        }
    }

    public final void h(@NonNull Properties properties, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80053329")) {
            iSurgeon.surgeon$dispatch("-80053329", new Object[]{this, properties, fVar});
            return;
        }
        if (fVar == null) {
            return;
        }
        String strC = com.alibaba.fastjson.serializer.b.c(fVar.f13129d, CodeInputView.EMPTY_TEXT, new StringBuilder());
        String str = fVar.f13132g;
        properties.put("errorCode", strC);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        properties.put(AHESnapshotModel.KEY_ERROR_MSG, str);
    }

    public final void i(@NonNull Properties properties, f fVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-59146702")) {
            iSurgeon.surgeon$dispatch("-59146702", new Object[]{this, properties, fVar});
            return;
        }
        if (fVar == null) {
            return;
        }
        try {
            str = fVar.f13128c.f13161n;
        } catch (Exception unused) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            properties.put("eagleEyeTraceId", str);
        }
        MtopResponse mtopResponse = fVar.f13137l;
        if (g0.b(mtopResponse)) {
            String retCode = mtopResponse.getRetCode();
            if (!TextUtils.isEmpty(retCode)) {
                properties.put("mtopRetCode", retCode);
            }
            if ("ANDROID_SYS_JSONDATA_PARSE_ERROR".equals(retCode) || "FAIL_SYS_BIZ_RET_ILLEGAL".equals(retCode)) {
                properties.put("mtopResp", fVar.f13137l.toString());
            }
            properties.put("netErrorCode", String.valueOf(fVar.f13137l.getNetErrorCode()));
            properties.put("realNetCode", String.valueOf(fVar.f13137l.getResponseCode()));
        }
    }

    public final void k(GdmOceanNetScene gdmOceanNetScene, String str, lc.a aVar, String str2, long j10, @Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91295391")) {
            iSurgeon.surgeon$dispatch("-91295391", new Object[]{this, gdmOceanNetScene, str, aVar, str2, Long.valueOf(j10), fVar});
        } else {
            com.alibaba.aliexpress.gundam.ocean.a.a().b(new oc.d(this, gdmOceanNetScene, str, aVar, str2, j10, fVar));
        }
    }
}
