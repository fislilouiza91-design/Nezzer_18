package com.aliexpress.android.aeaicart.ui.dialog.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.service.utils.a;
import dh0.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/dialog/widget/ProductCardView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/l;", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Bitmap;", "bmp", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", InitSecurityBridge.BLANK_STRING, AEDetailRichTextBannerItem.TYPE_TEXT, "setLimitInfo", "(Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "visible", "setLimitInfoVisible", "(Z)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProductCardView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final float a;

    @SuppressLint({"UseKtx"})
    public final int b;

    @Nullable
    public Bitmap c;

    @Nullable
    public String d;
    public boolean e;
    public final float f;

    @NotNull
    public final TextPaint g;

    @NotNull
    public final Paint h;

    @NotNull
    public final Paint i;

    @NotNull
    public final RectF j;

    @NotNull
    public final Path k;

    @NotNull
    public final RectF l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View
    @SuppressLint({"UseKtx", "DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        Object obj;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430903842")) {
            iSurgeon.surgeon$dispatch("-430903842", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        try {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.j;
            rectF.set(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, width, height);
            Path path = this.k;
            path.reset();
            float f = this.a;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(path);
            canvas.drawColor(this.b);
            Bitmap bitmap = this.c;
            if (bitmap != null) {
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                float width3 = getWidth();
                float height3 = getHeight();
                float fMin = Math.min(width3 / width2, height3 / height2);
                float f2 = width2 * fMin;
                float f3 = height2 * fMin;
                float f4 = 2;
                float f5 = (width3 - f2) / f4;
                float f6 = (height3 - f3) / f4;
                RectF rectF2 = this.l;
                rectF2.set(f5, f6, f2 + f5, f3 + f6);
                canvas.drawBitmap(bitmap, (Rect) null, rectF2, (Paint) null);
            }
            canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, width, height, this.h);
            if (this.e && (str = this.d) != null && str.length() != 0) {
                String str2 = this.d;
                i.c(str2);
                Rect rect = new Rect();
                TextPaint textPaint = this.g;
                textPaint.getTextBounds(str2, 0, str2.length(), rect);
                float fHeight = rect.height();
                float fMax = Math.max(this.f, a.a(getContext(), 8.0f) + fHeight);
                float f7 = height - fMax;
                canvas.drawRect(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f7, width, height, this.i);
                float f8 = fMax + fHeight;
                float f9 = 2;
                canvas.drawText(TextUtils.ellipsize(str2, textPaint, width - (a.a(getContext(), 8.0f) * 2), TextUtils.TruncateAt.END).toString(), width / f9, ((f8 / f9) + f7) - a.a(getContext(), 2.0f), textPaint);
            }
            canvas.restore();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195275265")) {
            iSurgeon.surgeon$dispatch("1195275265", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
        } else {
            int iA = a.a(getContext(), 90.0f);
            setMeasuredDimension(View.resolveSize(iA, widthMeasureSpec), View.resolveSize(iA, heightMeasureSpec));
        }
    }

    public final void setImageBitmap(@Nullable Bitmap bmp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245537036")) {
            iSurgeon.surgeon$dispatch("1245537036", new Object[]{this, bmp});
        } else {
            this.c = bmp;
            invalidate();
        }
    }

    public final void setLimitInfo(@Nullable String text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864317229")) {
            iSurgeon.surgeon$dispatch("1864317229", new Object[]{this, text});
            return;
        }
        this.d = text;
        this.e = !(text == null || text.length() == 0);
        invalidate();
    }

    public final void setLimitInfoVisible(boolean visible) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533124095")) {
            iSurgeon.surgeon$dispatch("1533124095", new Object[]{this, Boolean.valueOf(visible)});
        } else {
            this.e = visible;
            invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ ProductCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.a = a.a(context, 8.0f);
        this.b = Color.parseColor("#F5F5F5");
        this.f = a.a(context, 24.0f);
        float fA = a.a(context, 10.0f);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(-1);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(fA);
        this.g = textPaint;
        Paint paint = new Paint();
        paint.setColor(150994944);
        this.h = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1728053248);
        this.i = paint2;
        this.j = new RectF();
        this.k = new Path();
        this.l = new RectF();
        f.j(this);
    }
}
