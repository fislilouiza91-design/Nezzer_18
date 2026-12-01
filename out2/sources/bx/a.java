package bx;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.category.module.content.floor.item.CategoryItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.floor.product.b;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.common.floor.product.b
    @NotNull
    public final ANCHolder<d> s(@NotNull FrameLayout frameLayout, @Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343025904")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-343025904", new Object[]{this, frameLayout, recyclerView});
        }
        x0 x0VarU = u();
        com.aliexpress.android.aesearch.common.floor.product.a aVarT = t();
        i.f(aVarT, "callbacks");
        return new CategoryItemAHEFloorHolder(frameLayout, x0VarU, recyclerView, aVarT);
    }
}
