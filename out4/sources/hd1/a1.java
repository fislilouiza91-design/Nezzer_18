package hd1;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final FrameLayout c;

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
    public final ConstraintLayout i;

    public a1(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = frameLayout2;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
        this.h = textView5;
        this.i = constraintLayout;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772813319")) {
            return (a1) iSurgeon.surgeon$dispatch("-772813319", new Object[]{view});
        }
        int i = 2131363632;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(2131363632);
        if (frameLayout != null) {
            i = 2131363730;
            if (view.findViewById(2131363730) != null) {
                i = 2131363731;
                if (view.findViewById(2131363731) != null) {
                    i = 2131363732;
                    if (view.findViewById(2131363732) != null) {
                        i = 2131363733;
                        if (view.findViewById(2131363733) != null) {
                            i = 2131364146;
                            ImageView imageView = (ImageView) view.findViewById(2131364146);
                            if (imageView != null) {
                                i = 2131364239;
                                if (((ImageView) view.findViewById(2131364239)) != null) {
                                    i = 2131365245;
                                    FrameLayout frameLayout2 = (FrameLayout) view.findViewById(2131365245);
                                    if (frameLayout2 != null) {
                                        i = 2131367148;
                                        TextView textView = (TextView) view.findViewById(2131367148);
                                        if (textView != null) {
                                            i = 2131367151;
                                            TextView textView2 = (TextView) view.findViewById(2131367151);
                                            if (textView2 != null) {
                                                i = 2131367275;
                                                TextView textView3 = (TextView) view.findViewById(2131367275);
                                                if (textView3 != null) {
                                                    i = 2131367427;
                                                    TextView textView4 = (TextView) view.findViewById(2131367427);
                                                    if (textView4 != null) {
                                                        i = 2131367461;
                                                        TextView textView5 = (TextView) view.findViewById(2131367461);
                                                        if (textView5 != null) {
                                                            return new a1(frameLayout, imageView, frameLayout2, textView, textView2, textView3, textView4, textView5, (ConstraintLayout) view);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
