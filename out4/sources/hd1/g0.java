package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.BonusAndCardTooBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    @NonNull
    public final View e;

    public g0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = view;
    }

    @NonNull
    public static g0 b(@NonNull LayoutInflater layoutInflater, @Nullable BonusAndCardTooBar bonusAndCardTooBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235870880")) {
            return (g0) iSurgeon.surgeon$dispatch("1235870880", new Object[]{layoutInflater, bonusAndCardTooBar, Boolean.TRUE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560066, (ViewGroup) bonusAndCardTooBar, false);
        bonusAndCardTooBar.addView(constraintLayoutInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1323554425")) {
            return (g0) iSurgeon2.surgeon$dispatch("1323554425", new Object[]{constraintLayoutInflate});
        }
        int i = 2131367103;
        TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367103);
        if (textView != null) {
            i = 2131367146;
            TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131367146);
            if (textView2 != null) {
                i = 2131367677;
                TextView textView3 = (TextView) constraintLayoutInflate.findViewById(2131367677);
                if (textView3 != null) {
                    i = 2131368307;
                    View viewFindViewById = constraintLayoutInflate.findViewById(2131368307);
                    if (viewFindViewById != null) {
                        return new g0(constraintLayoutInflate, textView, textView2, textView3, viewFindViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "783451484") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("783451484", new Object[]{this}) : this.a;
    }
}
