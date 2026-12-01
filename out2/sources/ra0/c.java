package ra0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.multitab.view.MultiTabTitle;
import com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends TabLayoutV2.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final tj0.b a;

    public c(@NotNull View view) {
        super(view);
        this.a = new tj0.b(((RecyclerView.ViewHolder) this).itemView);
    }

    @Override // com.aliexpress.channel.hybrid.multitab.view.TabLayoutV2.e
    public final void S(@NotNull MultiTabTitle multiTabTitle, int i, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981331911")) {
            iSurgeon.surgeon$dispatch("-981331911", new Object[]{this, multiTabTitle, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        i.f(multiTabTitle, "tabBean");
        setIsRecyclable(false);
        tj0.b bVar = this.a;
        if (z) {
            bVar.l(0, 8);
        } else if (z2) {
            bVar.l(8, 0);
        } else {
            bVar.l(8, 8);
        }
        String curTextTitle = multiTabTitle.getCurTextTitle();
        bVar.p(2131366654, multiTabTitle.getCurTitleColor(), 2131099803);
        if (multiTabTitle.isSelected()) {
            bVar.q(2131366654, 2131166667);
        } else {
            bVar.q(2131366654, 2131166662);
        }
        bVar.o(2131366654, curTextTitle);
        bVar.j(2131366654, multiTabTitle.isSelected());
    }
}
