package tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CommonError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f16226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f16227b;

    public g(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f16226a = textView;
        this.f16227b = textView2;
    }

    @NonNull
    public static g a(@NonNull LayoutInflater layoutInflater, @Nullable CommonError commonError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687759100")) {
            return (g) iSurgeon.surgeon$dispatch("-1687759100", new Object[]{layoutInflater, commonError, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131559618, (ViewGroup) commonError, false);
        commonError.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1171280949")) {
            return (g) iSurgeon2.surgeon$dispatch("-1171280949", new Object[]{viewInflate});
        }
        int i10 = 2131364209;
        if (((ImageView) viewInflate.findViewById(2131364209)) != null) {
            i10 = 2131367352;
            TextView textView = (TextView) viewInflate.findViewById(2131367352);
            if (textView != null) {
                i10 = 2131367813;
                TextView textView2 = (TextView) viewInflate.findViewById(2131367813);
                if (textView2 != null) {
                    return new g(textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
