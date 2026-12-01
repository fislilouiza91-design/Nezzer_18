package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatEditText a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final TextView c;

    public h1(@NonNull AppCompatEditText appCompatEditText, @NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.a = appCompatEditText;
        this.b = linearLayout;
        this.c = textView;
    }

    @NonNull
    public static h1 a(@NonNull LayoutInflater layoutInflater, @Nullable FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "529679604")) {
            return (h1) iSurgeon.surgeon$dispatch("529679604", new Object[]{layoutInflater, frameLayout, Boolean.TRUE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560097, (ViewGroup) frameLayout, false);
        frameLayout.addView(constraintLayoutInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "473131003")) {
            return (h1) iSurgeon2.surgeon$dispatch("473131003", new Object[]{constraintLayoutInflate});
        }
        int i = 2131363276;
        AppCompatEditText appCompatEditTextFindViewById = constraintLayoutInflate.findViewById(2131363276);
        if (appCompatEditTextFindViewById != null) {
            i = 2131364641;
            LinearLayout linearLayout = (LinearLayout) constraintLayoutInflate.findViewById(2131364641);
            if (linearLayout != null) {
                i = 2131367347;
                TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367347);
                if (textView != null) {
                    return new h1(appCompatEditTextFindViewById, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}
