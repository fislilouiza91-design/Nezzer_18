package hd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.CommonError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextView a;

    @NonNull
    public final TextView b;

    public u0(@NonNull TextView textView, @NonNull TextView textView2) {
        this.a = textView;
        this.b = textView2;
    }

    @NonNull
    public static u0 a(@NonNull LayoutInflater layoutInflater, @Nullable CommonError commonError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180851896")) {
            return (u0) iSurgeon.surgeon$dispatch("1180851896", new Object[]{layoutInflater, commonError, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560084, (ViewGroup) commonError, false);
        commonError.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-128466689")) {
            return (u0) iSurgeon2.surgeon$dispatch("-128466689", new Object[]{viewInflate});
        }
        int i = 2131364209;
        if (((ImageView) viewInflate.findViewById(2131364209)) != null) {
            i = 2131367352;
            TextView textView = (TextView) viewInflate.findViewById(2131367352);
            if (textView != null) {
                i = 2131367813;
                TextView textView2 = (TextView) viewInflate.findViewById(2131367813);
                if (textView2 != null) {
                    return new u0(textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
