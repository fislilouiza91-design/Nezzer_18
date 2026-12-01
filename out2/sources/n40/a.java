package n40;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends l40.a.AbstractC0158a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // l40.a.AbstractC0158a
    public final void S(@NotNull l40.a.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124238611")) {
            iSurgeon.surgeon$dispatch("-124238611", new Object[]{this, bVar});
            return;
        }
        if (bVar.b() == 2) {
            if (bVar.a() instanceof String) {
                String str = (String) bVar.a();
                TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365381);
                if (textView == null) {
                    return;
                }
                textView.setText(str);
                return;
            }
            if (bVar.a() instanceof SpannableStringBuilder) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.a();
                TextView textView2 = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131365381);
                if (textView2 != null) {
                    textView2.setText(spannableStringBuilder);
                }
                if (textView2 == null) {
                    return;
                }
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
    }
}
