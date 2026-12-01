package com.alibaba.aliexpress.android.search.image.rapid;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/d;", "Lw9/a;", "<init>", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ImageSearchRapidFilterBean f7292a;

    @Nullable
    public final ImageSearchRapidFilterBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-794331434") ? (ImageSearchRapidFilterBean) iSurgeon.surgeon$dispatch("-794331434", new Object[]{this}) : this.f7292a;
    }

    public final void O0(@Nullable ImageSearchRapidFilterBean imageSearchRapidFilterBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358980716")) {
            iSurgeon.surgeon$dispatch("1358980716", new Object[]{this, imageSearchRapidFilterBean});
        } else {
            this.f7292a = imageSearchRapidFilterBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1129003016") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-1129003016", new Object[]{this}) : this.f7292a;
    }
}
