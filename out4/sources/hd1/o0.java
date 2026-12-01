package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    public o0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
    }

    @NonNull
    public static o0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201453171")) {
            return (o0) iSurgeon.surgeon$dispatch("1201453171", new Object[]{view});
        }
        int i = 2131367061;
        if (view.findViewById(2131367061) != null) {
            i = 2131367211;
            TextView textView = (TextView) view.findViewById(2131367211);
            if (textView != null) {
                i = 2131368062;
                TextView textView2 = (TextView) view.findViewById(2131368062);
                if (textView2 != null) {
                    return new o0((ConstraintLayout) view, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "411302564") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("411302564", new Object[]{this}) : this.a;
    }
}
