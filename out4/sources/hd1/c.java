package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.CodeInputView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final CodeInputView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final ContentLoadingFrameLayout c;

    @NonNull
    public final OpenWalletPageBar d;

    public c(@NonNull CodeInputView codeInputView, @NonNull TextView textView, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull OpenWalletPageBar openWalletPageBar) {
        this.a = codeInputView;
        this.b = textView;
        this.c = contentLoadingFrameLayout;
        this.d = openWalletPageBar;
    }

    @NonNull
    public static c a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638287015")) {
            return (c) iSurgeon.surgeon$dispatch("-638287015", new Object[]{view});
        }
        int i = 2131362820;
        CodeInputView codeInputView = (CodeInputView) view.findViewById(2131362820);
        if (codeInputView != null) {
            i = 2131363624;
            TextView textView = (TextView) view.findViewById(2131363624);
            if (textView != null) {
                i = 2131364734;
                ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                if (contentLoadingFrameLayoutFindViewById != null) {
                    i = 2131366823;
                    OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                    if (openWalletPageBar != null) {
                        i = 2131366988;
                        if (((TextView) view.findViewById(2131366988)) != null) {
                            i = 2131367570;
                            if (((TextView) view.findViewById(2131367570)) != null) {
                                i = 2131367573;
                                if (((TextView) view.findViewById(2131367573)) != null) {
                                    return new c(codeInputView, textView, contentLoadingFrameLayoutFindViewById, openWalletPageBar);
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
