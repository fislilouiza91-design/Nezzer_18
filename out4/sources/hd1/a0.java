package hd1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.IndicatorView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.SharpView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final LinearLayout b;

    @NonNull
    public final ContentLoadingFrameLayout c;

    @NonNull
    public final OpenWalletPageBar d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final IndicatorView g;

    @NonNull
    public final SharpView h;

    @NonNull
    public final ViewPager i;

    public a0(@NonNull RemoteImageView remoteImageView, @NonNull LinearLayout linearLayout, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull IndicatorView indicatorView, @NonNull SharpView sharpView, @NonNull ViewPager viewPager) {
        this.a = remoteImageView;
        this.b = linearLayout;
        this.c = contentLoadingFrameLayout;
        this.d = openWalletPageBar;
        this.e = textView;
        this.f = textView2;
        this.g = indicatorView;
        this.h = sharpView;
        this.i = viewPager;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628719081")) {
            return (a0) iSurgeon.surgeon$dispatch("-628719081", new Object[]{view});
        }
        int i = 2131363459;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363459);
        if (remoteImageViewFindViewById != null) {
            i = 2131363722;
            if (view.findViewById(2131363722) != null) {
                i = 2131363724;
                if (view.findViewById(2131363724) != null) {
                    i = 2131363727;
                    if (view.findViewById(2131363727) != null) {
                        i = 2131364686;
                        LinearLayout linearLayout = (LinearLayout) view.findViewById(2131364686);
                        if (linearLayout != null) {
                            i = 2131364734;
                            ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                            if (contentLoadingFrameLayoutFindViewById != null) {
                                i = 2131366823;
                                OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                                if (openWalletPageBar != null) {
                                    i = 2131367390;
                                    TextView textView = (TextView) view.findViewById(2131367390);
                                    if (textView != null) {
                                        i = 2131367929;
                                        TextView textView2 = (TextView) view.findViewById(2131367929);
                                        if (textView2 != null) {
                                            i = 2131368374;
                                            IndicatorView indicatorView = (IndicatorView) view.findViewById(2131368374);
                                            if (indicatorView != null) {
                                                i = 2131368461;
                                                SharpView sharpView = (SharpView) view.findViewById(2131368461);
                                                if (sharpView != null) {
                                                    i = 2131368497;
                                                    ViewPager viewPagerFindViewById = view.findViewById(2131368497);
                                                    if (viewPagerFindViewById != null) {
                                                        return new a0(remoteImageViewFindViewById, linearLayout, contentLoadingFrameLayoutFindViewById, openWalletPageBar, textView, textView2, indicatorView, sharpView, viewPagerFindViewById);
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
