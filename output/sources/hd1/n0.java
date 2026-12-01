package hd1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f54784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f54785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f54786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f54787d;

    public n0(@NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f54784a = textView;
        this.f54785b = textView2;
        this.f54786c = textView3;
        this.f54787d = textView4;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430905671")) {
            return (n0) iSurgeon.surgeon$dispatch("430905671", new Object[]{view});
        }
        int i12 = 2131362930;
        if (((Barrier) view.findViewById(2131362930)) != null) {
            i12 = 2131364098;
            if (((ImageView) view.findViewById(2131364098)) != null) {
                i12 = 2131365779;
                TextView textView = (TextView) view.findViewById(2131365779);
                if (textView != null) {
                    i12 = 2131366829;
                    if (((Barrier) view.findViewById(2131366829)) != null) {
                        i12 = 2131367313;
                        TextView textView2 = (TextView) view.findViewById(2131367313);
                        if (textView2 != null) {
                            i12 = 2131367545;
                            TextView textView3 = (TextView) view.findViewById(2131367545);
                            if (textView3 != null) {
                                i12 = 2131367692;
                                TextView textView4 = (TextView) view.findViewById(2131367692);
                                if (textView4 != null) {
                                    return new n0(textView, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i12)));
    }
}
