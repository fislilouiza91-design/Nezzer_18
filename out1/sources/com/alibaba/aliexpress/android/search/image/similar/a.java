package com.alibaba.aliexpress.android.search.image.similar;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/similar/a;", "Lw9/a;", "<init>", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ImageSearchSimilarBeanV3 f7312a;

    @Nullable
    public final ImageSearchSimilarBeanV3 N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "258152037") ? (ImageSearchSimilarBeanV3) iSurgeon.surgeon$dispatch("258152037", new Object[]{this}) : this.f7312a;
    }

    public final void O0(@Nullable ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1536495251")) {
            iSurgeon.surgeon$dispatch("1536495251", new Object[]{this, imageSearchSimilarBeanV3});
        } else {
            this.f7312a = imageSearchSimilarBeanV3;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "839785612") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("839785612", new Object[]{this}) : this.f7312a;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325708163")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-325708163", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        ImageSearchSimilarBeanV3 imageSearchSimilarBeanV3 = this.f7312a;
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        return i.a(imageSearchSimilarBeanV3, aVar2 != null ? aVar2.f7312a : null);
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-736449595")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-736449595", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return aVar instanceof a;
    }
}
