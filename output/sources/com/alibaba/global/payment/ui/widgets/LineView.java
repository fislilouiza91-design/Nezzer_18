package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class LineView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f14199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Direction f14200b;

    public enum Direction {
        LEFT_TOP_TO_RIGHT_DOWN(0),
        RIGHT_TOP_TO_LEFT_DOWN(1);

        private final int mValue;

        Direction(int i12) {
            this.mValue = i12;
        }

        public static Direction fromValue(int i12) {
            return i12 != 1 ? LEFT_TOP_TO_RIGHT_DOWN : RIGHT_TOP_TO_LEFT_DOWN;
        }
    }

    public LineView(Context context) {
        this(context, null);
    }

    public int getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1879889164") ? ((Integer) iSurgeon.surgeon$dispatch("1879889164", new Object[]{this})).intValue() : this.f14199a.getColor();
    }

    public Direction getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660150797") ? (Direction) iSurgeon.surgeon$dispatch("660150797", new Object[]{this}) : this.f14200b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577781438")) {
            iSurgeon.surgeon$dispatch("-1577781438", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        Direction direction = this.f14200b;
        if (direction == Direction.LEFT_TOP_TO_RIGHT_DOWN) {
            canvas.drawLine(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f14199a);
        } else if (direction == Direction.RIGHT_TOP_TO_LEFT_DOWN) {
            canvas.drawLine(getWidth() - getPaddingRight(), getPaddingTop(), getPaddingLeft(), getHeight() - getPaddingBottom(), this.f14199a);
        }
    }

    public void setColor(int i12) {
        Paint paint = this.f14199a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303955586")) {
            iSurgeon.surgeon$dispatch("-303955586", new Object[]{this, Integer.valueOf(i12)});
        } else if (i12 != paint.getColor()) {
            paint.setColor(i12);
            invalidate();
        }
    }

    public void setDirection(Direction direction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801785635")) {
            iSurgeon.surgeon$dispatch("-1801785635", new Object[]{this, direction});
        } else {
            if (direction == null || this.f14200b == direction) {
                return;
            }
            this.f14200b = direction;
            invalidate();
        }
    }

    public void setLineWidth(int i12) {
        Paint paint = this.f14199a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410076595")) {
            iSurgeon.surgeon$dispatch("-410076595", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 <= 0) {
            return;
        }
        float f12 = i12;
        if (paint.getStrokeWidth() != f12) {
            paint.setStrokeWidth(f12);
            invalidate();
        }
    }

    public LineView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LineView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069308152")) {
            iSurgeon.surgeon$dispatch("2069308152", new Object[]{this, attributeSet});
            return;
        }
        Paint paint = new Paint();
        this.f14199a = paint;
        paint.setAntiAlias(true);
        int iA = com.alibaba.global.payment.sdk.util.h.a(getContext(), 1.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25036i4, 0, 0);
            this.f14200b = Direction.fromValue(typedArrayObtainStyledAttributes.getInt(1, 0));
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, iA);
            this.f14199a.setStrokeWidth(dimensionPixelOffset > 0 ? dimensionPixelOffset : iA);
            this.f14199a.setColor(typedArrayObtainStyledAttributes.getColor(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        this.f14199a.setColor(-65536);
        this.f14199a.setStrokeWidth(iA);
        this.f14200b = Direction.LEFT_TOP_TO_RIGHT_DOWN;
    }
}
