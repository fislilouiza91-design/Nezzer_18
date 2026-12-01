package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    public w0(@NonNull RemoteImageView remoteImageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = remoteImageView;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982042533")) {
            return (w0) iSurgeon.surgeon$dispatch("1982042533", new Object[]{view});
        }
        int i = 2131364149;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364149);
        if (remoteImageViewFindViewById != null) {
            i = 2131367073;
            TextView textView = (TextView) view.findViewById(2131367073);
            if (textView != null) {
                i = 2131367149;
                TextView textView2 = (TextView) view.findViewById(2131367149);
                if (textView2 != null) {
                    i = 2131367158;
                    TextView textView3 = (TextView) view.findViewById(2131367158);
                    if (textView3 != null) {
                        return new w0(remoteImageViewFindViewById, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
