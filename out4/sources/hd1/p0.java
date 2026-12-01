package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.OpenStepBar;
import com.aliexpress.w.library.widget.OpenWalletPageBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final OpenStepBar a;

    @NonNull
    public final AppCompatTextView b;

    @NonNull
    public final AppCompatTextView c;

    @NonNull
    public final TextView d;

    public p0(@NonNull OpenStepBar openStepBar, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull TextView textView) {
        this.a = openStepBar;
        this.b = appCompatTextView;
        this.c = appCompatTextView2;
        this.d = textView;
    }

    @NonNull
    public static p0 a(@NonNull LayoutInflater layoutInflater, @Nullable OpenWalletPageBar openWalletPageBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134673966")) {
            return (p0) iSurgeon.surgeon$dispatch("-1134673966", new Object[]{layoutInflater, openWalletPageBar, Boolean.TRUE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560078, (ViewGroup) openWalletPageBar, false);
        openWalletPageBar.addView(constraintLayoutInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "53360729")) {
            return (p0) iSurgeon2.surgeon$dispatch("53360729", new Object[]{constraintLayoutInflate});
        }
        int i = 2131361908;
        if (((LinearLayout) constraintLayoutInflate.findViewById(2131361908)) != null) {
            i = 2131365506;
            OpenStepBar openStepBar = (OpenStepBar) constraintLayoutInflate.findViewById(2131365506);
            if (openStepBar != null) {
                i = 2131367081;
                AppCompatTextView appCompatTextViewFindViewById = constraintLayoutInflate.findViewById(2131367081);
                if (appCompatTextViewFindViewById != null) {
                    i = 2131367179;
                    AppCompatTextView appCompatTextViewFindViewById2 = constraintLayoutInflate.findViewById(2131367179);
                    if (appCompatTextViewFindViewById2 != null) {
                        i = 2131368062;
                        TextView textView = (TextView) constraintLayoutInflate.findViewById(2131368062);
                        if (textView != null) {
                            return new p0(openStepBar, appCompatTextViewFindViewById, appCompatTextViewFindViewById2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}
