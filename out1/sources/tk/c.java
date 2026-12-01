package tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatEditText f16209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f16210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f16211c;

    public c(@NonNull AppCompatEditText appCompatEditText, @NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.f16209a = appCompatEditText;
        this.f16210b = linearLayout;
        this.f16211c = textView;
    }

    @NonNull
    public static c a(@NonNull LayoutInflater layoutInflater, @Nullable CodeInputView codeInputView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296785132")) {
            return (c) iSurgeon.surgeon$dispatch("1296785132", new Object[]{layoutInflater, codeInputView, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131559613, (ViewGroup) codeInputView, false);
        codeInputView.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "816523955")) {
            return (c) iSurgeon2.surgeon$dispatch("816523955", new Object[]{viewInflate});
        }
        int i10 = 2131363276;
        AppCompatEditText appCompatEditText = (AppCompatEditText) viewInflate.findViewById(2131363276);
        if (appCompatEditText != null) {
            i10 = 2131364641;
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131364641);
            if (linearLayout != null) {
                i10 = 2131367347;
                TextView textView = (TextView) viewInflate.findViewById(2131367347);
                if (textView != null) {
                    return new c(appCompatEditText, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
