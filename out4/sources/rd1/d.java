package rd1;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final TextView a;

    public d(@NotNull View view) {
        super(view);
        this.a = (TextView) view.findViewById(2131367633);
    }

    public final void S(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353305640")) {
            iSurgeon.surgeon$dispatch("-1353305640", new Object[]{this, str});
        } else if (TextUtils.isEmpty(str)) {
            this.a.setText(str);
        }
    }
}
