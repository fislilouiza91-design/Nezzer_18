package hb;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.aliexpress.android.search.image.viewmore.ImageSearchViewMoreBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lhb/a;", "Lw9/a;", "<init>", "()V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ImageSearchViewMoreBean f13736a;

    @Nullable
    public final ImageSearchViewMoreBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-923855906") ? (ImageSearchViewMoreBean) iSurgeon.surgeon$dispatch("-923855906", new Object[]{this}) : this.f13736a;
    }

    public final void O0(@Nullable ImageSearchViewMoreBean imageSearchViewMoreBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106740892")) {
            iSurgeon.surgeon$dispatch("2106740892", new Object[]{this, imageSearchViewMoreBean});
        } else {
            this.f13736a = imageSearchViewMoreBean;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2003271772") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("-2003271772", new Object[]{this}) : this.f13736a;
    }

    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827923045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("827923045", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        ImageSearchViewMoreBean imageSearchViewMoreBean = this.f13736a;
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        return i.a(imageSearchViewMoreBean, aVar2 != null ? aVar2.f13736a : null);
    }

    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328516899")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1328516899", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "other");
        return aVar instanceof a;
    }
}
