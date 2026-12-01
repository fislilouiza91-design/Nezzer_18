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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final LinearLayout a;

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

    public i(@NonNull LinearLayout linearLayout, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = linearLayout;
        this.b = contentLoadingFrameLayout;
        this.c = openWalletPageBar;
        this.d = activateButton;
        this.e = textView;
        this.f = textView2;
    }

    @NonNull
    public static i a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460586585")) {
            return (i) iSurgeon.surgeon$dispatch("460586585", new Object[]{view});
        }
        int i = 2131364635;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(2131364635);
        if (linearLayout != null) {
            i = 2131364734;
            ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
            if (contentLoadingFrameLayoutFindViewById != null) {
                i = 2131366823;
                OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                if (openWalletPageBar != null) {
                    i = 2131366988;
                    ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                    if (activateButton != null) {
                        i = 2131367573;
                        TextView textView = (TextView) view.findViewById(2131367573);
                        if (textView != null) {
                            i = 2131368018;
                            TextView textView2 = (TextView) view.findViewById(2131368018);
                            if (textView2 != null) {
                                return new i(linearLayout, contentLoadingFrameLayoutFindViewById, openWalletPageBar, activateButton, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
