package hd1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextView a;

    public c1(@NonNull TextView textView) {
        this.a = textView;
    }

    @NonNull
    public static c1 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216609969")) {
            return (c1) iSurgeon.surgeon$dispatch("216609969", new Object[]{view});
        }
        int i = 2131364263;
        if (((ImageView) view.findViewById(2131364263)) != null) {
            i = 2131367211;
            TextView textView = (TextView) view.findViewById(2131367211);
            if (textView != null) {
                return new c1(textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
