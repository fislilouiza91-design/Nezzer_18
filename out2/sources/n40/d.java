package n40;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends l40.a.AbstractC0158a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l40.a.AbstractC0158a
    public final void S(@NotNull l40.a.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "395272539")) {
            iSurgeon.surgeon$dispatch("395272539", new Object[]{this, bVar});
            return;
        }
        if (bVar.b() == 4) {
            float fFloatValue = ((Float) bVar.a()).floatValue();
            LinearLayout linearLayout = (LinearLayout) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365386);
            ViewGroup.LayoutParams layoutParams = linearLayout == null ? null : linearLayout.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = com.aliexpress.service.utils.a.a(linearLayout.getContext(), fFloatValue);
        }
    }
}
