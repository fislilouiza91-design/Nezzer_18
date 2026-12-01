package no1;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;

    public d(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363734948")) {
            iSurgeon.surgeon$dispatch("-363734948", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        if (recyclerView.getChildLayoutPosition(view) == 0) {
            rect.left = this.b;
        } else {
            rect.left = 0;
        }
        rect.right = this.a;
        rect.bottom = 0;
        rect.top = 0;
    }
}
