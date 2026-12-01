package fb;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.image.sortbar.ImageSortBarBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lfb/b;", "Lw9/a;", "<init>", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ImageSortBarBean f13326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13327b;

    @Nullable
    public final ImageSortBarBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415675224") ? (ImageSortBarBean) iSurgeon.surgeon$dispatch("-1415675224", new Object[]{this}) : this.f13326a;
    }

    public final boolean O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-439182238") ? ((Boolean) iSurgeon.surgeon$dispatch("-439182238", new Object[]{this})).booleanValue() : this.f13327b;
    }

    public final void P0(@Nullable ImageSortBarBean imageSortBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401298310")) {
            iSurgeon.surgeon$dispatch("-401298310", new Object[]{this, imageSortBarBean});
        } else {
            this.f13326a = imageSortBarBean;
        }
    }

    public final void S0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806509122")) {
            iSurgeon.surgeon$dispatch("1806509122", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f13327b = z10;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-982837888") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-982837888", new Object[]{this}) : this.f13326a;
    }
}
