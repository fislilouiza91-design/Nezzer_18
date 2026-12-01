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
import com.aliexpress.w.library.widget.CommonEmpty;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final TextView a;

    public t0(@NonNull TextView textView) {
        this.a = textView;
    }

    @NonNull
    public static t0 a(@NonNull LayoutInflater layoutInflater, @Nullable CommonEmpty commonEmpty) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146500674")) {
            return (t0) iSurgeon.surgeon$dispatch("1146500674", new Object[]{layoutInflater, commonEmpty, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560083, (ViewGroup) commonEmpty, false);
        commonEmpty.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "302679113")) {
            return (t0) iSurgeon2.surgeon$dispatch("302679113", new Object[]{viewInflate});
        }
        int i = 2131364310;
        if (((ImageView) viewInflate.findViewById(2131364310)) != null) {
            i = 2131367631;
            TextView textView = (TextView) viewInflate.findViewById(2131367631);
            if (textView != null) {
                return new t0(textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
