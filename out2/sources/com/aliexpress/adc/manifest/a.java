package com.aliexpress.adc.manifest;

import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.utils.l;
import com.aliexpress.adc.utils.v;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Callable<ManifestModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public Uri a;
    public int b;

    @NotNull
    public ConcurrentHashMap c;

    /* JADX WARN: Code duplicated, block: B:40:0x0134  */
    /* JADX WARN: Code duplicated, block: B:42:0x0148  */
    /* JADX WARN: Code duplicated, block: B:45:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:0x0182  */
    /* JADX WARN: Code duplicated, block: B:58:0x019f  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    public final ManifestModel call() {
        char c;
        char c2;
        String jSONString;
        String jSONString2;
        ManifestModel manifestModel;
        ISurgeon iSurgeon;
        Object object;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1677704516")) {
            return (ManifestModel) iSurgeon2.surgeon$dispatch("1677704516", new Object[]{this});
        }
        l.b bVarF = new l.b().f("RequestManifestTask");
        int i = this.b;
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.c;
        ManifestProperty manifestProperty = (ManifestProperty) concurrentHashMap.get(numValueOf);
        if (manifestProperty == null) {
            manifestProperty = new ManifestProperty();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "-874580947")) {
            Uri uri = this.a;
            if ("true".equals(uri.getQueryParameter("pha"))) {
                jSONString2 = null;
            } else {
                String strJ = er.a.a.j(uri);
                if (strJ == null) {
                    strJ = ManifestProperty.FetchType.DEFAULT;
                }
                JSONObject jSONObjectC = ManifestManager.c.c(strJ);
                c = 1;
                if (jSONObjectC != null) {
                    JSONArray jSONArray = jSONObjectC.getJSONArray("pages");
                    if (jSONArray == null || jSONArray.isEmpty()) {
                        c2 = 0;
                        JSONArray jSONArray2 = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        String string = uri.toString();
                        i.e(string, "mUri.toString()");
                        jSONObject.put(DialogData.ActionBtn.ACTION_URL, string);
                        jSONObject.put("path", string);
                        jSONObject.put("manifest_preset", Boolean.TRUE);
                        jSONArray2.add(jSONObject);
                        jSONObjectC.put("pages", jSONArray2);
                    } else {
                        Object obj = jSONArray.get(0);
                        c2 = 0;
                        if (obj instanceof JSONObject) {
                            String string2 = uri.toString();
                            i.e(string2, "mUri.toString()");
                            Map map = (Map) obj;
                            map.put("path", string2);
                            map.put(DialogData.ActionBtn.ACTION_URL, string2);
                            map.put("manifest_preset", Boolean.TRUE);
                        }
                    }
                    jSONString = jSONObjectC.toJSONString();
                    manifestProperty.f = ManifestProperty.FetchType.CONFIG;
                } else {
                    c2 = 0;
                    jSONString = null;
                }
                if (jSONString == null) {
                    JSONArray jSONArray3 = new JSONArray();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    String string3 = uri.toString();
                    i.e(string3, "mUri.toString()");
                    jSONObject2.put(DialogData.ActionBtn.ACTION_URL, string3);
                    jSONObject2.put("path", string3);
                    String queryParameter = uri.getQueryParameter("enable_pull_refresh");
                    if (queryParameter != null) {
                        jSONObject2.put("enable_pull_refresh", queryParameter);
                    }
                    jSONObject2.put("manifest_preset", Boolean.TRUE);
                    jSONArray3.add(jSONObject2);
                    jSONObject3.put("pages", jSONArray3);
                    jSONString2 = jSONObject3.toJSONString();
                    manifestProperty.f = ManifestProperty.FetchType.DEFAULT;
                } else {
                    jSONString2 = jSONString;
                }
            }
            ManifestProperty.FetchType.CACHE.equals(manifestProperty.f);
            if (jSONString2 != null) {
                Long lA = v.a();
                i.e(lA, "uptimeMillis()");
                long jLongValue = lA.longValue();
                manifestProperty.c = jLongValue;
                manifestProperty.b = jLongValue;
                if (bVarF != null) {
                    bVarF.g("processManifestPreset");
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-258062914")) {
                    Object[] objArr = new Object[2];
                    objArr[c2] = this;
                    objArr[c] = jSONString2;
                    manifestModel = (ManifestModel) iSurgeon.surgeon$dispatch("-258062914", objArr);
                } else {
                    try {
                        object = JSON.parseObject(jSONString2, ManifestModel.class);
                        try {
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th) {
                            th = th;
                            Result.constructor-impl(g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        object = null;
                    }
                    manifestModel = (ManifestModel) object;
                }
                if (manifestModel != null) {
                    manifestModel.version = jSONString2.hashCode();
                    manifestModel.manifestProperty = manifestProperty;
                    concurrentHashMap.remove(Integer.valueOf(i));
                }
                Long lA2 = v.a();
                i.e(lA2, "uptimeMillis()");
                manifestProperty.d = lA2.longValue();
            } else {
                manifestModel = null;
            }
            if (bVarF != null) {
                bVarF.g("parseObject");
            }
            if (bVarF != null) {
                bVarF.d();
            }
            return manifestModel;
        }
        jSONString2 = (String) iSurgeon3.surgeon$dispatch("-874580947", new Object[]{this, manifestProperty});
        c = 1;
        c2 = 0;
        ManifestProperty.FetchType.CACHE.equals(manifestProperty.f);
        if (jSONString2 != null) {
            Long lA3 = v.a();
            i.e(lA3, "uptimeMillis()");
            long jLongValue2 = lA3.longValue();
            manifestProperty.c = jLongValue2;
            manifestProperty.b = jLongValue2;
            if (bVarF != null) {
                bVarF.g("processManifestPreset");
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-258062914")) {
                Object[] objArr2 = new Object[2];
                objArr2[c2] = this;
                objArr2[c] = jSONString2;
                manifestModel = (ManifestModel) iSurgeon.surgeon$dispatch("-258062914", objArr2);
            } else {
                object = JSON.parseObject(jSONString2, ManifestModel.class);
                Result.constructor-impl(kotlin.l.a);
                manifestModel = (ManifestModel) object;
            }
            if (manifestModel != null) {
                manifestModel.version = jSONString2.hashCode();
                manifestModel.manifestProperty = manifestProperty;
                concurrentHashMap.remove(Integer.valueOf(i));
            }
            Long lA4 = v.a();
            i.e(lA4, "uptimeMillis()");
            manifestProperty.d = lA4.longValue();
        } else {
            manifestModel = null;
        }
        if (bVarF != null) {
            bVarF.g("parseObject");
        }
        if (bVarF != null) {
            bVarF.d();
        }
        return manifestModel;
    }
}
