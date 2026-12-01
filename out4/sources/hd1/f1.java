package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.WalletNameTextInputLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextInputEditText a;

    @NonNull
    public final TextInputLayout b;

    public f1(@NonNull TextInputEditText textInputEditText, @NonNull TextInputLayout textInputLayout) {
        this.a = textInputEditText;
        this.b = textInputLayout;
    }

    @NonNull
    public static f1 a(@NonNull LayoutInflater layoutInflater, @Nullable WalletNameTextInputLayout walletNameTextInputLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377649996")) {
            return (f1) iSurgeon.surgeon$dispatch("377649996", new Object[]{layoutInflater, walletNameTextInputLayout, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560095, (ViewGroup) walletNameTextInputLayout, false);
        walletNameTextInputLayout.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1946530285")) {
            return (f1) iSurgeon2.surgeon$dispatch("-1946530285", new Object[]{viewInflate});
        }
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(2131363954);
        if (textInputEditText != null) {
            return new f1(textInputEditText, (TextInputLayout) viewInflate);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(2131363954)));
    }
}
