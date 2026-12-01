package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.WalletSMSCodeView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 {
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
    public final TextView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    public b0(@NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull TextView textView, @NonNull WalletSMSCodeView walletSMSCodeView, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = contentLoadingFrameLayout;
        this.b = textView;
        this.c = walletSMSCodeView;
        this.d = openWalletPageBar;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869618963")) {
            return (b0) iSurgeon.surgeon$dispatch("1869618963", new Object[]{view});
        }
        int i = 2131363724;
        if (view.findViewById(2131363724) != null) {
            i = 2131363727;
            if (view.findViewById(2131363727) != null) {
                i = 2131364734;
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
                                TextView textView2 = (TextView) view.findViewById(2131366988);
                                if (textView2 != null) {
                                    i = 2131367573;
                                    TextView textView3 = (TextView) view.findViewById(2131367573);
                                    if (textView3 != null) {
                                        i = 2131368018;
                                        TextView textView4 = (TextView) view.findViewById(2131368018);
                                        if (textView4 != null) {
                                            return new b0(contentLoadingFrameLayoutFindViewById, textView, walletSMSCodeView, openWalletPageBar, textView2, textView3, textView4);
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
