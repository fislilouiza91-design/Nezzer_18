package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.ActivateButton;
import com.aliexpress.w.library.widget.CodeInputView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final CodeInputView a;

    @NonNull
    public final CodeInputView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final ContentLoadingFrameLayout d;

    @NonNull
    public final OpenWalletPageBar e;

    @NonNull
    public final ActivateButton f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    public b(@NonNull CodeInputView codeInputView, @NonNull CodeInputView codeInputView2, @NonNull TextView textView, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = codeInputView;
        this.b = codeInputView2;
        this.c = textView;
        this.d = contentLoadingFrameLayout;
        this.e = openWalletPageBar;
        this.f = activateButton;
        this.g = textView2;
        this.h = textView3;
    }

    @NonNull
    public static b a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861225529")) {
            return (b) iSurgeon.surgeon$dispatch("861225529", new Object[]{view});
        }
        int i = 2131362821;
        if (((TextView) view.findViewById(2131362821)) != null) {
            i = 2131362822;
            if (((TextView) view.findViewById(2131362822)) != null) {
                i = 2131362823;
                CodeInputView codeInputView = (CodeInputView) view.findViewById(2131362823);
                if (codeInputView != null) {
                    i = 2131362824;
                    CodeInputView codeInputView2 = (CodeInputView) view.findViewById(2131362824);
                    if (codeInputView2 != null) {
                        i = 2131363955;
                        TextView textView = (TextView) view.findViewById(2131363955);
                        if (textView != null) {
                            i = 2131364734;
                            ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                            if (contentLoadingFrameLayoutFindViewById != null) {
                                i = 2131365603;
                                if (view.findViewById(2131365603) != null) {
                                    i = 2131366823;
                                    OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                                    if (openWalletPageBar != null) {
                                        i = 2131366988;
                                        ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                                        if (activateButton != null) {
                                            i = 2131367275;
                                            TextView textView2 = (TextView) view.findViewById(2131367275);
                                            if (textView2 != null) {
                                                i = 2131367573;
                                                TextView textView3 = (TextView) view.findViewById(2131367573);
                                                if (textView3 != null) {
                                                    return new b(codeInputView, codeInputView2, textView, contentLoadingFrameLayoutFindViewById, openWalletPageBar, activateButton, textView2, textView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
