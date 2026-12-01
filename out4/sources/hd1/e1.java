package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final RemoteImageView a;

    @NonNull
    public final TextView b;

    public e1(@NonNull RemoteImageView remoteImageView, @NonNull TextView textView) {
        this.a = remoteImageView;
        this.b = textView;
    }

    @NonNull
    public static e1 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444747769")) {
            return (e1) iSurgeon.surgeon$dispatch("444747769", new Object[]{view});
        }
        int i = 2131364394;
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131364394);
        if (remoteImageViewFindViewById != null) {
            i = 2131367211;
            TextView textView = (TextView) view.findViewById(2131367211);
            if (textView != null) {
                return new e1(remoteImageViewFindViewById, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
