package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.ActivateButton;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.WalletSMSCodeView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ContentLoadingFrameLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final WalletSMSCodeView c;

    @NonNull
    public final OpenWalletPageBar d;

    @NonNull
    public final ActivateButton e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    public f0(@NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull TextView textView, @NonNull WalletSMSCodeView walletSMSCodeView, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = contentLoadingFrameLayout;
        this.b = textView;
        this.c = walletSMSCodeView;
        this.d = openWalletPageBar;
        this.e = activateButton;
        this.f = textView2;
        this.g = textView3;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884099745")) {
            return (f0) iSurgeon.surgeon$dispatch("-884099745", new Object[]{view});
        }
        int i = 2131364734;
        ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
        if (contentLoadingFrameLayoutFindViewById != null) {
            i = 2131365792;
            TextView textView = (TextView) view.findViewById(2131365792);
            if (textView != null) {
                i = 2131366456;
                WalletSMSCodeView walletSMSCodeView = (WalletSMSCodeView) view.findViewById(2131366456);
                if (walletSMSCodeView != null) {
                    i = 2131366823;
                    OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                    if (openWalletPageBar != null) {
                        i = 2131366988;
                        ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                        if (activateButton != null) {
                            i = 2131367573;
                            TextView textView2 = (TextView) view.findViewById(2131367573);
                            if (textView2 != null) {
                                i = 2131368018;
                                TextView textView3 = (TextView) view.findViewById(2131368018);
                                if (textView3 != null) {
                                    return new f0(contentLoadingFrameLayoutFindViewById, textView, walletSMSCodeView, openWalletPageBar, activateButton, textView2, textView3);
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
