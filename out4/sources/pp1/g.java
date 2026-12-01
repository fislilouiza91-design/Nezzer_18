package pp1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.model.LoadingItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<T extends LoadingItem> extends e<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // pp1.e
    public final void W(@NonNull RecyclerView.Adapter adapter, @Nullable Object obj, int i) {
        LoadingItem loadingItem = (LoadingItem) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512298289")) {
            iSurgeon.surgeon$dispatch("512298289", new Object[]{this, adapter, loadingItem, Integer.valueOf(i)});
        }
    }
}
