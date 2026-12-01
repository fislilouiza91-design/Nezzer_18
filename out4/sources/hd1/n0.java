package hd1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    public n0(@NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = textView;
        this.b = textView2;
        this.c = textView3;
        this.d = textView4;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430905671")) {
            return (n0) iSurgeon.surgeon$dispatch("430905671", new Object[]{view});
        }
        int i = 2131362930;
        if (view.findViewById(2131362930) != null) {
            i = 2131364098;
            if (((ImageView) view.findViewById(2131364098)) != null) {
                i = 2131365779;
                TextView textView = (TextView) view.findViewById(2131365779);
                if (textView != null) {
                    i = 2131366829;
                    if (view.findViewById(2131366829) != null) {
                        i = 2131367313;
                        TextView textView2 = (TextView) view.findViewById(2131367313);
                        if (textView2 != null) {
                            i = 2131367545;
                            TextView textView3 = (TextView) view.findViewById(2131367545);
                            if (textView3 != null) {
                                i = 2131367692;
                                TextView textView4 = (TextView) view.findViewById(2131367692);
                                if (textView4 != null) {
                                    return new n0(textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
