package n40;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends l40.a.AbstractC0158a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l40.a.AbstractC0158a
    public final void S(@NotNull l40.a.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777877134")) {
            iSurgeon.surgeon$dispatch("777877134", new Object[]{this, bVar});
            return;
        }
        if (bVar.b() == 0) {
            String str = (String) bVar.a();
            AppCompatTextView appCompatTextViewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365382);
            if (appCompatTextViewFindViewById == null) {
                return;
            }
            appCompatTextViewFindViewById.setText(str);
        }
    }
}
