package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final AppCompatTextView c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    public h0(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.a = linearLayout;
        this.b = view;
        this.c = appCompatTextView;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
        this.i = textView6;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592410265")) {
            return (h0) iSurgeon.surgeon$dispatch("1592410265", new Object[]{view});
        }
        int i = 2131362311;
        if (view.findViewById(2131362311) != null) {
            i = 2131364635;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(2131364635);
            if (linearLayout != null) {
                i = 2131366485;
                View viewFindViewById = view.findViewById(2131366485);
                if (viewFindViewById != null) {
                    i = 2131367061;
                    AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367061);
                    if (appCompatTextViewFindViewById != null) {
                        i = 2131367104;
                        TextView textView = (TextView) view.findViewById(2131367104);
                        if (textView != null) {
                            i = 2131367266;
                            TextView textView2 = (TextView) view.findViewById(2131367266);
                            if (textView2 != null) {
                                i = 2131367816;
                                TextView textView3 = (TextView) view.findViewById(2131367816);
                                if (textView3 != null) {
                                    i = 2131367817;
                                    TextView textView4 = (TextView) view.findViewById(2131367817);
                                    if (textView4 != null) {
                                        i = 2131368062;
                                        TextView textView5 = (TextView) view.findViewById(2131368062);
                                        if (textView5 != null) {
                                            i = 2131368115;
                                            TextView textView6 = (TextView) view.findViewById(2131368115);
                                            if (textView6 != null) {
                                                return new h0(linearLayout, viewFindViewById, appCompatTextViewFindViewById, textView, textView2, textView3, textView4, textView5, textView6);
                                            }
                                        }
                                    }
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
