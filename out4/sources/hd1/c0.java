package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatTextView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    public c0(@NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.a = appCompatTextView;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = textView4;
        this.f = textView5;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848150667")) {
            return (c0) iSurgeon.surgeon$dispatch("-848150667", new Object[]{view});
        }
        int i = 2131364774;
        if (((LinearLayout) view.findViewById(2131364774)) != null) {
            i = 2131364775;
            if (((LinearLayout) view.findViewById(2131364775)) != null) {
                i = 2131367179;
                AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367179);
                if (appCompatTextViewFindViewById != null) {
                    i = 2131367458;
                    TextView textView = (TextView) view.findViewById(2131367458);
                    if (textView != null) {
                        i = 2131367703;
                        TextView textView2 = (TextView) view.findViewById(2131367703);
                        if (textView2 != null) {
                            i = 2131367704;
                            TextView textView3 = (TextView) view.findViewById(2131367704);
                            if (textView3 != null) {
                                i = 2131367854;
                                TextView textView4 = (TextView) view.findViewById(2131367854);
                                if (textView4 != null) {
                                    i = 2131368062;
                                    TextView textView5 = (TextView) view.findViewById(2131368062);
                                    if (textView5 != null) {
                                        return new c0(appCompatTextViewFindViewById, textView, textView2, textView3, textView4, textView5);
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
