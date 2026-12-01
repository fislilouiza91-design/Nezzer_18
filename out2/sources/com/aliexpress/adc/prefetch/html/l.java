package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nSnapShotUpdateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapShotUpdateHelper.kt\ncom/aliexpress/adc/prefetch/html/SnapShotUpdateHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1855#2,2:197\n1855#2:199\n1855#2,2:200\n1856#2:202\n1855#2,2:203\n*S KotlinDebug\n*F\n+ 1 SnapShotUpdateHelper.kt\ncom/aliexpress/adc/prefetch/html/SnapShotUpdateHelper\n*L\n106#1:197,2\n123#1:199\n124#1:200,2\n123#1:202\n168#1:203,2\n*E\n"})
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements zq.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Map<String, Uri> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Map<String, ? extends Uri> map) {
            this.b = map;
        }

        @Override // zq.a
        public final void a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1707731718")) {
                iSurgeon.surgeon$dispatch("1707731718", new Object[]{this, jSONObject});
            } else {
                l.a(l.this, this.b, jSONObject);
            }
        }
    }

    public static final class b implements zq.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zq.a
        public final void a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "6991239")) {
                iSurgeon.surgeon$dispatch("6991239", new Object[]{this, jSONObject});
                return;
            }
            com.aliexpress.adc.utils.d.e("checkUpdateSnapshot fail , result = " + jSONObject);
        }
    }

    public static final void a(l lVar, Map map, JSONObject jSONObject) {
        JSONObject jSONObject2;
        lVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413028100")) {
            iSurgeon.surgeon$dispatch("-1413028100", new Object[]{lVar, map, jSONObject});
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.getString("response") == null) {
            com.aliexpress.adc.utils.d.e("SnapShotUpdateHelper, processSnapshotUpdateResult response null");
            return;
        }
        try {
            JSONObject object = JSON.parseObject(jSONObject.getString("response"));
            com.aliexpress.adc.utils.d.e("checkUpdateSnapshot data = " + object);
            JSONObject jSONObject3 = object.getJSONObject(AHEWrapperView.DATA);
            JSONObject jSONObject4 = (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("resultValue")) == null) ? null : jSONObject2.getJSONObject("fccKeyList");
            if (jSONObject4 != null && !jSONObject4.isEmpty()) {
                kotlinx.coroutines.f.b(new SnapShotUpdateHelper$processSnapshotUpdateResult$1$1(jSONObject4, map, null));
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b(@NotNull List<? extends Uri> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183230886")) {
            iSurgeon.surgeon$dispatch("-1183230886", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "uriList");
        try {
            Map<String, Uri> mapD = d(list);
            com.aliexpress.adc.utils.d.e("checkSSRSnapshotUpdate, size = " + mapD.size());
            if (!mapD.isEmpty()) {
                c(mapD);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(Map<String, ? extends Uri> map) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31822384")) {
            iSurgeon.surgeon$dispatch("31822384", new Object[]{this, map});
            return;
        }
        zq.c cVar = new zq.c();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "51318668")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("51318668", new Object[]{this, map});
        } else {
            jSONObject = new JSONObject();
            try {
                JSONObject jSONObjectB = new i().b(JSON.parseObject(com.aliexpress.adc.config.e.d.h("ssr_snapshot_update_params", "{\"aeCurrency\":\"${env.aeCurrency}\",\"aeRegion\":\"${env.aeCountry}\",\"aeLocale\":\"${env.aeLocale}\",\"backupParams\":\"aeCurrency,aeRegion,aeLocale,device\",\"device\":\"native\",\"aeDevice\":\"app\",\"deviceId\":\"${env.deviceId}\",\"aeCity\":\"${env.aeCity}\",\"aeState\":\"${env.aeState}\",\"aeAppKey\":\"${env.aeAppKey}\",\"aeAppVersion\":\"${env.aeAppVersion}\",\"aeAppVersionNum\":\"${env.aeAppVersionNum}\",\"aeSaasRegion\":\"${env.aeSaasRegion}\",\"sequence\":\"1\",\"extParam\":\"{\\\"screenHeight\\\":\\\"${env.deviceHeight}\\\",\\\"screenWidth\\\":\\\"${env.deviceWidth}\\\",\\\"platform\\\":\\\"native\\\",\\\"aeCurrency\\\":\\\"${env.aeCurrency}\\\",\\\"aeLocale\\\":\\\"${env.aeLocale}\\\",\\\"aeRegion\\\":\\\"${env.aeCountry}\\\"}\"}")));
                JSONObject jSONObject2 = new JSONObject();
                for (Uri uri : y.i0(map.values())) {
                    JSONObject jSONObject3 = new JSONObject();
                    String string = uri.toString();
                    kotlin.jvm.internal.i.e(string, "it.toString()");
                    String strC = InitSecurityBridge.BLANK_STRING;
                    if (j.a.d(uri)) {
                        strC = com.aliexpress.adc.ssr.chunk.d.a.c(com.aliexpress.adc.ssr.chunk.a.a.a(string));
                    }
                    jSONObject3.put("key", strC);
                    jSONObject3.put(DialogData.ActionBtn.ACTION_URL, string);
                    jSONObject2.put(er.a.m(uri), jSONObject3);
                    com.aliexpress.adc.utils.d.e("checkUpdateSnapShot, pageId = " + er.a.m(uri) + " , currentFccKey = " + strC);
                }
                kotlin.jvm.internal.i.e(jSONObjectB, "params");
                jSONObjectB.put("requestType", "multiFcckey");
                jSONObjectB.put("pageList", jSONObject2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("fcName", "index");
                jSONObject4.put("fcGroup", "campaign-data");
                jSONObject4.put("params", jSONObjectB);
                jSONObject.put(AHEWrapperView.DATA, jSONObject4);
                jSONObject.put("v", "1.0");
                jSONObject.put("api", "mtop.aliexpress.fc.gateway.campaign.data");
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        cVar.b(jSONObject, new a(map), new b());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Map<String, Uri> d(List<? extends Uri> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188930399")) {
            return (Map) iSurgeon.surgeon$dispatch("-1188930399", new Object[]{this, list});
        }
        com.aliexpress.adc.utils.d.e("SnapShotUpdateHelper, filterPageList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strH = com.aliexpress.adc.config.d.d.h("prerender_activity_id", "300003448");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (Uri uri : list) {
            String strG = er.a.g(uri);
            if (strG.length() != 0) {
                if (!w.u(strH, strG, false)) {
                    switch (strG.hashCode()) {
                        case 1135166647:
                            if (strG.equals("300000444")) {
                                arrayList4.add(uri);
                            } else {
                                arrayList6.add(uri);
                            }
                            break;
                        case 1135167513:
                            if (strG.equals("300000512")) {
                                arrayList2.add(uri);
                            } else {
                                arrayList6.add(uri);
                            }
                            break;
                        case 1135197276:
                            if (strG.equals("300001505")) {
                                arrayList5.add(uri);
                            } else {
                                arrayList6.add(uri);
                            }
                            break;
                        case 1135228209:
                            if (strG.equals("300002660")) {
                                arrayList3.add(uri);
                            } else {
                                arrayList6.add(uri);
                            }
                            break;
                        default:
                            arrayList6.add(uri);
                            break;
                    }
                } else {
                    arrayList.add(uri);
                }
            }
        }
        try {
            Iterator it = r.g(new List[]{arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6}).iterator();
            while (it.hasNext()) {
                for (Uri uri2 : (List) it.next()) {
                    com.aliexpress.adc.config.e eVar = com.aliexpress.adc.config.e.d;
                    if (linkedHashMap.size() < eVar.e(5, "cdn_html_prefetch_request_max_size") && e(er.a.g(uri2)) && (j.a.d(uri2) || eVar.w(uri2))) {
                        linkedHashMap.put(er.a.m(uri2), uri2);
                    }
                }
            }
            Result.constructor-impl(kotlin.l.a);
            return linkedHashMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMap;
        }
    }

    public final boolean e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978291382")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1978291382", new Object[]{this, str})).booleanValue();
        }
        if (w.u(com.aliexpress.adc.config.d.d.h("prerender_activity_id", "300003448"), str, false)) {
            return true;
        }
        com.aliexpress.adc.config.e eVar = com.aliexpress.adc.config.e.d;
        return eVar.j("cdn_html_prefetch_white_activity", eVar.D()).contains(str);
    }
}
