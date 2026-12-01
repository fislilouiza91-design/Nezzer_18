package hd1;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatTextView a;

    @NonNull
    public final TextView b;

    public j0(@NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = appCompatTextView;
        this.b = textView;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340805287")) {
            return (j0) iSurgeon.surgeon$dispatch("-1340805287", new Object[]{view});
        }
        int i = 2131363724;
        if (view.findViewById(2131363724) != null) {
            i = 2131363727;
            if (view.findViewById(2131363727) != null) {
                i = 2131367877;
                AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367877);
                if (appCompatTextViewFindViewById != null) {
                    i = 2131368062;
                    TextView textView = (TextView) view.findViewById(2131368062);
                    if (textView != null) {
                        return new j0(textView, appCompatTextViewFindViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
