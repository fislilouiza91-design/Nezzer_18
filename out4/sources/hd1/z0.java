package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.SharpView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final View b;

    @NonNull
    public final TextView c;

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
    public final AppCompatTextView i;

    @NonNull
    public final AppCompatTextView j;

    public z0(@NonNull RemoteImageView remoteImageView, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = remoteImageView;
        this.b = view;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = textView4;
        this.g = textView5;
        this.h = textView6;
        this.i = appCompatTextView;
        this.j = appCompatTextView2;
    }

    @NonNull
    public static z0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875477729")) {
            return (z0) iSurgeon.surgeon$dispatch("875477729", new Object[]{view});
        }
        int i = 2131364263;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364263);
        if (remoteImageViewFindViewById != null) {
            i = 2131364585;
            if (view.findViewById(2131364585) != null) {
                i = 2131366486;
                View viewFindViewById = view.findViewById(2131366486);
                if (viewFindViewById != null) {
                    i = 2131367030;
                    TextView textView = (TextView) view.findViewById(2131367030);
                    if (textView != null) {
                        i = 2131367031;
                        TextView textView2 = (TextView) view.findViewById(2131367031);
                        if (textView2 != null) {
                            i = 2131367044;
                            TextView textView3 = (TextView) view.findViewById(2131367044);
                            if (textView3 != null) {
                                i = 2131368056;
                                TextView textView4 = (TextView) view.findViewById(2131368056);
                                if (textView4 != null) {
                                    i = 2131368081;
                                    TextView textView5 = (TextView) view.findViewById(2131368081);
                                    if (textView5 != null) {
                                        i = 2131368082;
                                        TextView textView6 = (TextView) view.findViewById(2131368082);
                                        if (textView6 != null) {
                                            i = 2131368085;
                                            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131368085);
                                            if (appCompatTextViewFindViewById != null) {
                                                i = 2131368086;
                                                AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131368086);
                                                if (appCompatTextViewFindViewById2 != null) {
                                                    i = 2131368461;
                                                    if (((SharpView) view.findViewById(2131368461)) != null) {
                                                        return new z0(remoteImageViewFindViewById, viewFindViewById, textView, textView2, textView3, textView4, textView5, textView6, appCompatTextViewFindViewById, appCompatTextViewFindViewById2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
