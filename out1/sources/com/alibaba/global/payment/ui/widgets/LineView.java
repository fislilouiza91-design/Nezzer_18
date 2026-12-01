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
    public final Paint f12082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Direction f12083b;

    public enum Direction {
        LEFT_TOP_TO_RIGHT_DOWN(0),
        RIGHT_TOP_TO_LEFT_DOWN(1);

        private final int mValue;

        Direction(int i10) {
            this.mValue = i10;
        }

        public static Direction fromValue(int i10) {
            return i10 != 1 ? LEFT_TOP_TO_RIGHT_DOWN : RIGHT_TOP_TO_LEFT_DOWN;
        }
    }

    public LineView(Context context) {
        this(context, null);
    }

    public int getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1879889164") ? ((Integer) iSurgeon.surgeon$dispatch("1879889164", new Object[]{this})).intValue() : this.f12082a.getColor();
    }

    public Direction getDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660150797") ? (Direction) iSurgeon.surgeon$dispatch("660150797", new Object[]{this}) : this.f12083b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577781438")) {
            iSurgeon.surgeon$dispatch("-1577781438", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        Direction direction = this.f12083b;
        if (direction == Direction.LEFT_TOP_TO_RIGHT_DOWN) {
            canvas.drawLine(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f12082a);
        } else if (direction == Direction.RIGHT_TOP_TO_LEFT_DOWN) {
            canvas.drawLine(getWidth() - getPaddingRight(), getPaddingTop(), getPaddingLeft(), getHeight() - getPaddingBottom(), this.f12082a);
        }
    }

    public void setColor(int i10) {
        Paint paint = this.f12082a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303955586")) {
            iSurgeon.surgeon$dispatch("-303955586", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 != paint.getColor()) {
            paint.setColor(i10);
            invalidate();
        }
    }

    public void setDirection(Direction direction) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801785635")) {
            iSurgeon.surgeon$dispatch("-1801785635", new Object[]{this, direction});
        } else {
            if (direction == null || this.f12083b == direction) {
                return;
            }
            this.f12083b = direction;
            invalidate();
        }
    }

    public void setLineWidth(int i10) {
        Paint paint = this.f12082a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410076595")) {
            iSurgeon.surgeon$dispatch("-410076595", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 <= 0) {
            return;
        }
        float f10 = i10;
        if (paint.getStrokeWidth() != f10) {
            paint.setStrokeWidth(f10);
            invalidate();
        }
    }

    public LineView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LineView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069308152")) {
            iSurgeon.surgeon$dispatch("2069308152", new Object[]{this, attributeSet});
            return;
        }
        Paint paint = new Paint();
        this.f12082a = paint;
        paint.setAntiAlias(true);
        int iA = com.alibaba.global.payment.sdk.util.h.a(getContext(), 1.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.i4, 0, 0);
            this.f12083b = Direction.fromValue(typedArrayObtainStyledAttributes.getInt(1, 0));
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, iA);
            this.f12082a.setStrokeWidth(dimensionPixelOffset > 0 ? dimensionPixelOffset : iA);
            this.f12082a.setColor(typedArrayObtainStyledAttributes.getColor(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        this.f12082a.setColor(-65536);
        this.f12082a.setStrokeWidth(iA);
        this.f12083b = Direction.LEFT_TOP_TO_RIGHT_DOWN;
    }
}
