package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v {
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

    public v(@NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = appCompatTextView;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = textView4;
    }

    @NonNull
    public static v a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "25822539")) {
            return (v) iSurgeon.surgeon$dispatch("25822539", new Object[]{view});
        }
        int i = 2131364775;
        if (((LinearLayout) view.findViewById(2131364775)) != null) {
            i = 2131367179;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367179);
            if (appCompatTextViewFindViewById != null) {
                i = 2131367244;
                TextView textView = (TextView) view.findViewById(2131367244);
                if (textView != null) {
                    i = 2131367275;
                    TextView textView2 = (TextView) view.findViewById(2131367275);
                    if (textView2 != null) {
                        i = 2131367854;
                        TextView textView3 = (TextView) view.findViewById(2131367854);
                        if (textView3 != null) {
                            i = 2131368062;
                            TextView textView4 = (TextView) view.findViewById(2131368062);
                            if (textView4 != null) {
                                return new v(appCompatTextViewFindViewById, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
