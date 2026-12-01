package tk;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f16223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f16224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f16225c;

    public f(@NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView) {
        this.f16223a = linearLayout;
        this.f16224b = appCompatTextView;
        this.f16225c = textView;
    }

    @NonNull
    public static f a(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-411048517")) {
            return (f) iSurgeon.surgeon$dispatch("-411048517", new Object[]{view});
        }
        int i10 = 2131367081;
        if (((AppCompatTextView) view.findViewById(2131367081)) != null) {
            i10 = 2131367179;
            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(2131367179);
            if (appCompatTextView != null) {
                i10 = 2131368062;
                TextView textView = (TextView) view.findViewById(2131368062);
                if (textView != null) {
                    return new f((LinearLayout) view, appCompatTextView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public final LinearLayout b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1659132807") ? (LinearLayout) iSurgeon.surgeon$dispatch("-1659132807", new Object[]{this}) : this.f16223a;
    }
}
