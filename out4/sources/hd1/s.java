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
import com.aliexpress.w.library.widget.SelectedView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final ImageView c;

    @NonNull
    public final SelectedView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    public s(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull SelectedView selectedView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = selectedView;
        this.e = textView;
        this.f = textView2;
    }

    @NonNull
    public static s b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638105440")) {
            return (s) iSurgeon.surgeon$dispatch("-638105440", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560050, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1939919097")) {
            return (s) iSurgeon2.surgeon$dispatch("1939919097", new Object[]{constraintLayoutInflate});
        }
        int i = 2131363839;
        ImageView imageView = (ImageView) constraintLayoutInflate.findViewById(2131363839);
        if (imageView != null) {
            i = 2131364148;
            ImageView imageView2 = (ImageView) constraintLayoutInflate.findViewById(2131364148);
            if (imageView2 != null) {
                i = 2131366299;
                SelectedView selectedView = (SelectedView) constraintLayoutInflate.findViewById(2131366299);
                if (selectedView != null) {
                    i = 2131367149;
                    TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367149);
                    if (textView != null) {
                        i = 2131367275;
                        TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131367275);
                        if (textView2 != null) {
                            return new s(constraintLayoutInflate, imageView, imageView2, selectedView, textView, textView2);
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
        return InstrumentAPI.support(iSurgeon, "1425194676") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("1425194676", new Object[]{this}) : this.a;
    }
}
