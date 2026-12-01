package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.ActivateButton;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.WalletFrameTextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final WalletFrameTextInputLayout a;

    @NonNull
    public final ContentLoadingFrameLayout b;

    @NonNull
    public final OpenWalletPageBar c;

    @NonNull
    public final ActivateButton d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    public y(@NonNull WalletFrameTextInputLayout walletFrameTextInputLayout, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = walletFrameTextInputLayout;
        this.b = contentLoadingFrameLayout;
        this.c = openWalletPageBar;
        this.d = activateButton;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
    }

    @NonNull
    public static y a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859064837")) {
            return (y) iSurgeon.surgeon$dispatch("859064837", new Object[]{view});
        }
        int i = 2131363651;
        WalletFrameTextInputLayout walletFrameTextInputLayout = (WalletFrameTextInputLayout) view.findViewById(2131363651);
        if (walletFrameTextInputLayout != null) {
            i = 2131363724;
            if (view.findViewById(2131363724) != null) {
                i = 2131363727;
                if (view.findViewById(2131363727) != null) {
                    i = 2131364734;
                    ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                    if (contentLoadingFrameLayoutFindViewById != null) {
                        i = 2131366823;
                        OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                        if (openWalletPageBar != null) {
                            i = 2131366988;
                            ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                            if (activateButton != null) {
                                i = 2131367347;
                                TextView textView = (TextView) view.findViewById(2131367347);
                                if (textView != null) {
                                    i = 2131367573;
                                    TextView textView2 = (TextView) view.findViewById(2131367573);
                                    if (textView2 != null) {
                                        i = 2131367754;
                                        TextView textView3 = (TextView) view.findViewById(2131367754);
                                        if (textView3 != null) {
                                            i = 2131368018;
                                            TextView textView4 = (TextView) view.findViewById(2131368018);
                                            if (textView4 != null) {
                                                return new y(walletFrameTextInputLayout, contentLoadingFrameLayoutFindViewById, openWalletPageBar, activateButton, textView, textView2, textView3, textView4);
                                            }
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
