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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0016\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0002OPB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001e\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010\u001c\u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u0019J5\u0010!\u001a\u00020\r2\b\b\u0001\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\nH\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0007¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\nH\u0007¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\nH\u0007¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\nH\u0007¢\u0006\u0004\b'\u0010#J\u000f\u0010(\u001a\u00020\nH\u0007¢\u0006\u0004\b(\u0010#J7\u0010)\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010\u001c\u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0019J7\u0010*\u001a\u00020\r2\b\b\u0001\u0010\u001f\u001a\u00020\n2\b\b\u0001\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010 \u001a\u00020\n2\b\b\u0001\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010+\u001a\u00020\nH\u0017¢\u0006\u0004\b+\u0010#J\u000f\u0010,\u001a\u00020\nH\u0017¢\u0006\u0004\b,\u0010#J\u000f\u0010-\u001a\u00020\nH\u0017¢\u0006\u0004\b-\u0010#J\u000f\u0010.\u001a\u00020\nH\u0017¢\u0006\u0004\b.\u0010#J\u000f\u0010/\u001a\u00020\nH\u0017¢\u0006\u0004\b/\u0010#J\u000f\u00100\u001a\u00020\nH\u0017¢\u0006\u0004\b0\u0010#J\u0019\u00103\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00012\u0006\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000207H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\r2\b\b\u0001\u0010=\u001a\u00020\n¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\r2\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u0004\u0018\u00010@¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\r2\b\b\u0001\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\r2\b\b\u0001\u0010J\u001a\u00020\n¢\u0006\u0004\bK\u0010?J\u000f\u0010L\u001a\u00020FH\u0007¢\u0006\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/IMRemoteImageView;", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Loj1/p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/l;", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "width", "height", "oldWidth", "oldHeight", "onSizeChanged", "(IIII)V", "left", ProtocolConst.VAL_CORNER_TYPE_TOP, "right", ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "setContentPadding", Constants.KEY_START, "end", "setContentPaddingRelative", "getContentPaddingBottom", "()I", "getContentPaddingEnd", "getContentPaddingLeft", "getContentPaddingRight", "getContentPaddingStart", "getContentPaddingTop", "setPadding", "setPaddingRelative", "getPaddingBottom", "getPaddingEnd", "getPaddingLeft", "getPaddingRight", "getPaddingStart", "getPaddingTop", "Lcom/alibaba/aliexpress/painter/image/shape/PainterShapeType;", "painterShapeType", "setPainterImageShapeType", "(Lcom/alibaba/aliexpress/painter/image/shape/PainterShapeType;)V", "cornerRadius", "(I)Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Lcom/google/android/material/shape/a;", "shapeAppearanceModel", "setShapeAppearanceModel", "(Lcom/google/android/material/shape/a;)V", "getShapeAppearanceModel", "()Lcom/google/android/material/shape/a;", "strokeColorResourceId", "setStrokeColorResource", "(I)V", "Landroid/content/res/ColorStateList;", "strokeColor", "setStrokeColor", "(Landroid/content/res/ColorStateList;)V", "getStrokeColor", "()Landroid/content/res/ColorStateList;", "", "strokeWidth", "setStrokeWidth", "(F)V", "strokeWidthResourceId", "setStrokeWidthResource", "getStrokeWidth", "()F", "Companion", "a", "b", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class IMRemoteImageView extends RemoteImageView implements p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PainterShapeType C;
    public int D;

    @NotNull
    public final n E;

    @NotNull
    public final RectF F;

    @NotNull
    public final RectF G;

    @NotNull
    public final Paint H;

    @NotNull
    public final Paint I;

    @NotNull
    public final Path J;

    @Nullable
    public ColorStateList K;

    @Nullable
    public MaterialShapeDrawable L;

    @NotNull
    public a M;

    @Dimension
    public float N;

    @NotNull
    public final Path O;

    @Dimension
    public int P;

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
    public boolean W;

    public final class b extends ViewOutlineProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a = new Rect();

        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(@NotNull View view, @NotNull Outline outline) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "858588460")) {
                iSurgeon.surgeon$dispatch("858588460", new Object[]{this, view, outline});
                return;
            }
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            i.f(outline, "outline");
            IMRemoteImageView iMRemoteImageView = IMRemoteImageView.this;
            a aVar = iMRemoteImageView.M;
            MaterialShapeDrawable materialShapeDrawable = iMRemoteImageView.L;
            if (materialShapeDrawable == null) {
                materialShapeDrawable = new MaterialShapeDrawable(aVar);
                iMRemoteImageView.L = materialShapeDrawable;
            }
            RectF rectF = iMRemoteImageView.F;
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
    public IMRemoteImageView(@NotNull Context context) {
        this(context, null);
        i.f(context, "context");
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218055960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1218055960", new Object[]{this})).booleanValue();
        }
        return (this.T == Integer.MIN_VALUE && this.V == Integer.MIN_VALUE) ? false : true;
    }

    @NotNull
    public RemoteImageView cornerRadius(int cornerRadius) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578352058")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("1578352058", new Object[]{this, Integer.valueOf(cornerRadius)});
        }
        if (cornerRadius != this.D) {
            this.D = cornerRadius;
            e();
        }
        return this;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244780676")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1244780676", new Object[]{this})).booleanValue();
        }
        return getLayoutDirection() == 1;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194836059")) {
            iSurgeon.surgeon$dispatch("-194836059", new Object[]{this});
            return;
        }
        PainterShapeType painterShapeType = this.C;
        int i = painterShapeType == null ? -1 : c.a[painterShapeType.ordinal()];
        if (i == -1 || i == 1) {
            setShapeAppearanceModel(this.M.g(BitmapDescriptorFactory.HUE_RED));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            setShapeAppearanceModel(this.M.g(this.D));
            return;
        }
        a.C0032a c0032aF = this.M.f();
        l lVar = a.m;
        c0032aF.e = lVar;
        c0032aF.f = lVar;
        c0032aF.g = lVar;
        c0032aF.h = lVar;
        setShapeAppearanceModel(c0032aF.a());
    }

    public final void f(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501770220")) {
            iSurgeon.surgeon$dispatch("-1501770220", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        float f = this.N;
        float f2 = f == BitmapDescriptorFactory.HUE_RED ? BitmapDescriptorFactory.HUE_RED : f * 0.5f;
        RectF rectF = this.F;
        rectF.set(getPaddingLeft() + f2, getPaddingTop() + f2, (i - getPaddingRight()) - f2, (i2 - getPaddingBottom()) - f2);
        a aVar = this.M;
        Path path = this.J;
        this.E.a(aVar, 1.0f, rectF, null, path);
        Path path2 = this.O;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.G;
        rectF2.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, i, i2);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    @Dimension
    public final int getContentPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-671869742") ? ((Integer) iSurgeon.surgeon$dispatch("-671869742", new Object[]{this})).intValue() : this.S;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940370600")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-940370600", new Object[]{this})).intValue();
        }
        int i = this.V;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return d() ? this.P : this.R;
    }

    @Dimension
    public final int getContentPaddingLeft() {
        int i;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717679434")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1717679434", new Object[]{this})).intValue();
        }
        if (c()) {
            if (d() && (i2 = this.V) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!d() && (i = this.T) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.P;
    }

    @Dimension
    public final int getContentPaddingRight() {
        int i;
        int i2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566670921")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-566670921", new Object[]{this})).intValue();
        }
        if (c()) {
            if (d() && (i2 = this.T) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!d() && (i = this.V) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.R;
    }

    @Dimension
    public final int getContentPaddingStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108761679")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2108761679", new Object[]{this})).intValue();
        }
        int i = this.T;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        return d() ? this.R : this.P;
    }

    @Dimension
    public final int getContentPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-509652322") ? ((Integer) iSurgeon.surgeon$dispatch("-509652322", new Object[]{this})).intValue() : this.Q;
    }

    @Dimension
    public int getPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1983994623") ? ((Integer) iSurgeon.surgeon$dispatch("1983994623", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingBottom() - getContentPaddingBottom();
    }

    @Dimension
    public int getPaddingEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "50742859") ? ((Integer) iSurgeon.surgeon$dispatch("50742859", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingEnd() - getContentPaddingEnd();
    }

    @Dimension
    public int getPaddingLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1057933277") ? ((Integer) iSurgeon.surgeon$dispatch("-1057933277", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingLeft() - getContentPaddingLeft();
    }

    @Dimension
    public int getPaddingRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1589376534") ? ((Integer) iSurgeon.surgeon$dispatch("-1589376534", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingRight() - getContentPaddingRight();
    }

    @Dimension
    public int getPaddingStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163500004") ? ((Integer) iSurgeon.surgeon$dispatch("1163500004", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingStart() - getContentPaddingStart();
    }

    @Dimension
    public int getPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "481461137") ? ((Integer) iSurgeon.surgeon$dispatch("481461137", new Object[]{this})).intValue() : super/*android.widget.ImageView*/.getPaddingTop() - getContentPaddingTop();
    }

    @Override // oj1.p
    @NotNull
    public a getShapeAppearanceModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-690939755") ? (a) iSurgeon.surgeon$dispatch("-690939755", new Object[]{this}) : this.M;
    }

    @Nullable
    public final ColorStateList getStrokeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1929892727") ? (ColorStateList) iSurgeon.surgeon$dispatch("1929892727", new Object[]{this}) : this.K;
    }

    @Dimension
    public final float getStrokeWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "486975914") ? ((Float) iSurgeon.surgeon$dispatch("486975914", new Object[]{this})).floatValue() : this.N;
    }

    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868566538")) {
            iSurgeon.surgeon$dispatch("-1868566538", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPath(this.O, this.I);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1714633679")) {
            iSurgeon2.surgeon$dispatch("1714633679", new Object[]{this, canvas});
            return;
        }
        ColorStateList colorStateList = this.K;
        if (colorStateList == null) {
            return;
        }
        Paint paint = this.H;
        paint.setStrokeWidth(this.N);
        int colorForState = colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
        if (this.N <= BitmapDescriptorFactory.HUE_RED || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.J, paint);
    }

    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069794279")) {
            iSurgeon.surgeon$dispatch("-2069794279", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        super/*android.widget.ImageView*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (!this.W && isLayoutDirectionResolved()) {
            this.W = true;
            if (isPaddingRelative() || c()) {
                setPaddingRelative(super/*android.widget.ImageView*/.getPaddingStart(), super/*android.widget.ImageView*/.getPaddingTop(), super/*android.widget.ImageView*/.getPaddingEnd(), super/*android.widget.ImageView*/.getPaddingBottom());
            } else {
                setPadding(super/*android.widget.ImageView*/.getPaddingLeft(), super/*android.widget.ImageView*/.getPaddingTop(), super/*android.widget.ImageView*/.getPaddingRight(), super/*android.widget.ImageView*/.getPaddingBottom());
            }
        }
    }

    public void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706744708")) {
            iSurgeon.surgeon$dispatch("1706744708", new Object[]{this, Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(oldWidth), Integer.valueOf(oldHeight)});
        } else {
            super/*android.widget.ImageView*/.onSizeChanged(width, height, oldWidth, oldHeight);
            f(width, height);
        }
    }

    public final void setContentPadding(@Dimension int left, @Dimension int top, @Dimension int right, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941802242")) {
            iSurgeon.surgeon$dispatch("-941802242", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        this.T = Integer.MIN_VALUE;
        this.V = Integer.MIN_VALUE;
        super/*android.widget.ImageView*/.setPadding((super/*android.widget.ImageView*/.getPaddingLeft() - this.P) + left, (super/*android.widget.ImageView*/.getPaddingTop() - this.Q) + top, (super/*android.widget.ImageView*/.getPaddingRight() - this.R) + right, (super/*android.widget.ImageView*/.getPaddingBottom() - this.S) + bottom);
        this.P = left;
        this.Q = top;
        this.R = right;
        this.S = bottom;
    }

    public final void setContentPaddingRelative(@Dimension int start, @Dimension int top, @Dimension int end, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445176942")) {
            iSurgeon.surgeon$dispatch("-445176942", new Object[]{this, Integer.valueOf(start), Integer.valueOf(top), Integer.valueOf(end), Integer.valueOf(bottom)});
            return;
        }
        super/*android.widget.ImageView*/.setPaddingRelative((super/*android.widget.ImageView*/.getPaddingStart() - getContentPaddingStart()) + start, (super/*android.widget.ImageView*/.getPaddingTop() - this.Q) + top, (super/*android.widget.ImageView*/.getPaddingEnd() - getContentPaddingEnd()) + end, (super/*android.widget.ImageView*/.getPaddingBottom() - this.S) + bottom);
        this.P = d() ? end : start;
        this.Q = top;
        if (!d()) {
            start = end;
        }
        this.R = start;
        this.S = bottom;
    }

    public void setPadding(@Dimension int left, @Dimension int top, @Dimension int right, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-418127869")) {
            iSurgeon.surgeon$dispatch("-418127869", new Object[]{this, Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
        } else {
            super/*android.widget.ImageView*/.setPadding(getContentPaddingLeft() + left, getContentPaddingTop() + top, getContentPaddingRight() + right, getContentPaddingBottom() + bottom);
        }
    }

    public void setPaddingRelative(@Dimension int start, @Dimension int top, @Dimension int end, @Dimension int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424611433")) {
            iSurgeon.surgeon$dispatch("-424611433", new Object[]{this, Integer.valueOf(start), Integer.valueOf(top), Integer.valueOf(end), Integer.valueOf(bottom)});
        } else {
            super/*android.widget.ImageView*/.setPaddingRelative(getContentPaddingStart() + start, getContentPaddingTop() + top, getContentPaddingEnd() + end, getContentPaddingBottom() + bottom);
        }
    }

    public void setPainterImageShapeType(@Nullable PainterShapeType painterShapeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181441862")) {
            iSurgeon.surgeon$dispatch("181441862", new Object[]{this, painterShapeType});
        } else if (painterShapeType != this.C) {
            this.C = painterShapeType;
            e();
        }
    }

    @Override // oj1.p
    public void setShapeAppearanceModel(@NotNull a shapeAppearanceModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446691247")) {
            iSurgeon.surgeon$dispatch("446691247", new Object[]{this, shapeAppearanceModel});
            return;
        }
        i.f(shapeAppearanceModel, "shapeAppearanceModel");
        this.M = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.L;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        f(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public final void setStrokeColor(@Nullable ColorStateList strokeColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364398841")) {
            iSurgeon.surgeon$dispatch("-1364398841", new Object[]{this, strokeColor});
        } else {
            this.K = strokeColor;
            invalidate();
        }
    }

    public final void setStrokeColorResource(@ColorRes int strokeColorResourceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048757688")) {
            iSurgeon.surgeon$dispatch("-1048757688", new Object[]{this, Integer.valueOf(strokeColorResourceId)});
        } else {
            setStrokeColor(AppCompatResources.getColorStateList(getContext(), strokeColorResourceId));
        }
    }

    public final void setStrokeWidth(@Dimension float strokeWidth) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163555142")) {
            iSurgeon.surgeon$dispatch("-1163555142", new Object[]{this, Float.valueOf(strokeWidth)});
        } else {
            if (this.N == strokeWidth) {
                return;
            }
            this.N = strokeWidth;
            invalidate();
        }
    }

    public final void setStrokeWidthResource(@DimenRes int strokeWidthResourceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246594603")) {
            iSurgeon.surgeon$dispatch("246594603", new Object[]{this, Integer.valueOf(strokeWidthResourceId)});
        } else {
            setStrokeWidth(getResources().getDimensionPixelSize(strokeWidthResourceId));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"RestrictedApi"})
    public IMRemoteImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.E = new n();
        this.J = new Path();
        Context context2 = getContext();
        Paint paint = new Paint();
        this.I = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.F = new RectF();
        this.G = new RectF();
        this.O = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, d.G1, 0, 0);
        i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr….IMRemoteImageView, 0, 0)");
        setLayerType(2, null);
        this.K = lj1.c.a(context2, typedArrayObtainStyledAttributes, 9);
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.P = dimensionPixelSize;
        this.Q = dimensionPixelSize;
        this.R = dimensionPixelSize;
        this.S = dimensionPixelSize;
        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.H = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.M = a.b(context2, attributeSet, 0, 0).a();
        setOutlineProvider(new b());
    }
}
