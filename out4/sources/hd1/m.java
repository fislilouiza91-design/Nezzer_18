package hd1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.widget.SelectedView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final SelectedView b;

    @NonNull
    public final TextView c;

    @NonNull
    public final TextView d;

    public m(@NonNull ConstraintLayout constraintLayout, @NonNull SelectedView selectedView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = selectedView;
        this.c = textView;
        this.d = textView2;
    }

    @NonNull
    public static m b(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1414547424")) {
            return (m) iSurgeon.surgeon$dispatch("1414547424", new Object[]{layoutInflater, viewGroup, Boolean.FALSE});
        }
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(2131560044, viewGroup, false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "945540199")) {
            return (m) iSurgeon2.surgeon$dispatch("945540199", new Object[]{constraintLayoutInflate});
        }
        int i = 2131363968;
        SelectedView selectedView = (SelectedView) constraintLayoutInflate.findViewById(2131363968);
        if (selectedView != null) {
            i = 2131367286;
            TextView textView = (TextView) constraintLayoutInflate.findViewById(2131367286);
            if (textView != null) {
                i = 2131367617;
                TextView textView2 = (TextView) constraintLayoutInflate.findViewById(2131367617);
                if (textView2 != null) {
                    return new m(constraintLayoutInflate, selectedView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @NonNull
    public final ConstraintLayout a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2074842346") ? (ConstraintLayout) iSurgeon.surgeon$dispatch("2074842346", new Object[]{this}) : this.a;
    }
}
