package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    public u(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
    }

    @NonNull
    public static u b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761598044")) {
            return (u) iSurgeon.surgeon$dispatch("761598044", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560052, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "366362339")) {
            return (u) iSurgeon2.surgeon$dispatch("366362339", new Object[]{constraintLayoutInflate});
        }
        int i = 2131367573;
        TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367573);
        if (textView != null) {
            i = 2131368018;
            TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131368018);
            if (textView2 != null) {
                return new u(constraintLayoutInflate, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "275474220") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("275474220", new Object[]{this}) : this.a;
    }
}
