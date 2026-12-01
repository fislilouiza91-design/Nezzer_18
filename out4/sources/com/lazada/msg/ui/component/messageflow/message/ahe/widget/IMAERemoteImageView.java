package com.lazada.msg.ui.component.messageflow.message.ahe.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.aliexpress.component.ahe.view.AERemoteImageView;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.a;
import com.taobao.accs.common.Constants;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import oj1.l;
import oj1.n;
import oj1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0016\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0002PQB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001e\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010\u001c\u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0019J5\u0010!\u001a\u00020\r2\b\b\u0001\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\nH\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0007¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\nH\u0007¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\nH\u0007¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\nH\u0007¢\u0006\u0004\b'\u0010#J\u000f\u0010(\u001a\u00020\nH\u0007¢\u0006\u0004\b(\u0010#J7\u0010)\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010\u001c\u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0019J7\u0010*\u001a\u00020\r2\b\b\u0001\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010+\u001a\u00020\nH\u0017¢\u0006\u0004\b+\u0010#J\u000f\u0010,\u001a\u00020\nH\u0017¢\u0006\u0004\b,\u0010#J\u000f\u0010-\u001a\u00020\nH\u0017¢\u0006\u0004\b-\u0010#J\u000f\u0010.\u001a\u00020\nH\u0017¢\u0006\u0004\b.\u0010#J\u000f\u0010/\u001a\u00020\nH\u0017¢\u0006\u0004\b/\u0010#J\u000f\u00100\u001a\u00020\nH\u0017¢\u0006\u0004\b0\u0010#J\u0019\u00103\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u0002062\u0006\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00107J\u0017\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\r2\b\b\u0001\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u0004\u0018\u00010A¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\r2\b\b\u0001\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\r2\b\b\u0001\u0010K\u001a\u00020\n¢\u0006\u0004\bL\u0010@J\u000f\u0010M\u001a\u00020GH\u0007¢\u0006\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/IMAERemoteImageView;", "Lcom/aliexpress/component/ahe/view/AERemoteImageView;", "Loj1/p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "width", "height", "oldWidth", "oldHeight", "onSizeChanged", "(IIII)V", "left", ProtocolConst.VAL_CORNER_TYPE_TOP, "right", ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "setContentPadding", Constants.KEY_START, "end", "setContentPaddingRelative", "getContentPaddingBottom", "()I", "getContentPaddingEnd", "getContentPaddingLeft", "getContentPaddingRight", "getContentPaddingStart", "getContentPaddingTop", "setPadding", "setPaddingRelative", "getPaddingBottom", "getPaddingEnd", "getPaddingLeft", "getPaddingRight", "getPaddingStart", "getPaddingTop", "Lcom/alibaba/aliexpress/painter/image/shape/PainterShapeType;", "painterShapeType", "setPainterImageShapeType", "(Lcom/alibaba/aliexpress/painter/image/shape/PainterShapeType;)V", "cornerRadius", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "(I)Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Lcom/google/android/material/shape/a;", "shapeAppearanceModel", "setShapeAppearanceModel", "(Lcom/google/android/material/shape/a;)V", "getShapeAppearanceModel", "()Lcom/google/android/material/shape/a;", "strokeColorResourceId", "setStrokeColorResource", "(I)V", "Landroid/content/res/ColorStateList;", "strokeColor", "setStrokeColor", "(Landroid/content/res/ColorStateList;)V", "getStrokeColor", "()Landroid/content/res/ColorStateList;", "", "strokeWidth", "setStrokeWidth", "(F)V", "strokeWidthResourceId", "setStrokeWidthResource", "getStrokeWidth", "()F", "Companion", "a", "b", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class IMAERemoteImageView extends AERemoteImageView implements p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PainterShapeType D;
    public int E;

    @NotNull
    public final n F;

    @NotNull
    public final RectF G;

    @NotNull
    public final RectF H;

    @NotNull
    public final Paint I;

    @NotNull
    public final Paint J;

    @NotNull
    public final Path K;

    @Nullable
    public ColorStateList L;

    @Nullable
    public MaterialShapeDrawable M;

    @NotNull
    public a N;

    @Dimension
    public float O;

    @NotNull
    public final Path P;

    @Dimension
    public int Q;

    @Dimension
    public int R;

    @Dimension
    public int S;

    @Dimension
    public int T;

    @Dimension
    public int V;

    @Dimension
    public int W;
    public boolean c0;

    public final class b extends ViewOutlineProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a = new Rect();

        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(@NotNull View view, @NotNull Outline outline) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "945229960")) {
                iSurgeon.surgeon$dispatch("945229960", new Object[]{this, view, outline});
                return;
            }
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            i.f(outline, "outline");
            IMAERemoteImageView iMAERemoteImageView = IMAERemoteImageView.this;
            a aVar = iMAERemoteImageView.N;
            MaterialShapeDrawable materialShapeDrawable = iMAERemoteImageView.M;
            if (materialShapeDrawable == null) {
                materialShapeDrawable = new MaterialShapeDrawable(aVar);
                iMAERemoteImageView.M = materialShapeDrawable;
            }
            RectF rectF = iMAERemoteImageView.G;
            Rect rect = this.a;
            rectF.round(rect);
            materialShapeDrawable.setBounds(rect);
            materialShapeDrawable.getOutline(outline);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PainterShapeType.values().length];
            try {
                iArr[PainterShapeType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PainterShapeType.CIRCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PainterShapeType.ROUND_CORNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMAERemoteImageView(@NotNull Context context) {
        this(context, null);
        i.f(context, "context");
    }

    @NotNull
    public RemoteImageView cornerRadius(int cornerRadius) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350344982")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("350344982", new Object[]{this, Integer.valueOf(cornerRadius)});
        }
        if (cornerRadius != this.E) {
            this.E = cornerRadius;
            g();
        }
        return this;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351374580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1351374580", new Object[]{this})).booleanValue();
        }
        return (this.V == Integer.MIN_VALUE && this.W == Integer.MIN_VALUE) ? false : true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96716328")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-96716328", new Object[]{this})).booleanValue();
        }
        return getLayoutDirection() == 1;
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534989001")) {
            iSurgeon.surgeon$dispatch("534989001", new Object[]{this});
            return;
        }
        PainterShapeType painterShapeType = this.D;
        int i = painterShapeType == null ? -1 : c.a[painterShapeType.ordinal()];
        if (i == -1 || i == 1) {
            setShapeAppearanceModel(this.N.g(BitmapDescriptorFactory.HUE_RED));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            setShapeAppearanceModel(this.N.g(this.E));
            return;
        }
        a.C0032a c0032aF = this.N.f();
        l lVar = a.m;
        c0032aF.e = lVar;
        c0032aF.f = lVar;
        c0032aF.g = lVar;
        c0032aF.h = lVar;
        setShapeAppearanceModel(c0032aF.a());
    }

    @Dimension
    public final int getContentPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "16566318") ? ((Integer) iSurgeon.surgeon$dispatch("16566318", new Object[]{this})).intValue() : this.T;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412792452")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1412792452", new Object[]{this})).intValue();
        }
        int i = this.W;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return f() ? this.Q : this.S;
    }

    @Dimension
    public final int getContentPaddingLeft() {
        int i;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817112338")) {
            return ((Integer) iSurgeon.surgeon$dispatch("817112338", new Object[]{this})).intValue();
        }
        if (e()) {
            if (f() && (i2 = this.W) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!f() && (i = this.V) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.Q;
    }

    @Dimension
    public final int getContentPaddingRight() {
        int i;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702462683")) {
            return ((Integer) iSurgeon.surgeon$dispatch("702462683", new Object[]{this})).intValue();
        }
        if (e()) {
            if (f() && (i2 = this.V) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!f() && (i = this.W) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.S;
    }

    @Dimension
    public final int getContentPaddingStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-839628075")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-839628075", new Object[]{this})).intValue();
        }
        int i = this.V;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return f() ? this.S : this.Q;
    }

    @Dimension
    public final int getContentPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-982074174") ? ((Integer) iSurgeon.surgeon$dispatch("-982074174", new Object[]{this})).intValue() : this.R;
    }

    @Dimension
    public int getPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "42694435") ? ((Integer) iSurgeon.surgeon$dispatch("42694435", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingBottom() - getContentPaddingBottom();
    }

    @Dimension
    public int getPaddingEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "299515047") ? ((Integer) iSurgeon.surgeon$dispatch("299515047", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingEnd() - getContentPaddingEnd();
    }

    @Dimension
    public int getPaddingLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1935930041") ? ((Integer) iSurgeon.surgeon$dispatch("-1935930041", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingLeft() - getContentPaddingLeft();
    }

    @Dimension
    public int getPaddingRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1257494854") ? ((Integer) iSurgeon.surgeon$dispatch("1257494854", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingRight() - getContentPaddingRight();
    }

    @Dimension
    public int getPaddingStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-284595904") ? ((Integer) iSurgeon.surgeon$dispatch("-284595904", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingStart() - getContentPaddingStart();
    }

    @Dimension
    public int getPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "730233325") ? ((Integer) iSurgeon.surgeon$dispatch("730233325", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingTop() - getContentPaddingTop();
    }

    @Override // oj1.p
    @NotNull
    public a getShapeAppearanceModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1874801223") ? (a) iSurgeon.surgeon$dispatch("-1874801223", new Object[]{this}) : this.N;
    }

    @Nullable
    public final ColorStateList getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "703122387") ? (ColorStateList) iSurgeon.surgeon$dispatch("703122387", new Object[]{this}) : this.L;
    }

    @Dimension
    public final float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391020850") ? ((Float) iSurgeon.surgeon$dispatch("-391020850", new Object[]{this})).floatValue() : this.O;
    }

    public final void h(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1552533904")) {
            iSurgeon.surgeon$dispatch("-1552533904", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        float f = this.O;
        float f2 = f == BitmapDescriptorFactory.HUE_RED ? BitmapDescriptorFactory.HUE_RED : f * 0.5f;
        RectF rectF = this.G;
        rectF.set(getPaddingLeft() + f2, getPaddingTop() + f2, (i - getPaddingRight()) - f2, (i2 - getPaddingBottom()) - f2);
        a aVar = this.N;
        Path path = this.K;
        this.F.a(aVar, 1.0f, rectF, null, path);
        Path path2 = this.P;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.H;
        rectF2.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, i, i2);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1407027026")) {
            iSurgeon.surgeon$dispatch("1407027026", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.P, this.J);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1747073749")) {
            iSurgeon2.surgeon$dispatch("-1747073749", new Object[]{this, canvas});
            return;
        }
        ColorStateList colorStateList = this.L;
        if (colorStateList == null) {
            return;
        }
        Paint paint = this.I;
        paint.setStrokeWidth(this.O);
        int colorForState = colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
        if (this.O <= BitmapDescriptorFactory.HUE_RED || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.K, paint);
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903644533")) {
            iSurgeon.surgeon$dispatch("1903644533", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        super/*android.widget.ImageView*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (!this.c0 && isLayoutDirectionResolved()) {
            this.c0 = true;
            if (isPaddingRelative() || e()) {
                setPaddingRelative(super/*android.widget.ImageView*/.getPaddingStart(), super/*android.widget.ImageView*/.getPaddingTop(), super/*android.widget.ImageView*/.getPaddingEnd(), super/*android.widget.ImageView*/.getPaddingBottom());
            } else {
                setPadding(super/*android.widget.ImageView*/.getPaddingLeft(), super/*android.widget.ImageView*/.getPaddingTop(), super/*android.widget.ImageView*/.getPaddingRight(), super/*android.widget.ImageView*/.getPaddingBottom());
            }
        }
    }

    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655981024")) {
            iSurgeon.surgeon$dispatch("1655981024", new Object[]{this, Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(oldWidth), Integer.valueOf(oldHeight)});
        } else {
            super/*android.widget.ImageView*/.onSizeChanged(width, height, oldWidth, oldHeight);
            h(width, height);
        }
    }

    public final void setContentPadding(@Dimension int left, @Dimension int top, @Dimension int right, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592989530")) {
            iSurgeon.surgeon$dispatch("1592989530", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        this.V = Integer.MIN_VALUE;
        this.W = Integer.MIN_VALUE;
        super/*android.widget.ImageView*/.setPadding((super/*android.widget.ImageView*/.getPaddingLeft() - this.Q) + left, (super/*android.widget.ImageView*/.getPaddingTop() - this.R) + top, (super/*android.widget.ImageView*/.getPaddingRight() - this.S) + right, (super/*android.widget.ImageView*/.getPaddingBottom() - this.T) + bottom);
        this.Q = left;
        this.R = top;
        this.S = right;
        this.T = bottom;
    }

    public final void setContentPaddingRelative(@Dimension int start, @Dimension int top, @Dimension int end, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648733166")) {
            iSurgeon.surgeon$dispatch("648733166", new Object[]{this, Integer.valueOf(start), Integer.valueOf(top), Integer.valueOf(end), Integer.valueOf(bottom)});
            return;
        }
        super/*android.widget.ImageView*/.setPaddingRelative((super/*android.widget.ImageView*/.getPaddingStart() - getContentPaddingStart()) + start, (super/*android.widget.ImageView*/.getPaddingTop() - this.R) + top, (super/*android.widget.ImageView*/.getPaddingEnd() - getContentPaddingEnd()) + end, (super/*android.widget.ImageView*/.getPaddingBottom() - this.T) + bottom);
        this.Q = f() ? end : start;
        this.R = top;
        if (!f()) {
            start = end;
        }
        this.S = start;
        this.T = bottom;
    }

    public void setPadding(@Dimension int left, @Dimension int top, @Dimension int right, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296124633")) {
            iSurgeon.surgeon$dispatch("-1296124633", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
        } else {
            super/*android.widget.ImageView*/.setPadding(getContentPaddingLeft() + left, getContentPaddingTop() + top, getContentPaddingRight() + right, getContentPaddingBottom() + bottom);
        }
    }

    public void setPaddingRelative(@Dimension int start, @Dimension int top, @Dimension int end, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844522171")) {
            iSurgeon.surgeon$dispatch("844522171", new Object[]{this, Integer.valueOf(start), Integer.valueOf(top), Integer.valueOf(end), Integer.valueOf(bottom)});
        } else {
            super/*android.widget.ImageView*/.setPaddingRelative(getContentPaddingStart() + start, getContentPaddingTop() + top, getContentPaddingEnd() + end, getContentPaddingBottom() + bottom);
        }
    }

    public void setPainterImageShapeType(@Nullable PainterShapeType painterShapeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994756002")) {
            iSurgeon.surgeon$dispatch("1994756002", new Object[]{this, painterShapeType});
        } else if (painterShapeType != this.D) {
            this.D = painterShapeType;
            g();
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NotNull a shapeAppearanceModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893275893")) {
            iSurgeon.surgeon$dispatch("-1893275893", new Object[]{this, shapeAppearanceModel});
            return;
        }
        i.f(shapeAppearanceModel, "shapeAppearanceModel");
        this.N = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.M;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        h(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public final void setStrokeColor(@Nullable ColorStateList strokeColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739573717")) {
            iSurgeon.surgeon$dispatch("-739573717", new Object[]{this, strokeColor});
        } else {
            this.L = strokeColor;
            invalidate();
        }
    }

    public final void setStrokeColorResource(@ColorRes int strokeColorResourceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360321628")) {
            iSurgeon.surgeon$dispatch("-360321628", new Object[]{this, Integer.valueOf(strokeColorResourceId)});
        } else {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), strokeColorResourceId));
        }
    }

    public final void setStrokeWidth(@Dimension float strokeWidth) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683316246")) {
            iSurgeon.surgeon$dispatch("1683316246", new Object[]{this, Float.valueOf(strokeWidth)});
        } else {
            if (this.O == strokeWidth) {
                return;
            }
            this.O = strokeWidth;
            invalidate();
        }
    }

    public final void setStrokeWidthResource(@DimenRes int strokeWidthResourceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935030663")) {
            iSurgeon.surgeon$dispatch("935030663", new Object[]{this, Integer.valueOf(strokeWidthResourceId)});
        } else {
            setStrokeWidth(getResources().getDimensionPixelSize(strokeWidthResourceId));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"RestrictedApi"})
    public IMAERemoteImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.F = new n();
        this.K = new Path();
        Context context2 = getContext();
        Paint paint = new Paint();
        this.J = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.G = new RectF();
        this.H = new RectF();
        this.P = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, d.F1, 0, 0);
        i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…MAERemoteImageView, 0, 0)");
        setLayerType(2, null);
        this.L = lj1.c.a(context2, typedArrayObtainStyledAttributes, 9);
        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.Q = dimensionPixelSize;
        this.R = dimensionPixelSize;
        this.S = dimensionPixelSize;
        this.T = dimensionPixelSize;
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.I = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.N = a.b(context2, attributeSet, 0, 0).a();
        setOutlineProvider(new b());
    }
}
