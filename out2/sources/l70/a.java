package l70;

import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.component.desc.AISkuBaseTextViewHolder;
import com.aliexpress.android.moduleaisku.util.w;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w a;

    public a(@NotNull w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607607070")) {
            return (AISkuBaseTextViewHolder) iSurgeon.surgeon$dispatch("1607607070", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        AppCompatTextView appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return new AISkuBaseTextViewHolder(appCompatTextView, this.a);
    }
}
