package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AEIconFontView b;

    @NonNull
    public final AEIconFontView c;

    @NonNull
    public final ImageView d;

    @NonNull
    public final TextView e;

    public f(@NonNull LinearLayout linearLayout, @NonNull AEIconFontView aEIconFontView, @NonNull AEIconFontView aEIconFontView2, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.a = linearLayout;
        this.b = aEIconFontView;
        this.c = aEIconFontView2;
        this.d = imageView;
        this.e = textView;
    }

    @NonNull
    public static f a(@NonNull LayoutInflater layoutInflater, @Nullable AliExpressWalletActionBar aliExpressWalletActionBar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1992448020")) {
            return (f) iSurgeon.surgeon$dispatch("-1992448020", new Object[]{layoutInflater, aliExpressWalletActionBar, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560034, (ViewGroup) aliExpressWalletActionBar, false);
        aliExpressWalletActionBar.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-841601613")) {
            return (f) iSurgeon2.surgeon$dispatch("-841601613", new Object[]{viewInflate});
        }
        int i = 2131364385;
        if (viewInflate.findViewById(2131364385) != null) {
            i = 2131366284;
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131366284);
            if (linearLayout != null) {
                i = 2131367081;
                AEIconFontView aEIconFontViewFindViewById = viewInflate.findViewById(2131367081);
                if (aEIconFontViewFindViewById != null) {
                    i = 2131367458;
                    AEIconFontView aEIconFontViewFindViewById2 = viewInflate.findViewById(2131367458);
                    if (aEIconFontViewFindViewById2 != null) {
                        i = 2131367875;
                        if (((TextView) viewInflate.findViewById(2131367875)) != null) {
                            i = 2131367897;
                            ImageView imageView = (ImageView) viewInflate.findViewById(2131367897);
                            if (imageView != null) {
                                i = 2131368062;
                                TextView textView = (TextView) viewInflate.findViewById(2131368062);
                                if (textView != null) {
                                    return new f(linearLayout, aEIconFontViewFindViewById, aEIconFontViewFindViewById2, imageView, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
