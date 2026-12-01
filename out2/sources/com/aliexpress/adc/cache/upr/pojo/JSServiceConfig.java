package com.aliexpress.adc.cache.upr.pojo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.UprManager;
import com.aliexpress.adc.utils.g;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/JSServiceConfig;", "Ljava/io/Serializable;", "()V", "jsContent", InitSecurityBridge.BLANK_STRING, "getJsContent", "()Ljava/lang/String;", "setJsContent", "(Ljava/lang/String;)V", "names", InitSecurityBridge.BLANK_STRING, "getNames", "()Ljava/util/List;", "setNames", "(Ljava/util/List;)V", "paths", "getPaths", "setPaths", DialogData.ActionBtn.ACTION_URL, "getUrl", "setUrl", "getJSService", "Lcom/aliexpress/adc/cache/upr/pojo/JSServiceResult;", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJSServiceConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSServiceConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1855#2,2:76\n*S KotlinDebug\n*F\n+ 1 JSServiceConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceConfig\n*L\n56#1:76,2\n*E\n"})
public final class JSServiceConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String ESSENTIAL_MODULE = "feloader";

    @Nullable
    private String jsContent = InitSecurityBridge.BLANK_STRING;

    @Nullable
    private List<String> names;

    @Nullable
    private List<String> paths;

    @Nullable
    private String url;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/JSServiceConfig$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "ESSENTIAL_MODULE", InitSecurityBridge.BLANK_STRING, "parseFromJSONObject", "Lcom/aliexpress/adc/cache/upr/pojo/JSServiceConfig;", "jsonObject", "Lcom/alibaba/fastjson/JSONObject;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJSServiceConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSServiceConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceConfig$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1855#2,2:76\n1855#2,2:78\n*S KotlinDebug\n*F\n+ 1 JSServiceConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceConfig$Companion\n*L\n31#1:76,2\n34#1:78,2\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final JSServiceConfig parseFromJSONObject(@Nullable JSONObject jsonObject) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-246568915")) {
                return (JSServiceConfig) iSurgeon.surgeon$dispatch("-246568915", new Object[]{this, jsonObject});
            }
            if (jsonObject != null && (string = jsonObject.getString(DialogData.ActionBtn.ACTION_URL)) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Object obj = jsonObject.get("names");
                JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
                if (jSONArray != null) {
                    Iterator it = jSONArray.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().toString());
                    }
                }
                Object obj2 = jsonObject.get("paths");
                JSONArray jSONArray2 = obj2 instanceof JSONArray ? (JSONArray) obj2 : null;
                if (jSONArray2 != null) {
                    Iterator it2 = jSONArray2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(it2.next().toString());
                    }
                }
                if (!arrayList.isEmpty() && !arrayList2.isEmpty() && arrayList.size() == arrayList2.size()) {
                    JSServiceConfig jSServiceConfig = new JSServiceConfig();
                    jSServiceConfig.setNames(arrayList);
                    jSServiceConfig.setUrl(string);
                    jSServiceConfig.setPaths(arrayList2);
                    return jSServiceConfig;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    @Nullable
    public final JSServiceResult getJSService() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809208070")) {
            return (JSServiceResult) iSurgeon.surgeon$dispatch("-809208070", new Object[]{this});
        }
        String str = this.url;
        if (str == null || !UprManager.a.i().c(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<String> list = this.paths;
        if (list != null) {
            Iterator<T> it = list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                String strC = g.c((String) it.next());
                arrayList.add(strC);
                if (w.u(strC, ESSENTIAL_MODULE, false)) {
                    z2 = true;
                }
            }
            z = z2;
        }
        if (!z) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        List<String> list2 = this.names;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
        return new JSServiceResult(arrayList2, str, arrayList, this.jsContent);
    }

    @Nullable
    public final String getJsContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "815369434") ? (String) iSurgeon.surgeon$dispatch("815369434", new Object[]{this}) : this.jsContent;
    }

    @Nullable
    public final List<String> getNames() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "898793177") ? (List) iSurgeon.surgeon$dispatch("898793177", new Object[]{this}) : this.names;
    }

    @Nullable
    public final List<String> getPaths() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-653661441") ? (List) iSurgeon.surgeon$dispatch("-653661441", new Object[]{this}) : this.paths;
    }

    @Nullable
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "589002009") ? (String) iSurgeon.surgeon$dispatch("589002009", new Object[]{this}) : this.url;
    }

    public final void setJsContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836411100")) {
            iSurgeon.surgeon$dispatch("1836411100", new Object[]{this, str});
        } else {
            this.jsContent = str;
        }
    }

    public final void setNames(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121912235")) {
            iSurgeon.surgeon$dispatch("121912235", new Object[]{this, list});
        } else {
            this.names = list;
        }
    }

    public final void setPaths(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759540667")) {
            iSurgeon.surgeon$dispatch("-759540667", new Object[]{this, list});
        } else {
            this.paths = list;
        }
    }

    public final void setUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797226115")) {
            iSurgeon.surgeon$dispatch("-1797226115", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }
}
