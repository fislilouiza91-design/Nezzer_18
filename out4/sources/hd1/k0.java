package hd1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ImageView a;

    @NonNull
    public final AppCompatTextView b;

    @NonNull
    public final TextView c;

    public k0(@NonNull ImageView imageView, @NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = imageView;
        this.b = appCompatTextView;
        this.c = textView;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1250876417")) {
            return (k0) iSurgeon.surgeon$dispatch("-1250876417", new Object[]{view});
        }
        int i = 2131363724;
        if (view.findViewById(2131363724) != null) {
            i = 2131363727;
            if (view.findViewById(2131363727) != null) {
                i = 2131364305;
                ImageView imageView = (ImageView) view.findViewById(2131364305);
                if (imageView != null) {
                    i = 2131367877;
                    AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367877);
                    if (appCompatTextViewFindViewById != null) {
                        i = 2131368062;
                        TextView textView = (TextView) view.findViewById(2131368062);
                        if (textView != null) {
                            return new k0(imageView, textView, appCompatTextViewFindViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
