package ld0;

import androidx.recyclerview.widget.DiffUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.product.Product;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends DiffUtil.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList<Product> a;

    @NotNull
    public final ArrayList<Product> b;

    public j(@NotNull ArrayList<Product> arrayList, @NotNull ArrayList<Product> arrayList2) {
        kotlin.jvm.internal.i.g(arrayList, "oldList");
        kotlin.jvm.internal.i.g(arrayList2, "newList");
        this.a = arrayList;
        this.b = arrayList2;
    }

    public final boolean areContentsTheSame(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-15675847")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-15675847", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return false;
    }

    public final boolean areItemsTheSame(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2110488571") ? ((Boolean) iSurgeon.surgeon$dispatch("-2110488571", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue() : kotlin.jvm.internal.i.a(this.a.get(i).getProductId(), this.b.get(i).getProductId());
    }

    @Nullable
    public final Object getChangePayload(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815729380")) {
            return iSurgeon.surgeon$dispatch("-1815729380", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        if (kotlin.jvm.internal.i.a(this.a.get(i).getProductId(), this.b.get(i).getProductId())) {
            return Boolean.TRUE;
        }
        return null;
    }

    public final int getNewListSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774507448") ? ((Integer) iSurgeon.surgeon$dispatch("-774507448", new Object[]{this})).intValue() : this.b.size();
    }

    public final int getOldListSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1491491487") ? ((Integer) iSurgeon.surgeon$dispatch("-1491491487", new Object[]{this})).intValue() : this.a.size();
    }
}
