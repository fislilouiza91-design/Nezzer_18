package n40;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends l40.a.AbstractC0158a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l40.a.AbstractC0158a
    public final void S(@NotNull l40.a.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719843949")) {
            iSurgeon.surgeon$dispatch("1719843949", new Object[]{this, bVar});
            return;
        }
        if (bVar.b() == 1) {
            l40.e eVar = (l40.e) bVar.a();
            ImageView imageView = (ImageView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365383);
            if (imageView != null) {
                imageView.setImageResource(eVar.b());
            }
            TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365387);
            if (textView != null) {
                textView.setText(eVar.c());
            }
            if (x.c(eVar.a())) {
                TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365380);
                if (textView2 == null) {
                    return;
                }
                textView2.setVisibility(8);
                return;
            }
            TextView textView3 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365380);
            if (textView3 == null) {
                return;
            }
            textView3.setText(eVar.a());
        }
    }
}
