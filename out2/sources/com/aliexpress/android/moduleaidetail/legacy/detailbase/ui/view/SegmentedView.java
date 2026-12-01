package com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.combineorder.CombineProgressBar;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPickPoint;
import com.aliexpress.android.moduleaidetail.legacy.smartsku.data.model.AddToMyPicksInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB-\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u001a\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/SegmentedView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/l;", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;", "picksInfo", InitSecurityBridge.BLANK_STRING, "spaceDp", "roundRadiusDp", InitSecurityBridge.BLANK_STRING, "needRtl", "updateData", "(Lcom/aliexpress/android/moduleaidetail/legacy/smartsku/data/model/AddToMyPicksInfo;FFZ)V", "dpValue", "dp2px", "(Landroid/content/Context;F)I", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SegmentedView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;
    public int c;

    @NotNull
    public final RectF d;
    public boolean e;

    @NotNull
    public final Paint f;

    @NotNull
    public final Paint g;

    @NotNull
    public final ArrayList h;

    public SegmentedView(@Nullable Context context) {
        super(context);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        Context context3 = getContext();
        i.e(context3, "context");
        this.b = dp2px(context3, 5.0f);
        int color = Color.parseColor("#EBEBEB");
        this.c = Color.parseColor("#FFAB2A");
        Color.parseColor(CombineProgressBar.END_COLOR);
        Color.parseColor(CombineProgressBar.END_COLOR);
        this.d = new RectF();
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.c);
        this.g = paint2;
        this.h = new ArrayList();
    }

    public static /* synthetic */ void updateData$default(SegmentedView segmentedView, AddToMyPicksInfo addToMyPicksInfo, float f, float f2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        segmentedView.updateData(addToMyPicksInfo, f, f2, z);
    }

    public final void a(int i, int i2, int i3, AddToMyPickPoint addToMyPickPoint, Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298245761")) {
            iSurgeon.surgeon$dispatch("298245761", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), addToMyPickPoint, canvas});
            return;
        }
        double d = (((double) i) * 1.0d) / ((double) i2);
        double paddingLeft = (((double) i3) * d) + ((double) (this.a * i3)) + ((double) getPaddingLeft());
        double paddingLeft2 = (d * ((double) (1 + i3))) + ((double) (this.a * i3)) + ((double) getPaddingLeft());
        float paddingTop = getPaddingTop();
        float f = (float) paddingLeft2;
        float height = getHeight() - getPaddingBottom();
        RectF rectF = this.d;
        rectF.set((float) paddingLeft, paddingTop, f, height);
        if (addToMyPickPoint.reached) {
            float f2 = this.b;
            canvas.drawRoundRect(rectF, f2, f2, this.g);
        } else {
            float f3 = this.b;
            canvas.drawRoundRect(rectF, f3, f3, this.f);
        }
    }

    public final int dp2px(@NotNull Context context, float dpValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637401303")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1637401303", new Object[]{this, context, Float.valueOf(dpValue)})).intValue();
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818000074")) {
            iSurgeon.surgeon$dispatch("818000074", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) - ((size - 1) * this.a);
        if (this.e) {
            int i = 0;
            for (Object obj : y.X(arrayList)) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                a(width, size, i, (AddToMyPickPoint) obj, canvas);
                i = i2;
            }
            return;
        }
        int i3 = 0;
        for (Object obj2 : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                r.l();
                throw null;
            }
            a(width, size, i3, (AddToMyPickPoint) obj2, canvas);
            i3 = i4;
        }
    }

    public final void updateData(@Nullable AddToMyPicksInfo picksInfo, float spaceDp, float roundRadiusDp, boolean needRtl) {
        Object obj;
        Object obj2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511326001")) {
            iSurgeon.surgeon$dispatch("1511326001", new Object[]{this, picksInfo, Float.valueOf(spaceDp), Float.valueOf(roundRadiusDp), Boolean.valueOf(needRtl)});
            return;
        }
        if (picksInfo == null) {
            return;
        }
        this.e = needRtl;
        Context context = getContext();
        i.e(context, "context");
        this.a = dp2px(context, spaceDp);
        Context context2 = getContext();
        i.e(context2, "context");
        this.b = dp2px(context2, roundRadiusDp);
        try {
            try {
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(picksInfo.endColor)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Integer numValueOf = Integer.valueOf(Color.parseColor(CombineProgressBar.END_COLOR));
            if (Result.isFailure-impl(obj)) {
                obj = numValueOf;
            }
            int iIntValue = ((Number) obj).intValue();
            this.c = iIntValue;
            this.g.setColor(iIntValue);
            try {
                obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(picksInfo.startColor)));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
            Integer numValueOf2 = Integer.valueOf(Color.parseColor("#FD939D"));
            if (Result.isFailure-impl(obj2)) {
                obj2 = numValueOf2;
            }
            ((Number) obj2).intValue();
            try {
                obj3 = Result.constructor-impl(Integer.valueOf(Color.parseColor(picksInfo.endColor)));
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(g.a(th3));
            }
            Integer numValueOf3 = Integer.valueOf(Color.parseColor(CombineProgressBar.END_COLOR));
            if (Result.isFailure-impl(obj3)) {
                obj3 = numValueOf3;
            }
            ((Number) obj3).intValue();
            List<AddToMyPickPoint> list = picksInfo.points;
            if (list != null && (!list.isEmpty())) {
                ArrayList arrayList = this.h;
                arrayList.clear();
                List<AddToMyPickPoint> list2 = picksInfo.points;
                i.c(list2);
                arrayList.addAll(list2);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th4) {
            Result.constructor-impl(g.a(th4));
        }
        invalidate();
    }

    public SegmentedView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        Context context3 = getContext();
        i.e(context3, "context");
        this.b = dp2px(context3, 5.0f);
        int color = Color.parseColor("#EBEBEB");
        this.c = Color.parseColor("#FFAB2A");
        Color.parseColor(CombineProgressBar.END_COLOR);
        Color.parseColor(CombineProgressBar.END_COLOR);
        this.d = new RectF();
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.c);
        this.g = paint2;
        this.h = new ArrayList();
    }

    public SegmentedView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        Context context3 = getContext();
        i.e(context3, "context");
        this.b = dp2px(context3, 5.0f);
        int color = Color.parseColor("#EBEBEB");
        this.c = Color.parseColor("#FFAB2A");
        Color.parseColor(CombineProgressBar.END_COLOR);
        Color.parseColor(CombineProgressBar.END_COLOR);
        this.d = new RectF();
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.c);
        this.g = paint2;
        this.h = new ArrayList();
    }

    public SegmentedView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Context context2 = getContext();
        i.e(context2, "context");
        this.a = dp2px(context2, 5.0f);
        Context context3 = getContext();
        i.e(context3, "context");
        this.b = dp2px(context3, 5.0f);
        int color = Color.parseColor("#EBEBEB");
        this.c = Color.parseColor("#FFAB2A");
        Color.parseColor(CombineProgressBar.END_COLOR);
        Color.parseColor(CombineProgressBar.END_COLOR);
        this.d = new RectF();
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(color);
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(style);
        paint2.setColor(this.c);
        this.g = paint2;
        this.h = new ArrayList();
    }
}
