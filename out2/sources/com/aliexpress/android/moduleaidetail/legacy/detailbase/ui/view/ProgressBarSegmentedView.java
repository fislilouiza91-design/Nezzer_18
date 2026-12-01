package com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.combineorder.CombineProgressBar;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPickPoint;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPicksInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB-\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/ProgressBarSegmentedView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/l;", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;", "picksInfo", InitSecurityBridge.BLANK_STRING, "roundRadiusDp", "updateData", "(Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;F)V", "dpValue", "dp2px", "(Landroid/content/Context;F)I", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProgressBarSegmentedView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public float b;
    public final float c;
    public final int d;
    public final int e;
    public final int f;
    public int g;
    public int h;
    public int i;

    @NotNull
    public final Paint j;

    @NotNull
    public final Paint k;

    @NotNull
    public final RectF l;

    @NotNull
    public final RectF m;

    @NotNull
    public final ArrayList n;

    public ProgressBarSegmentedView(@Nullable Context context) {
        super(context);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        this.b = 60.0f;
        this.c = 100.0f;
        Context context3 = getContext();
        i.e(context3, "context");
        this.d = dp2px(context3, 2.0f);
        Context context4 = getContext();
        i.e(context4, "context");
        this.e = dp2px(context4, 2.0f);
        int color = Color.parseColor("#EBEBEB");
        this.f = color;
        this.g = Color.parseColor("#ffffff");
        this.h = Color.parseColor("#FD939D");
        this.i = Color.parseColor(CombineProgressBar.END_COLOR);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.g);
        this.k = paint2;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new ArrayList();
    }

    public final int dp2px(@NotNull Context context, float dpValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47853925")) {
            return ((Integer) iSurgeon.surgeon$dispatch("47853925", new Object[]{this, context, Float.valueOf(dpValue)})).intValue();
        }
        i.f(context, "context");
        try {
            return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return (int) (dpValue + 0.5f);
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        Iterator it;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1791711994")) {
            iSurgeon.surgeon$dispatch("-1791711994", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        double d = ((((double) this.b) * 1.0d) / ((double) this.c)) * ((double) width);
        int paddingLeft = getPaddingLeft();
        int width2 = getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop() + this.d;
        int height = (getHeight() - getPaddingBottom()) - this.e;
        RectF rectF = this.m;
        float f = paddingLeft;
        float f2 = paddingTop;
        float f3 = height;
        rectF.set(f, f2, width2, f3);
        float f4 = this.a;
        Paint paint = this.j;
        canvas.drawRoundRect(rectF, f4, f4, paint);
        Paint paint2 = this.k;
        if (width2 >= paddingLeft && height >= paddingTop) {
            paint2.setShader(new LinearGradient(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, getMeasuredWidth(), getMeasuredHeight(), this.h, this.i, Shader.TileMode.CLAMP));
            RectF rectF2 = this.l;
            rectF2.set(f, f2, (float) (((double) paddingLeft) + d), f3);
            float f5 = this.a;
            canvas.drawRoundRect(rectF2, f5, f5, paint2);
        }
        double d2 = 2;
        double height2 = (((double) ((getHeight() - getPaddingTop()) - getPaddingBottom())) * 1.0d) / d2;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        double d3 = 0.0d;
        if (height2 <= 0.0d || size <= 0 || width <= 0) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AddToMyPickPoint addToMyPickPoint = (AddToMyPickPoint) it2.next();
            float f6 = addToMyPickPoint.location;
            double d4 = f6;
            if (d3 > d4 || d4 > 1.0d) {
                it = it2;
                i = width;
            } else {
                float paddingLeft2 = (width * f6) + getPaddingLeft();
                it = it2;
                i = width;
                if (((double) paddingLeft2) + height2 > getWidth() - getPaddingRight()) {
                    paddingLeft2 = (float) (((double) (getWidth() - getPaddingRight())) - height2);
                    if (paddingLeft2 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                        paddingLeft2 = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                    }
                }
                double height3 = (((double) getHeight()) * 1.0d) / d2;
                if (addToMyPickPoint.reached) {
                    canvas.drawCircle(paddingLeft2, (float) height3, (float) height2, paint2);
                } else {
                    canvas.drawCircle(paddingLeft2, (float) height3, (float) height2, paint);
                }
            }
            width = i;
            it2 = it;
            d3 = 0.0d;
        }
    }

    public final void updateData(@Nullable AddToMyPicksInfo picksInfo, float roundRadiusDp) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "635835809")) {
            iSurgeon.surgeon$dispatch("635835809", new Object[]{this, picksInfo, Float.valueOf(roundRadiusDp)});
            return;
        }
        if (picksInfo == null) {
            return;
        }
        try {
            Context context = getContext();
            i.e(context, "context");
            this.a = dp2px(context, roundRadiusDp);
            this.j.setColor(this.f);
            this.k.setColor(this.g);
            try {
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(picksInfo.endColor)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Integer numValueOf = Integer.valueOf(Color.parseColor(CombineProgressBar.END_COLOR));
            if (Result.isFailure-impl(obj)) {
                obj = numValueOf;
            }
            this.i = ((Number) obj).intValue();
            try {
                obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(picksInfo.startColor)));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
            Integer numValueOf2 = Integer.valueOf(Color.parseColor(CombineProgressBar.END_COLOR));
            if (Result.isFailure-impl(obj2)) {
                obj2 = numValueOf2;
            }
            int iIntValue = ((Number) obj2).intValue();
            this.h = iIntValue;
            this.g = iIntValue;
            List<AddToMyPickPoint> list = picksInfo.points;
            if (list != null && (!list.isEmpty())) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                List<AddToMyPickPoint> list2 = picksInfo.points;
                i.c(list2);
                arrayList.addAll(list2);
            }
            float f = picksInfo.progress;
            double d = f;
            if (0.0d <= d && d <= 100.0d) {
                this.b = f;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(g.a(th3));
        }
        invalidate();
    }

    public ProgressBarSegmentedView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        this.b = 60.0f;
        this.c = 100.0f;
        Context context3 = getContext();
        i.e(context3, "context");
        this.d = dp2px(context3, 2.0f);
        Context context4 = getContext();
        i.e(context4, "context");
        this.e = dp2px(context4, 2.0f);
        int color = Color.parseColor("#EBEBEB");
        this.f = color;
        this.g = Color.parseColor("#ffffff");
        this.h = Color.parseColor("#FD939D");
        this.i = Color.parseColor(CombineProgressBar.END_COLOR);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.g);
        this.k = paint2;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new ArrayList();
    }

    public ProgressBarSegmentedView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        this.b = 60.0f;
        this.c = 100.0f;
        Context context3 = getContext();
        i.e(context3, "context");
        this.d = dp2px(context3, 2.0f);
        Context context4 = getContext();
        i.e(context4, "context");
        this.e = dp2px(context4, 2.0f);
        int color = Color.parseColor("#EBEBEB");
        this.f = color;
        this.g = Color.parseColor("#ffffff");
        this.h = Color.parseColor("#FD939D");
        this.i = Color.parseColor(CombineProgressBar.END_COLOR);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.g);
        this.k = paint2;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new ArrayList();
    }

    public ProgressBarSegmentedView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        this.b = 60.0f;
        this.c = 100.0f;
        Context context3 = getContext();
        i.e(context3, "context");
        this.d = dp2px(context3, 2.0f);
        Context context4 = getContext();
        i.e(context4, "context");
        this.e = dp2px(context4, 2.0f);
        int color = Color.parseColor("#EBEBEB");
        this.f = color;
        this.g = Color.parseColor("#ffffff");
        this.h = Color.parseColor("#FD939D");
        this.i = Color.parseColor(CombineProgressBar.END_COLOR);
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.j = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.g);
        this.k = paint2;
        this.l = new RectF();
        this.m = new RectF();
        this.n = new ArrayList();
    }
}
