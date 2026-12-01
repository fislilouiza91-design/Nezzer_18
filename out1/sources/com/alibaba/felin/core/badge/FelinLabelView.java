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
    public final FelinLabelViewHelper f9380a;

    public FelinLabelView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        FelinLabelViewHelper felinLabelViewHelper = this.f9380a;
        if (felinLabelViewHelper.f9396p != FelinLabelViewHelper.LABEL_STYLE.TRIANGLE_STYLE) {
            canvas.save();
            if (felinLabelViewHelper.f9397q == FelinLabelViewHelper.LABEL_POS.RIGHT_BOTTOM) {
                canvas.translate(getMeasuredWidth() - (felinLabelViewHelper.f9393m * 2), getMeasuredHeight() - (felinLabelViewHelper.f9393m * 2));
            } else {
                canvas.translate(getMeasuredWidth() - (felinLabelViewHelper.f9393m * 2), getMeasuredHeight() - (felinLabelViewHelper.f9393m * 2));
            }
            float f10 = felinLabelViewHelper.f9393m;
            canvas.drawCircle(f10, f10, f10, felinLabelViewHelper.f9385e);
            if (!TextUtils.isEmpty(felinLabelViewHelper.f9395o)) {
                String str = felinLabelViewHelper.f9395o;
                int i10 = felinLabelViewHelper.f9393m;
                canvas.drawText(str, i10, (felinLabelViewHelper.f9384d.height() / 2) + i10, felinLabelViewHelper.f9383c);
            }
            canvas.restore();
            return;
        }
        if (canvas == null) {
            throw new IllegalArgumentException("LabelViewHelper draw canvas or view cant't be null!");
        }
        canvas.save();
        float f11 = felinLabelViewHelper.f9390j;
        if (f11 == -45.0f) {
            canvas.translate((-felinLabelViewHelper.f9391k) / 2, 0.0f);
            canvas.rotate(f11, felinLabelViewHelper.f9391k / 2, 0.0f);
        } else if (f11 == 45.0f) {
            canvas.translate(getMeasuredWidth() - ((int) (Math.sqrt(2.0d) * ((double) felinLabelViewHelper.f9392l))), -felinLabelViewHelper.f9392l);
            canvas.rotate(f11, 0.0f, felinLabelViewHelper.f9392l);
        }
        Path path = new Path();
        path.moveTo(0.0f, felinLabelViewHelper.f9392l);
        if (felinLabelViewHelper.f9389i < 0.0f) {
            felinLabelViewHelper.f9389i = 0.0f;
        }
        float f12 = felinLabelViewHelper.f9391k / 2;
        float f13 = felinLabelViewHelper.f9389i;
        path.lineTo(f12 - f13, f13);
        float f14 = felinLabelViewHelper.f9391k / 2;
        float f15 = felinLabelViewHelper.f9389i;
        path.lineTo(f14 + f15, f15);
        path.lineTo(felinLabelViewHelper.f9391k, felinLabelViewHelper.f9392l);
        path.close();
        canvas.drawPath(path, felinLabelViewHelper.f9385e);
        boolean zIsEmpty = TextUtils.isEmpty(felinLabelViewHelper.f9394n);
        float f16 = felinLabelViewHelper.f9386f;
        if (!zIsEmpty) {
            canvas.drawText(felinLabelViewHelper.f9394n, felinLabelViewHelper.f9391k / 2, felinLabelViewHelper.f9389i + f16 + felinLabelViewHelper.f9382b.height(), felinLabelViewHelper.f9381a);
        }
        if (!TextUtils.isEmpty(felinLabelViewHelper.f9395o)) {
            canvas.drawText(felinLabelViewHelper.f9395o, felinLabelViewHelper.f9391k / 2, felinLabelViewHelper.f9389i + f16 + felinLabelViewHelper.f9382b.height() + felinLabelViewHelper.f9388h + felinLabelViewHelper.f9384d.height(), felinLabelViewHelper.f9383c);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int iSqrt = (int) (Math.sqrt(2.0d) * ((double) this.f9380a.f9392l));
        setMeasuredDimension(iSqrt, iSqrt);
    }

    public void setLabelBackGroundColor(int i10) {
        this.f9380a.f9385e.setColor(i10);
        invalidate();
    }

    public void setTextContent(String str) {
        FelinLabelViewHelper felinLabelViewHelper = this.f9380a;
        felinLabelViewHelper.f9395o = str;
        felinLabelViewHelper.a();
        invalidate();
    }

    public void setTextTitle(String str) {
        FelinLabelViewHelper felinLabelViewHelper = this.f9380a;
        felinLabelViewHelper.f9394n = str;
        felinLabelViewHelper.a();
        invalidate();
    }

    public FelinLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FelinLabelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9380a = new FelinLabelViewHelper(context, attributeSet);
    }
}
