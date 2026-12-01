package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    public b1(@NonNull RemoteImageView remoteImageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = remoteImageView;
        this.b = textView;
        this.c = textView2;
    }

    @NonNull
    public static b1 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516027699")) {
            return (b1) iSurgeon.surgeon$dispatch("516027699", new Object[]{view});
        }
        int i = 2131364152;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364152);
        if (remoteImageViewFindViewById != null) {
            i = 2131367211;
            TextView textView = (TextView) view.findViewById(2131367211);
            if (textView != null) {
                i = 2131368131;
                TextView textView2 = (TextView) view.findViewById(2131368131);
                if (textView2 != null) {
                    return new b1(remoteImageViewFindViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
