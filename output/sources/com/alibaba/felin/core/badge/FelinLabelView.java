package com.alibaba.felin.core.badge;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinLabelView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FelinLabelViewHelper f11489a;

    public FelinLabelView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        FelinLabelViewHelper felinLabelViewHelper = this.f11489a;
        if (felinLabelViewHelper.f11505p != FelinLabelViewHelper.LABEL_STYLE.TRIANGLE_STYLE) {
            canvas.save();
            if (felinLabelViewHelper.f11506q == FelinLabelViewHelper.LABEL_POS.RIGHT_BOTTOM) {
                canvas.translate(getMeasuredWidth() - (felinLabelViewHelper.f11502m * 2), getMeasuredHeight() - (felinLabelViewHelper.f11502m * 2));
            } else {
                canvas.translate(getMeasuredWidth() - (felinLabelViewHelper.f11502m * 2), getMeasuredHeight() - (felinLabelViewHelper.f11502m * 2));
            }
            float f12 = felinLabelViewHelper.f11502m;
            canvas.drawCircle(f12, f12, f12, felinLabelViewHelper.f11494e);
            if (!TextUtils.isEmpty(felinLabelViewHelper.f11504o)) {
                String str = felinLabelViewHelper.f11504o;
                int i12 = felinLabelViewHelper.f11502m;
                canvas.drawText(str, i12, (felinLabelViewHelper.f11493d.height() / 2) + i12, felinLabelViewHelper.f11492c);
            }
            canvas.restore();
            return;
        }
        if (canvas == null) {
            throw new IllegalArgumentException("LabelViewHelper draw canvas or view cant't be null!");
        }
        canvas.save();
        float f13 = felinLabelViewHelper.f11499j;
        if (f13 == -45.0f) {
            canvas.translate((-felinLabelViewHelper.f11500k) / 2, 0.0f);
            canvas.rotate(f13, felinLabelViewHelper.f11500k / 2, 0.0f);
        } else if (f13 == 45.0f) {
            canvas.translate(getMeasuredWidth() - ((int) (Math.sqrt(2.0d) * ((double) felinLabelViewHelper.f11501l))), -felinLabelViewHelper.f11501l);
            canvas.rotate(f13, 0.0f, felinLabelViewHelper.f11501l);
        }
        Path path = new Path();
        path.moveTo(0.0f, felinLabelViewHelper.f11501l);
        if (felinLabelViewHelper.f11498i < 0.0f) {
            felinLabelViewHelper.f11498i = 0.0f;
        }
        float f14 = felinLabelViewHelper.f11500k / 2;
        float f15 = felinLabelViewHelper.f11498i;
        path.lineTo(f14 - f15, f15);
        float f16 = felinLabelViewHelper.f11500k / 2;
        float f17 = felinLabelViewHelper.f11498i;
        path.lineTo(f16 + f17, f17);
        path.lineTo(felinLabelViewHelper.f11500k, felinLabelViewHelper.f11501l);
        path.close();
        canvas.drawPath(path, felinLabelViewHelper.f11494e);
        boolean zIsEmpty = TextUtils.isEmpty(felinLabelViewHelper.f11503n);
        float f18 = felinLabelViewHelper.f11495f;
        if (!zIsEmpty) {
            canvas.drawText(felinLabelViewHelper.f11503n, felinLabelViewHelper.f11500k / 2, felinLabelViewHelper.f11498i + f18 + felinLabelViewHelper.f11491b.height(), felinLabelViewHelper.f11490a);
        }
        if (!TextUtils.isEmpty(felinLabelViewHelper.f11504o)) {
            canvas.drawText(felinLabelViewHelper.f11504o, felinLabelViewHelper.f11500k / 2, felinLabelViewHelper.f11498i + f18 + felinLabelViewHelper.f11491b.height() + felinLabelViewHelper.f11497h + felinLabelViewHelper.f11493d.height(), felinLabelViewHelper.f11492c);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        int iSqrt = (int) (Math.sqrt(2.0d) * ((double) this.f11489a.f11501l));
        setMeasuredDimension(iSqrt, iSqrt);
    }

    public void setLabelBackGroundColor(int i12) {
        this.f11489a.f11494e.setColor(i12);
        invalidate();
    }

    public void setTextContent(String str) {
        FelinLabelViewHelper felinLabelViewHelper = this.f11489a;
        felinLabelViewHelper.f11504o = str;
        felinLabelViewHelper.a();
        invalidate();
    }

    public void setTextTitle(String str) {
        FelinLabelViewHelper felinLabelViewHelper = this.f11489a;
        felinLabelViewHelper.f11503n = str;
        felinLabelViewHelper.a();
        invalidate();
    }

    public FelinLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinLabelView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11489a = new FelinLabelViewHelper(context, attributeSet);
    }
}
