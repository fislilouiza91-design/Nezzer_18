package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.ActivateButton;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.WalletNameTextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final WalletNameTextInputLayout a;

    @NonNull
    public final WalletNameTextInputLayout b;

    @NonNull
    public final TextView c;

    @NonNull
    public final ContentLoadingFrameLayout d;

    @NonNull
    public final View e;

    @NonNull
    public final OpenWalletPageBar f;

    @NonNull
    public final ActivateButton g;

    @NonNull
    public final TextView h;

    public a(@NonNull WalletNameTextInputLayout walletNameTextInputLayout, @NonNull WalletNameTextInputLayout walletNameTextInputLayout2, @NonNull TextView textView, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull View view, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton, @NonNull TextView textView2) {
        this.a = walletNameTextInputLayout;
        this.b = walletNameTextInputLayout2;
        this.c = textView;
        this.d = contentLoadingFrameLayout;
        this.e = view;
        this.f = openWalletPageBar;
        this.g = activateButton;
        this.h = textView2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "101577733")) {
            return (a) iSurgeon.surgeon$dispatch("101577733", new Object[]{view});
        }
        int i = 2131362823;
        WalletNameTextInputLayout walletNameTextInputLayout = (WalletNameTextInputLayout) view.findViewById(2131362823);
        if (walletNameTextInputLayout != null) {
            i = 2131362824;
            WalletNameTextInputLayout walletNameTextInputLayout2 = (WalletNameTextInputLayout) view.findViewById(2131362824);
            if (walletNameTextInputLayout2 != null) {
                i = 2131363955;
                TextView textView = (TextView) view.findViewById(2131363955);
                if (textView != null) {
                    i = 2131364635;
                    if (((LinearLayout) view.findViewById(2131364635)) != null) {
                        i = 2131364734;
                        ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                        if (contentLoadingFrameLayoutFindViewById != null) {
                            i = 2131366486;
                            View viewFindViewById = view.findViewById(2131366486);
                            if (viewFindViewById != null) {
                                i = 2131366823;
                                OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                                if (openWalletPageBar != null) {
                                    i = 2131366988;
                                    ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                                    if (activateButton != null) {
                                        i = 2131368018;
                                        TextView textView2 = (TextView) view.findViewById(2131368018);
                                        if (textView2 != null) {
                                            return new a(walletNameTextInputLayout, walletNameTextInputLayout2, textView, contentLoadingFrameLayoutFindViewById, viewFindViewById, openWalletPageBar, activateButton, textView2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
