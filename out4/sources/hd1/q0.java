package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.WalletFrameTextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatEditText a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    public q0(@NonNull AppCompatEditText appCompatEditText, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = appCompatEditText;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
    }

    @NonNull
    public static q0 a(@NonNull LayoutInflater layoutInflater, @Nullable WalletFrameTextInputLayout walletFrameTextInputLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747402624")) {
            return (q0) iSurgeon.surgeon$dispatch("1747402624", new Object[]{layoutInflater, walletFrameTextInputLayout, Boolean.TRUE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560080, (ViewGroup) walletFrameTextInputLayout, false);
        walletFrameTextInputLayout.addView(constraintLayoutInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1960405561")) {
            return (q0) iSurgeon2.surgeon$dispatch("-1960405561", new Object[]{constraintLayoutInflate});
        }
        int i = 2131363276;
        AppCompatEditText appCompatEditTextFindViewById = constraintLayoutInflate.findViewById(2131363276);
        if (appCompatEditTextFindViewById != null) {
            i = 2131367212;
            TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367212);
            if (textView != null) {
                i = 2131367570;
                TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131367570);
                if (textView2 != null) {
                    i = 2131368079;
                    TextView textView3 = (TextView) constraintLayoutInflate.findViewById(2131368079);
                    if (textView3 != null) {
                        return new q0(appCompatEditTextFindViewById, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}
