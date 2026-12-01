package y7;

import com.alibaba.aliexpress.android.search.activate.bean.ActivateBaseViewModel;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly7/a;", "Lcom/alibaba/aliexpress/android/search/activate/bean/ActivateBaseViewModel;", "<init>", "()V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class a extends ActivateBaseViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public NativeSuggestCellTypeBean f17237a;

    @Nullable
    public final NativeSuggestCellTypeBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2065467464") ? (NativeSuggestCellTypeBean) iSurgeon.surgeon$dispatch("-2065467464", new Object[]{this}) : this.f17237a;
    }

    public final void O0(@Nullable NativeSuggestCellTypeBean nativeSuggestCellTypeBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475834064")) {
            iSurgeon.surgeon$dispatch("-475834064", new Object[]{this, nativeSuggestCellTypeBean});
        } else {
            this.f17237a = nativeSuggestCellTypeBean;
        }
    }

    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1761940360")) {
            return (String) iSurgeon.surgeon$dispatch("-1761940360", new Object[]{this});
        }
        return getTItemType() + "_normal";
    }
}
