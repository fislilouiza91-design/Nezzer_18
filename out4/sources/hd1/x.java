package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.ActivateButton;
import com.aliexpress.w.library.widget.CountrySelectView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.PhoneNumberAreaSelectView;
import com.aliexpress.w.library.widget.WalletFrameTextInputLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final WalletFrameTextInputLayout a;

    @NonNull
    public final CountrySelectView b;

    @NonNull
    public final ContentLoadingFrameLayout c;

    @NonNull
    public final PhoneNumberAreaSelectView d;

    @NonNull
    public final OpenWalletPageBar e;

    @NonNull
    public final ActivateButton f;

    @NonNull
    public final TextView g;

    @NonNull
    public final TextView h;

    @NonNull
    public final TextView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final TextView k;

    @NonNull
    public final View l;

    public x(@NonNull WalletFrameTextInputLayout walletFrameTextInputLayout, @NonNull CountrySelectView countrySelectView, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull PhoneNumberAreaSelectView phoneNumberAreaSelectView, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull ActivateButton activateButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull View view) {
        this.a = walletFrameTextInputLayout;
        this.b = countrySelectView;
        this.c = contentLoadingFrameLayout;
        this.d = phoneNumberAreaSelectView;
        this.e = openWalletPageBar;
        this.f = activateButton;
        this.g = textView;
        this.h = textView2;
        this.i = textView3;
        this.j = textView4;
        this.k = textView5;
        this.l = view;
    }

    @NonNull
    public static x a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493047627")) {
            return (x) iSurgeon.surgeon$dispatch("-493047627", new Object[]{view});
        }
        int i = 2131363652;
        WalletFrameTextInputLayout walletFrameTextInputLayout = (WalletFrameTextInputLayout) view.findViewById(2131363652);
        if (walletFrameTextInputLayout != null) {
            i = 2131363724;
            if (view.findViewById(2131363724) != null) {
                i = 2131363727;
                if (view.findViewById(2131363727) != null) {
                    i = 2131364644;
                    CountrySelectView countrySelectView = (CountrySelectView) view.findViewById(2131364644);
                    if (countrySelectView != null) {
                        i = 2131364734;
                        ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                        if (contentLoadingFrameLayoutFindViewById != null) {
                            i = 2131365903;
                            PhoneNumberAreaSelectView phoneNumberAreaSelectView = (PhoneNumberAreaSelectView) view.findViewById(2131365903);
                            if (phoneNumberAreaSelectView != null) {
                                i = 2131366823;
                                OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                                if (openWalletPageBar != null) {
                                    i = 2131366988;
                                    ActivateButton activateButton = (ActivateButton) view.findViewById(2131366988);
                                    if (activateButton != null) {
                                        i = 2131367275;
                                        TextView textView = (TextView) view.findViewById(2131367275);
                                        if (textView != null) {
                                            i = 2131367318;
                                            TextView textView2 = (TextView) view.findViewById(2131367318);
                                            if (textView2 != null) {
                                                i = 2131367347;
                                                TextView textView3 = (TextView) view.findViewById(2131367347);
                                                if (textView3 != null) {
                                                    i = 2131367573;
                                                    TextView textView4 = (TextView) view.findViewById(2131367573);
                                                    if (textView4 != null) {
                                                        i = 2131367754;
                                                        TextView textView5 = (TextView) view.findViewById(2131367754);
                                                        if (textView5 != null) {
                                                            i = 2131368366;
                                                            View viewFindViewById = view.findViewById(2131368366);
                                                            if (viewFindViewById != null) {
                                                                return new x(walletFrameTextInputLayout, countrySelectView, contentLoadingFrameLayoutFindViewById, phoneNumberAreaSelectView, openWalletPageBar, activateButton, textView, textView2, textView3, textView4, textView5, viewFindViewById);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
