package com.aliexpress.adc.cache.pojo;

import as.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.h;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0007\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lcom/aliexpress/adc/cache/pojo/UrlResourceRequest;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "comboUrls", InitSecurityBridge.BLANK_STRING, "isOfflineResource", "sandboxNamespace", "Las/e;", "webRequest", "<init>", "(Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Las/e;)V", "getComboPaths", "()Ljava/util/List;", InitSecurityBridge.BLANK_STRING, "getRequestHeaders", "()Ljava/util/Map;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Z", "()Z", "getSandboxNamespace", "Las/e;", "isCombo", "setCombo", "(Z)V", InitSecurityBridge.BLANK_STRING, "reqUrlList", "Ljava/util/List;", "getReqUrlList", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUrlResourceRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UrlResourceRequest.kt\ncom/aliexpress/adc/cache/pojo/UrlResourceRequest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1855#2,2:54\n1855#2,2:56\n*S KotlinDebug\n*F\n+ 1 UrlResourceRequest.kt\ncom/aliexpress/adc/cache/pojo/UrlResourceRequest\n*L\n29#1:54,2\n41#1:56,2\n*E\n"})
public final class UrlResourceRequest {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean isCombo;
    private final boolean isOfflineResource;

    @NotNull
    private final List<String> reqUrlList;

    @Nullable
    private final String sandboxNamespace;

    @NotNull
    private final String url;

    @Nullable
    private final e webRequest;

    public UrlResourceRequest(@NotNull String str, @Nullable List<String> list, boolean z, @Nullable String str2, @Nullable e eVar) {
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        this.url = str;
        this.isOfflineResource = z;
        this.sandboxNamespace = str2;
        this.webRequest = eVar;
        ArrayList arrayList = new ArrayList();
        this.reqUrlList = arrayList;
        List<String> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            this.isCombo = true;
            arrayList.addAll(list2);
            return;
        }
        boolean zE = h.e(str);
        this.isCombo = zE;
        if (!zE) {
            arrayList.add(str);
            return;
        }
        Iterator<T> it = h.a(str).iterator();
        while (it.hasNext()) {
            this.reqUrlList.add((String) it.next());
        }
    }

    @NotNull
    public final List<String> getComboPaths() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923565060")) {
            return (List) iSurgeon.surgeon$dispatch("1923565060", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<T> it = this.reqUrlList.iterator();
            while (it.hasNext()) {
                arrayList.add(h.d((String) it.next()));
            }
            Result.constructor-impl(l.a);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return arrayList;
        }
    }

    @NotNull
    public final List<String> getReqUrlList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-499999629") ? (List) iSurgeon.surgeon$dispatch("-499999629", new Object[]{this}) : this.reqUrlList;
    }

    @NotNull
    public final Map<String, String> getRequestHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329693889")) {
            return (Map) iSurgeon.surgeon$dispatch("329693889", new Object[]{this});
        }
        e eVar = this.webRequest;
        Map<String, String> requestHeaders = eVar != null ? eVar.getRequestHeaders() : null;
        return requestHeaders == null ? new LinkedHashMap() : requestHeaders;
    }

    @Nullable
    public final String getSandboxNamespace() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37399567") ? (String) iSurgeon.surgeon$dispatch("-37399567", new Object[]{this}) : this.sandboxNamespace;
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-93819224") ? (String) iSurgeon.surgeon$dispatch("-93819224", new Object[]{this}) : this.url;
    }

    public final boolean isCombo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-656931943") ? ((Boolean) iSurgeon.surgeon$dispatch("-656931943", new Object[]{this})).booleanValue() : this.isCombo;
    }

    public final boolean isOfflineResource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "485313974") ? ((Boolean) iSurgeon.surgeon$dispatch("485313974", new Object[]{this})).booleanValue() : this.isOfflineResource;
    }

    public final void setCombo(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962917487")) {
            iSurgeon.surgeon$dispatch("1962917487", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isCombo = z;
        }
    }

    public /* synthetic */ UrlResourceRequest(String str, List list, boolean z, String str2, e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : eVar);
    }
}
