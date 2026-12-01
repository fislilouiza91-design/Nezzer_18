package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextView a;

    @NonNull
    public final TextView b;

    public h(@NonNull TextView textView, @NonNull TextView textView2) {
        this.a = textView;
        this.b = textView2;
    }

    @NonNull
    public static h a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514048793")) {
            return (h) iSurgeon.surgeon$dispatch("514048793", new Object[]{view});
        }
        int i = 2131367142;
        TextView textView = (TextView) view.findViewById(2131367142);
        if (textView != null) {
            i = 2131367205;
            TextView textView2 = (TextView) view.findViewById(2131367205);
            if (textView2 != null) {
                i = 2131368062;
                if (((TextView) view.findViewById(2131368062)) != null) {
                    return new h(textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
