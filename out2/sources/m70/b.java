package m70;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class b extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @ColorInt
    public final int a;

    @ColorInt
    public final int b;

    @ColorInt
    public final int c;

    public b(@NotNull View view) {
        super(view);
        this.a = ContextCompat.b(view.getContext(), 2131100135);
        this.b = ContextCompat.b(view.getContext(), 2131099903);
        this.c = ContextCompat.b(view.getContext(), 2131100133);
    }

    public abstract void S(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue);

    public final int T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2113444643") ? ((Integer) iSurgeon.surgeon$dispatch("-2113444643", new Object[]{this})).intValue() : this.a;
    }

    public final int U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1317972929") ? ((Integer) iSurgeon.surgeon$dispatch("1317972929", new Object[]{this})).intValue() : this.c;
    }

    public final int V() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "184683330") ? ((Integer) iSurgeon.surgeon$dispatch("184683330", new Object[]{this})).intValue() : this.b;
    }
}
