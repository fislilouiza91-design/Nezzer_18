package com.taobao.message.opensdk.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class VerticalDividerItemDecoration extends DividerItemDecoration {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int lineColor;
    private int lineWidth;
    private final Rect mBounds;
    private Drawable mDivider;
    private int marginLeft;
    private int marginRight;

    public VerticalDividerItemDecoration(Context context) {
        super(context, 1);
        this.mBounds = new Rect();
    }

    private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735070888")) {
            iSurgeon.surgeon$dispatch("735070888", new Object[]{this, canvas, recyclerView});
            return;
        }
        canvas.save();
        int i = this.marginLeft;
        int width = recyclerView.getWidth() - this.marginRight;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.mBounds);
            int iRound = Math.round(childAt.getTranslationY()) + this.mBounds.bottom;
            this.mDivider.setBounds(i, iRound - this.lineWidth, width, iRound);
            this.mDivider.draw(canvas);
        }
        canvas.restore();
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8189621")) {
            iSurgeon.surgeon$dispatch("-8189621", new Object[]{this, canvas, recyclerView, state});
        } else {
            drawVertical(canvas, recyclerView);
        }
    }

    public void setDivider(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174619641")) {
            iSurgeon.surgeon$dispatch("174619641", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        this.lineWidth = i;
        this.lineColor = i2;
        this.mDivider = new ColorDrawable(i2);
    }

    public void setMargin(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789287126")) {
            iSurgeon.surgeon$dispatch("-1789287126", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.marginLeft = i;
            this.marginRight = i2;
        }
    }
}
