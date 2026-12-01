package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.PhoneNumberAreaSelectView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextView a;

    @NonNull
    public final AppCompatTextView b;

    public g1(@NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = textView;
        this.b = appCompatTextView;
    }

    @NonNull
    public static g1 a(@NonNull LayoutInflater layoutInflater, @Nullable PhoneNumberAreaSelectView phoneNumberAreaSelectView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516447858")) {
            return (g1) iSurgeon.surgeon$dispatch("-516447858", new Object[]{layoutInflater, phoneNumberAreaSelectView, Boolean.TRUE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560096, (ViewGroup) phoneNumberAreaSelectView, false);
        phoneNumberAreaSelectView.addView(constraintLayoutInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2021795435")) {
            return (g1) iSurgeon2.surgeon$dispatch("-2021795435", new Object[]{constraintLayoutInflate});
        }
        int i = 2131367058;
        TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367058);
        if (textView != null) {
            i = 2131367059;
            AppCompatTextView appCompatTextViewFindViewById = constraintLayoutInflate.findViewById(2131367059);
            if (appCompatTextViewFindViewById != null) {
                i = 2131367060;
                if (((TextView) constraintLayoutInflate.findViewById(2131367060)) != null) {
                    return new g1(textView, appCompatTextViewFindViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}
