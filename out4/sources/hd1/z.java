package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.OpenWalletPageBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final ContentLoadingFrameLayout b;

    @NonNull
    public final OpenWalletPageBar c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final TextView f;

    @NonNull
    public final TextView g;

    public z(@NonNull RemoteImageView remoteImageView, @NonNull ContentLoadingFrameLayout contentLoadingFrameLayout, @NonNull OpenWalletPageBar openWalletPageBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.a = remoteImageView;
        this.b = contentLoadingFrameLayout;
        this.c = openWalletPageBar;
        this.d = textView;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
    }

    @NonNull
    public static z a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294272409")) {
            return (z) iSurgeon.surgeon$dispatch("1294272409", new Object[]{view});
        }
        int i = 2131363724;
        if (view.findViewById(2131363724) != null) {
            i = 2131363727;
            if (view.findViewById(2131363727) != null) {
                i = 2131364419;
                RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364419);
                if (remoteImageViewFindViewById != null) {
                    i = 2131364734;
                    ContentLoadingFrameLayout contentLoadingFrameLayoutFindViewById = view.findViewById(2131364734);
                    if (contentLoadingFrameLayoutFindViewById != null) {
                        i = 2131366823;
                        OpenWalletPageBar openWalletPageBar = (OpenWalletPageBar) view.findViewById(2131366823);
                        if (openWalletPageBar != null) {
                            i = 2131367440;
                            TextView textView = (TextView) view.findViewById(2131367440);
                            if (textView != null) {
                                i = 2131367573;
                                TextView textView2 = (TextView) view.findViewById(2131367573);
                                if (textView2 != null) {
                                    i = 2131368018;
                                    TextView textView3 = (TextView) view.findViewById(2131368018);
                                    if (textView3 != null) {
                                        i = 2131368105;
                                        TextView textView4 = (TextView) view.findViewById(2131368105);
                                        if (textView4 != null) {
                                            return new z(remoteImageViewFindViewById, contentLoadingFrameLayoutFindViewById, openWalletPageBar, textView, textView2, textView3, textView4);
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
