package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final ImageView c;

    @NonNull
    public final ImageView d;

    @NonNull
    public final ImageView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    public t(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = imageView4;
        this.f = textView;
        this.g = textView2;
    }

    @NonNull
    public static t b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804900594")) {
            return (t) iSurgeon.surgeon$dispatch("-804900594", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560051, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-286857515")) {
            return (t) iSurgeon2.surgeon$dispatch("-286857515", new Object[]{constraintLayoutInflate});
        }
        int i = 2131364263;
        ImageView imageView = (ImageView) constraintLayoutInflate.findViewById(2131364263);
        if (imageView != null) {
            i = 2131364372;
            ImageView imageView2 = (ImageView) constraintLayoutInflate.findViewById(2131364372);
            if (imageView2 != null) {
                i = 2131364373;
                ImageView imageView3 = (ImageView) constraintLayoutInflate.findViewById(2131364373);
                if (imageView3 != null) {
                    i = 2131364374;
                    ImageView imageView4 = (ImageView) constraintLayoutInflate.findViewById(2131364374);
                    if (imageView4 != null) {
                        i = 2131367573;
                        TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367573);
                        if (textView != null) {
                            i = 2131368018;
                            TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131368018);
                            if (textView2 != null) {
                                return new t(constraintLayoutInflate, imageView, imageView2, imageView3, imageView4, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2004286509") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("-2004286509", new Object[]{this}) : this.a;
    }
}
