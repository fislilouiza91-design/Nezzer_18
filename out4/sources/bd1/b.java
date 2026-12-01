package bd1;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final RemoteImageView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @NonNull
    public final RemoteImageView f;

    @NonNull
    public final TextView g;

    public b(@NonNull FrameLayout frameLayout, @NonNull RemoteImageView remoteImageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RemoteImageView remoteImageView2, @NonNull TextView textView4) {
        this.a = frameLayout;
        this.b = remoteImageView;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = remoteImageView2;
        this.g = textView4;
    }

    @NonNull
    public static b a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165689817")) {
            return (b) iSurgeon.surgeon$dispatch("165689817", new Object[]{view});
        }
        int i = 2131362327;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131362327);
        if (remoteImageViewFindViewById != null) {
            i = 2131362924;
            TextView textView = (TextView) view.findViewById(2131362924);
            if (textView != null) {
                i = 2131363062;
                TextView textView2 = (TextView) view.findViewById(2131363062);
                if (textView2 != null) {
                    i = 2131366802;
                    TextView textView3 = (TextView) view.findViewById(2131366802);
                    if (textView3 != null) {
                        i = 2131366803;
                        RemoteImageView remoteImageViewFindViewById2 = view.findViewById(2131366803);
                        if (remoteImageViewFindViewById2 != null) {
                            i = 2131366812;
                            TextView textView4 = (TextView) view.findViewById(2131366812);
                            if (textView4 != null) {
                                return new b((FrameLayout) view, remoteImageViewFindViewById, textView, textView2, textView3, remoteImageViewFindViewById2, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public final FrameLayout b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "512926565") ? (FrameLayout) iSurgeon.surgeon$dispatch("512926565", new Object[]{this}) : this.a;
    }
}
