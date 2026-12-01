package pp1;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.model.ContentDiffer;
import com.lazada.msg.ui.model.ItemDiffer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f<T> extends DiffUtil.ItemCallback<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @SuppressLint({"DiffUtilEquals"})
    public final boolean areContentsTheSame(@NonNull T t, @NonNull T t2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833172292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1833172292", new Object[]{this, t, t2})).booleanValue();
        }
        return t instanceof ContentDiffer ? ((ContentDiffer) t).contentEquals(t2) : t.equals(t2);
    }

    public final boolean areItemsTheSame(@NonNull T t, @NonNull T t2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011175158")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1011175158", new Object[]{this, t, t2})).booleanValue();
        }
        return t instanceof ItemDiffer ? ((ItemDiffer) t).itemEquals(t2) : t.equals(t2);
    }

    @Nullable
    public final Object getChangePayload(@NonNull T t, @NonNull T t2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340757263")) {
            return iSurgeon.surgeon$dispatch("-1340757263", new Object[]{this, t, t2});
        }
        return t instanceof ContentDiffer ? ((ContentDiffer) t).getChangePayload(t2) : super.getChangePayload(t, t2);
    }
}
