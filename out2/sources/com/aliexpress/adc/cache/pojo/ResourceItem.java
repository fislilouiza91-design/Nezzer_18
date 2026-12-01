package com.aliexpress.adc.cache.pojo;

import android.text.TextUtils;
import as.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import d20.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/aliexpress/adc/cache/pojo/ResourceItem;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, ManifestProperty.FetchType.CACHE, InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "netRequestList", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", DialogData.ActionBtn.ACTION_URL, "Las/f;", "getResourceResponse", "(Ljava/lang/String;)Las/f;", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(ZLjava/lang/String;Ljava/util/List;)Lcom/aliexpress/adc/cache/pojo/ResourceItem;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "getCache", "Ljava/lang/String;", "getData", "Ljava/util/List;", "getNetRequestList", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ResourceItem {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final boolean cache;

    @Nullable
    private final String data;

    @Nullable
    private final List<String> netRequestList;

    public ResourceItem() {
        this(false, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResourceItem copy$default(ResourceItem resourceItem, boolean z, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = resourceItem.cache;
        }
        if ((i & 2) != 0) {
            str = resourceItem.data;
        }
        if ((i & 4) != 0) {
            list = resourceItem.netRequestList;
        }
        return resourceItem.copy(z, str, list);
    }

    public final boolean component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2098206510") ? ((Boolean) iSurgeon.surgeon$dispatch("-2098206510", new Object[]{this})).booleanValue() : this.cache;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1860962541") ? (String) iSurgeon.surgeon$dispatch("-1860962541", new Object[]{this}) : this.data;
    }

    @Nullable
    public final List<String> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-243386565") ? (List) iSurgeon.surgeon$dispatch("-243386565", new Object[]{this}) : this.netRequestList;
    }

    @NotNull
    public final ResourceItem copy(boolean cache, @Nullable String data, @Nullable List<String> netRequestList) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-825745630") ? (ResourceItem) iSurgeon.surgeon$dispatch("-825745630", new Object[]{this, Boolean.valueOf(cache), data, netRequestList}) : new ResourceItem(cache, data, netRequestList);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "318968739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("318968739", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceItem)) {
            return false;
        }
        ResourceItem resourceItem = (ResourceItem) other;
        return this.cache == resourceItem.cache && i.a(this.data, resourceItem.data) && i.a(this.netRequestList, resourceItem.netRequestList);
    }

    public final boolean getCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-978593254") ? ((Boolean) iSurgeon.surgeon$dispatch("-978593254", new Object[]{this})).booleanValue() : this.cache;
    }

    @Nullable
    public final String getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1846700072") ? (String) iSurgeon.surgeon$dispatch("-1846700072", new Object[]{this}) : this.data;
    }

    @Nullable
    public final List<String> getNetRequestList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-667574139") ? (List) iSurgeon.surgeon$dispatch("-667574139", new Object[]{this}) : this.netRequestList;
    }

    @Nullable
    public final f getResourceResponse(@NotNull String url) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013658988")) {
            return (f) iSurgeon.surgeon$dispatch("-1013658988", new Object[]{this, url});
        }
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        String str = this.data;
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return fs.f.a.b(url, this.data, this.netRequestList, this.cache);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638014118")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-638014118", new Object[]{this})).intValue();
        }
        boolean z = this.cache;
        int i = (z ? 1 : z) * 31;
        String str = this.data;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.netRequestList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885194774")) {
            return (String) iSurgeon.surgeon$dispatch("-1885194774", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ResourceItem(cache=");
        sb.append(this.cache);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", netRequestList=");
        return c.a(sb, this.netRequestList, ')');
    }

    public ResourceItem(boolean z, @Nullable String str, @Nullable List<String> list) {
        this.cache = z;
        this.data = str;
        this.netRequestList = list;
    }

    public /* synthetic */ ResourceItem(boolean z, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : list);
    }
}
