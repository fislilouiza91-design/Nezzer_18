package bd1;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final FrameLayout c;

    @NonNull
    public final TextView d;

    @NonNull
    public final RadioButton e;

    @NonNull
    public final TextView f;

    public c(@NonNull RemoteImageView remoteImageView, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull RadioButton radioButton, @NonNull TextView textView2) {
        this.a = remoteImageView;
        this.b = linearLayout;
        this.c = frameLayout;
        this.d = textView;
        this.e = radioButton;
        this.f = textView2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2287751")) {
            return (c) iSurgeon.surgeon$dispatch("-2287751", new Object[]{view});
        }
        int i = 2131362520;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131362520);
        if (remoteImageViewFindViewById != null) {
            i = 2131362529;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(2131362529);
            if (linearLayout != null) {
                i = 2131362530;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(2131362530);
                if (frameLayout != null) {
                    i = 2131362560;
                    TextView textView = (TextView) view.findViewById(2131362560);
                    if (textView != null) {
                        i = 2131365572;
                        RadioButton radioButton = (RadioButton) view.findViewById(2131365572);
                        if (radioButton != null) {
                            i = 2131365575;
                            TextView textView2 = (TextView) view.findViewById(2131365575);
                            if (textView2 != null) {
                                return new c(remoteImageViewFindViewById, linearLayout, frameLayout, textView, radioButton, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
