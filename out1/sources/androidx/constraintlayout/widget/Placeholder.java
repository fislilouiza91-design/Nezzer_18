package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f1513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1514c;

    public Placeholder(Context context) {
        super(context);
        this.f1512a = -1;
        this.f1513b = null;
        this.f1514c = 4;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f1514c);
        this.f1512a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.h0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f1512a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1512a);
                } else if (index == 1) {
                    this.f1514c = typedArrayObtainStyledAttributes.getInt(index, this.f1514c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f1513b;
    }

    public int getEmptyVisibility() {
        return this.f1514c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds(WVUtils.URL_DATA_CHAR, 0, 1, rect);
            canvas.drawText(WVUtils.URL_DATA_CHAR, ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f1512a == i10) {
            return;
        }
        View view = this.f1513b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.f1513b.getLayoutParams()).f1452a0 = false;
            this.f1513b = null;
        }
        this.f1512a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f1514c = i10;
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
        if (this.f1513b == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f1513b.getLayoutParams();
        ConstraintWidget constraintWidget = layoutParams2.f1474l0;
        constraintWidget.f1225c0 = 0;
        ConstraintWidget constraintWidget2 = layoutParams.f1474l0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget2.O[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour != dimensionBehaviour2) {
            constraintWidget2.L(constraintWidget.r());
        }
        ConstraintWidget constraintWidget3 = layoutParams.f1474l0;
        if (constraintWidget3.O[1] != dimensionBehaviour2) {
            constraintWidget3.I(layoutParams2.f1474l0.o());
        }
        layoutParams2.f1474l0.f1225c0 = 8;
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (this.f1512a == -1 && !isInEditMode()) {
            setVisibility(this.f1514c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f1512a);
        this.f1513b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams()).f1452a0 = true;
            this.f1513b.setVisibility(0);
            setVisibility(0);
        }
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1512a = -1;
        this.f1513b = null;
        this.f1514c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1512a = -1;
        this.f1513b = null;
        this.f1514c = 4;
        a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f1512a = -1;
        this.f1513b = null;
        this.f1514c = 4;
        a(attributeSet);
    }
}
