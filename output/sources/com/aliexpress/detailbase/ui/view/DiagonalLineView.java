package com.aliexpress.detailbase.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/detailbase/ui/view/DiagonalLineView;", "Landroid/view/View;", "Landroid/content/Context;", "ctx", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "style", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/l;", "onDraw", "(Landroid/graphics/Canvas;)V", "module-detail_release"}, k = 1, mv = {1, 4, 1})
public final class DiagonalLineView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f27349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f27350b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagonalLineView(@NotNull Context ctx) {
        super(ctx);
        i.f(ctx, "ctx");
        Context context = getContext();
        i.e(context, "context");
        Resources resources = context.getResources();
        int color = resources.getColor(2131100998);
        Paint paint = new Paint();
        this.f27349a = paint;
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStrokeWidth(resources.getDimension(2131165592));
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019742401")) {
            iSurgeon.surgeon$dispatch("2019742401", new Object[]{this});
            return;
        }
        HashMap map = this.f27350b;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "694710193")) {
            return (View) iSurgeon.surgeon$dispatch("694710193", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f27350b == null) {
            this.f27350b = new HashMap();
        }
        View view = (View) this.f27350b.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f27350b.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1116427330")) {
            iSurgeon.surgeon$dispatch("-1116427330", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawLine(getPaddingStart() + 0.0f, getPaddingTop() + 0.0f, getWidth() - getPaddingEnd(), getHeight() - getPaddingBottom(), this.f27349a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagonalLineView(@NotNull Context ctx, @Nullable AttributeSet attributeSet) {
        super(ctx, attributeSet);
        i.f(ctx, "ctx");
        Context context = getContext();
        i.e(context, "context");
        Resources resources = context.getResources();
        int color = resources.getColor(2131100998);
        Paint paint = new Paint();
        this.f27349a = paint;
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStrokeWidth(resources.getDimension(2131165592));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagonalLineView(@NotNull Context ctx, @Nullable AttributeSet attributeSet, int i12) {
        super(ctx, attributeSet, i12);
        i.f(ctx, "ctx");
        Context context = getContext();
        i.e(context, "context");
        Resources resources = context.getResources();
        int color = resources.getColor(2131100998);
        Paint paint = new Paint();
        this.f27349a = paint;
        paint.setAntiAlias(true);
        paint.setColor(color);
        paint.setStrokeWidth(resources.getDimension(2131165592));
    }
}
