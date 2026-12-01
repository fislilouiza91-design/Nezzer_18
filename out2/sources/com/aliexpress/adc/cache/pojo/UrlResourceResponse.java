package com.aliexpress.adc.cache.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010R#\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/aliexpress/adc/cache/pojo/UrlResourceResponse;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/adc/cache/pojo/UrlResourceRequest;", "request", "<init>", "(Lcom/aliexpress/adc/cache/pojo/UrlResourceRequest;)V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "content", "Lkotlin/l;", "addComboContent", "(Ljava/lang/String;Ljava/lang/String;)V", "addInvalidUrl", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "isValid", "()Z", "isPartialValid", InitSecurityBridge.BLANK_STRING, "getComboSize", "()I", "getInvalidUrlSize", "getContent", "()Ljava/lang/String;", "getInvalidUrl", "Lcom/aliexpress/adc/cache/pojo/UrlResourceRequest;", "getRequest", "()Lcom/aliexpress/adc/cache/pojo/UrlResourceRequest;", "isCombo", "Z", "Ljava/util/concurrent/ConcurrentHashMap;", "comboContents", "Ljava/util/concurrent/ConcurrentHashMap;", "getComboContents", "()Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "invalidUrlList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "getInvalidUrlList", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUrlResourceResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UrlResourceResponse.kt\ncom/aliexpress/adc/cache/pojo/UrlResourceResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1855#2,2:85\n*S KotlinDebug\n*F\n+ 1 UrlResourceResponse.kt\ncom/aliexpress/adc/cache/pojo/UrlResourceResponse\n*L\n69#1:85,2\n*E\n"})
public final class UrlResourceResponse {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final ConcurrentHashMap<String, String> comboContents;

    @NotNull
    private final CopyOnWriteArrayList<String> invalidUrlList;
    private final boolean isCombo;

    @NotNull
    private final UrlResourceRequest request;

    public UrlResourceResponse(@NotNull UrlResourceRequest urlResourceRequest) {
        i.f(urlResourceRequest, "request");
        this.request = urlResourceRequest;
        this.isCombo = urlResourceRequest.isCombo();
        this.comboContents = new ConcurrentHashMap<>();
        this.invalidUrlList = new CopyOnWriteArrayList<>();
    }

    public final void addComboContent(@NotNull String url, @NotNull String content) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2034191285")) {
            iSurgeon.surgeon$dispatch("-2034191285", new Object[]{this, url, content});
            return;
        }
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        i.f(content, "content");
        this.comboContents.put(url, content);
    }

    public final void addInvalidUrl(@NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910362420")) {
            iSurgeon.surgeon$dispatch("1910362420", new Object[]{this, url});
            return;
        }
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        if (this.invalidUrlList.contains(url)) {
            return;
        }
        this.invalidUrlList.add(url);
    }

    @NotNull
    public final ConcurrentHashMap<String, String> getComboContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-295676303") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("-295676303", new Object[]{this}) : this.comboContents;
    }

    public final int getComboSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "581668481") ? ((Integer) iSurgeon.surgeon$dispatch("581668481", new Object[]{this})).intValue() : this.comboContents.size();
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852786332")) {
            return (String) iSurgeon.surgeon$dispatch("1852786332", new Object[]{this});
        }
        if (!isValid()) {
            return null;
        }
        if (!this.isCombo) {
            Collection<String> collectionValues = this.comboContents.values();
            i.e(collectionValues, "comboContents.values");
            return (String) y.F(collectionValues);
        }
        List<String> reqUrlList = this.request.getReqUrlList();
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = reqUrlList.iterator();
        while (it.hasNext()) {
            sb.append(this.comboContents.get((String) it.next()));
        }
        return sb.toString();
    }

    @NotNull
    public final String getInvalidUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1075518485") ? (String) iSurgeon.surgeon$dispatch("-1075518485", new Object[]{this}) : y.N(this.invalidUrlList, ",", (String) null, (String) null, (l) null, 62);
    }

    @NotNull
    public final CopyOnWriteArrayList<String> getInvalidUrlList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "166622788") ? (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("166622788", new Object[]{this}) : this.invalidUrlList;
    }

    public final int getInvalidUrlSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-151584377") ? ((Integer) iSurgeon.surgeon$dispatch("-151584377", new Object[]{this})).intValue() : this.invalidUrlList.size();
    }

    @NotNull
    public final UrlResourceRequest getRequest() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "822666821") ? (UrlResourceRequest) iSurgeon.surgeon$dispatch("822666821", new Object[]{this}) : this.request;
    }

    public final boolean isCombo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-281569917") ? ((Boolean) iSurgeon.surgeon$dispatch("-281569917", new Object[]{this})).booleanValue() : this.isCombo;
    }

    public final boolean isPartialValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412482374")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1412482374", new Object[]{this})).booleanValue();
        }
        return this.isCombo && this.comboContents.size() > 0 && this.comboContents.size() < this.request.getReqUrlList().size() && this.invalidUrlList.size() > 0;
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090553771")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1090553771", new Object[]{this})).booleanValue();
        }
        if (this.isCombo) {
            return this.comboContents.size() == this.request.getReqUrlList().size();
        }
        return !this.comboContents.isEmpty();
    }
}
