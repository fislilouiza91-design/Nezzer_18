package com.taobao.message.opensdk.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionItemDecoration extends RecyclerView.ItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int column;
    private int space;
    private int topSpace;

    public ExpressionItemDecoration(int i, int i2, int i3) {
        this.space = i;
        this.column = i3;
        this.topSpace = i2;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452413517")) {
            iSurgeon.surgeon$dispatch("452413517", new Object[]{this, rect, view, recyclerView, state});
            return;
        }
        MessageLog.e("ExpressionItem", "position:" + recyclerView.getChildLayoutPosition(view) + " cloumn: " + this.column);
        if (recyclerView.getChildLayoutPosition(view) < this.column) {
            rect.top = this.topSpace;
        } else {
            rect.top = this.space;
        }
    }
}
