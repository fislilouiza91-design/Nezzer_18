package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.WalletEmailTextInputLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextInputEditText a;

    @NonNull
    public final TextInputLayout b;

    public s0(@NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout) {
        this.a = textInputEditText;
        this.b = textInputLayout;
    }

    @NonNull
    public static s0 a(@NonNull LayoutInflater layoutInflater, @Nullable WalletEmailTextInputLayout walletEmailTextInputLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128796800")) {
            return (s0) iSurgeon.surgeon$dispatch("1128796800", new Object[]{layoutInflater, walletEmailTextInputLayout, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560082, (ViewGroup) walletEmailTextInputLayout, false);
        walletEmailTextInputLayout.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-179252647")) {
            return (s0) iSurgeon2.surgeon$dispatch("-179252647", new Object[]{viewInflate});
        }
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(2131363954);
        if (textInputEditText != null) {
            return new s0(textInputEditText, (TextInputLayout) viewInflate);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(2131363954)));
    }
}
