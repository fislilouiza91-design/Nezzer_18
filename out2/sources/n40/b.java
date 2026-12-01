package n40;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends l40.a.AbstractC0158a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l40.a.AbstractC0158a
    public final void S(@NotNull l40.a.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953445016")) {
            iSurgeon.surgeon$dispatch("953445016", new Object[]{this, bVar});
            return;
        }
        if (bVar.b() == 3) {
            String str = (String) bVar.a();
            AppCompatTextView appCompatTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365384);
            if (appCompatTextViewFindViewById == null) {
                return;
            }
            appCompatTextViewFindViewById.setText(str);
        }
    }
}
