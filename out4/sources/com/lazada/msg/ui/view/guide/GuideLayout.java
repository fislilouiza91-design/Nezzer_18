package com.lazada.msg.ui.view.guide;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.n;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.t;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.common.Constants;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import oj1.f;
import oj1.g;
import oj1.h;
import oj1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u0085\u00012\u00020\u00012\u00020\u0002:\t\u0086\u0001\u0087\u0001\u0088\u0001t\u0089\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fB+\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020!2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J\u0019\u0010\"\u001a\u00020$2\b\u0010(\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b\"\u0010)J+\u0010.\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b.\u0010/J3\u00101\u001a\u00020\u00162\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010$2\u0006\u00100\u001a\u00020\u0016H\u0014¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00112\u0006\u00105\u001a\u00020*H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00112\u0006\u00105\u001a\u00020*H\u0016¢\u0006\u0004\b8\u00107J\u001f\u0010;\u001a\u00020\u00112\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0013J\u001f\u0010<\u001a\u00020\u00112\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010\u0013J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0011H\u0014¢\u0006\u0004\b?\u0010>J\u0015\u0010B\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bD\u0010CJ\r\u0010E\u001a\u00020\u0011¢\u0006\u0004\bE\u0010>J\u0015\u0010G\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\u0016¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\n¢\u0006\u0004\bJ\u00104J\u0017\u0010M\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bM\u0010NJ\u0019\u00109\u001a\u00020\u00112\b\b\u0002\u0010,\u001a\u00020\nH\u0007¢\u0006\u0004\b9\u00104J\r\u0010O\u001a\u00020\u0011¢\u0006\u0004\bO\u0010>J\r\u0010P\u001a\u00020\u0011¢\u0006\u0004\bP\u0010>J\u0017\u0010R\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u00104J\u0019\u0010U\u001a\u00020\u00112\b\b\u0002\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0011¢\u0006\u0004\bW\u0010>J\u001d\u0010X\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\n2\u0006\u00105\u001a\u00020*¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\n2\u0006\u00105\u001a\u00020*¢\u0006\u0004\bZ\u0010YJ\u001d\u0010\\\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\n2\u0006\u00105\u001a\u00020*¢\u0006\u0004\b\\\u0010YJ\u001d\u0010]\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\n2\u0006\u00105\u001a\u00020*¢\u0006\u0004\b]\u0010YJ\u0017\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010,\u001a\u00020\n¢\u0006\u0004\b_\u0010`J\u0017\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b_\u0010aJ\u0017\u0010b\u001a\u0004\u0018\u00010^2\u0006\u0010[\u001a\u00020\n¢\u0006\u0004\bb\u0010`J\u0017\u0010d\u001a\u00020\u00112\u0006\u0010c\u001a\u00020^H\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020\u00112\u0006\u0010c\u001a\u00020^H\u0016¢\u0006\u0004\bf\u0010eJ\u001f\u0010i\u001a\u00020\u00112\u0006\u0010g\u001a\u00020\n2\u0006\u0010h\u001a\u00020\nH\u0014¢\u0006\u0004\bi\u0010\u0013J/\u0010n\u001a\u00020\u00112\u0006\u0010j\u001a\u00020\n2\u0006\u0010k\u001a\u00020\n2\u0006\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\nH\u0014¢\u0006\u0004\bn\u0010oJ7\u0010u\u001a\u00020\u00112\u0006\u0010p\u001a\u00020\u00162\u0006\u0010q\u001a\u00020\n2\u0006\u0010r\u001a\u00020\n2\u0006\u0010s\u001a\u00020\n2\u0006\u0010t\u001a\u00020\nH\u0014¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020\u00112\u0006\u0010x\u001a\u00020wH\u0014¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0011H\u0014¢\u0006\u0004\b{\u0010>R\u001c\u0010\u007f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b|\u0010}\u0012\u0004\b~\u0010>R\u0014\u0010\u0082\u0001\u001a\u00020\n8F¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0014\u0010\u0084\u0001\u001a\u00020\n8F¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0081\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/lazada/msg/ui/view/guide/GuideLayout;", "Landroid/view/ViewGroup;", "Lcom/lazada/msg/ui/view/guide/c$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "localGuideVersion", "lastGuideVersion", "Lkotlin/l;", "setGuideVersions", "(II)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/drawable/Drawable;", "background", "setBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "Lcom/lazada/msg/ui/view/guide/GuideLayout$LayoutParams;", "generateLayoutParams", "(Landroid/util/AttributeSet;)Lcom/lazada/msg/ui/view/guide/GuideLayout$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "p", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "lp", "(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/View;", "child", "index", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "preventRequestLayout", "addViewInLayout", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z", "removeViewAt", "(I)V", AKPopConfig.ATTACH_MODE_VIEW, "removeViewInLayout", "(Landroid/view/View;)V", "removeView", Constants.KEY_START, "count", "removeViews", "removeViewsInLayout", "removeAllViewsInLayout", "()V", "onAttachedToWindow", "Lcom/lazada/msg/ui/view/guide/GuideLayout$b;", "listener", "addOnStepChangedListener", "(Lcom/lazada/msg/ui/view/guide/GuideLayout$b;)V", "removeOnStepChangedListener", "removeAllOnStepChangedListener", "autoDismiss", "setAutoDismiss", "(Z)V", "backMode", "setBackMode", "Lcom/lazada/msg/ui/view/guide/GuideLayout$c;", "stepChecker", "setStepChecker", "(Lcom/lazada/msg/ui/view/guide/GuideLayout$c;)V", "nextStep", "preStep", RemoteMessageConst.Notification.VISIBILITY, "setVisibility", "", "delay", "showWithStartDelay", "(J)V", "dismiss", "bindStepView", "(ILandroid/view/View;)V", "unbindStepView", "stepType", "bindStepViewByType", "unbindStepViewByType", "Lcom/lazada/msg/ui/view/guide/c;", "getStep", "(I)Lcom/lazada/msg/ui/view/guide/c;", "(Landroid/view/View;)Lcom/lazada/msg/ui/view/guide/c;", "getStepByType", "step", "postReLayoutStep", "(Lcom/lazada/msg/ui/view/guide/c;)V", "reLayoutStep", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "m", "I", "getMBackMode$annotations", "mBackMode", "getGuideLocalVersion", "()I", "guideLocalVersion", "getGuideLastVersion", "guideLastVersion", "Companion", "BackMode", "a", "LayoutParams", "c", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuideLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideLayout.kt\ncom/lazada/msg/ui/view/guide/GuideLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Context.kt\ncom/lazada/msg/ui/util/ContextKt\n*L\n1#1,1002:1\n1#2:1003\n16#3,8:1004\n*S KotlinDebug\n*F\n+ 1 GuideLayout.kt\ncom/lazada/msg/ui/view/guide/GuideLayout\n*L\n292#1:1004,8\n*E\n"})
public final class GuideLayout extends ViewGroup implements com.lazada.msg.ui.view.guide.c.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int BACK_MODE_DISMISS = 2;
    public static final int BACK_MODE_PRE_STEP = 1;
    public static final int BACK_MODE_SYSTEM = 0;
    public static final int DEFAULT_CHILD_GRAVITY = 17;

    @Nullable
    public Drawable a;
    public boolean b;

    @NotNull
    public final Paint c;

    @NotNull
    public final ArrayList<b> d;
    public int e;
    public boolean f;
    public final float g;

    @Nullable
    public final g h;

    @NotNull
    public final f i;

    @NotNull
    public final com.lazada.msg.ui.view.guide.b j;
    public int k;
    public int l;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int mBackMode;

    @NotNull
    public final d n;

    @NotNull
    public final t o;

    @NotNull
    public final com.aliexpress.android.tracking.ui.dialog.a p;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0083\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/lazada/msg/ui/view/guide/GuideLayout$BackMode;", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface BackMode {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/lazada/msg/ui/view/guide/GuideLayout$LayoutParams;", "Landroid/view/ViewGroup$MarginLayoutParams;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Position", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class LayoutParams extends ViewGroup.MarginLayoutParams {

        @JvmField
        public int a;

        @JvmField
        public final int b;

        @JvmField
        public int c;

        @JvmField
        public int d;

        @JvmField
        public int e;

        @JvmField
        public int f;

        @JvmField
        public int g;

        @JvmField
        public int h;

        @JvmField
        @Nullable
        public com.lazada.msg.ui.view.guide.c i;

        @JvmField
        public float j;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/lazada/msg/ui/view/guide/GuideLayout$LayoutParams$Position;", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface Position {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "c");
            this.a = -1;
            this.c = 3;
            this.j = Float.MIN_VALUE;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.A1);
            i.e(typedArrayObtainStyledAttributes, "c.obtainStyledAttributes…eable.GuideLayout_Layout)");
            this.a = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.c = typedArrayObtainStyledAttributes.getInt(2, 3);
            this.b = typedArrayObtainStyledAttributes.getInt(3, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, -1);
            if (dimensionPixelSize >= 0) {
                this.d = dimensionPixelSize;
                this.e = dimensionPixelSize;
                this.f = dimensionPixelSize;
                this.g = dimensionPixelSize;
            } else {
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1);
                int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, -1);
                if (dimensionPixelSize2 >= 0) {
                    this.d = dimensionPixelSize2;
                    this.f = dimensionPixelSize2;
                } else {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
                }
                if (dimensionPixelSize3 >= 0) {
                    this.e = dimensionPixelSize3;
                    this.g = dimensionPixelSize3;
                } else {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                }
            }
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.j = typedArrayObtainStyledAttributes.getDimension(1, Float.MIN_VALUE);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public interface b {
        void a(boolean z);

        void b(@Nullable com.lazada.msg.ui.view.guide.c cVar, @Nullable com.lazada.msg.ui.view.guide.c cVar2);
    }

    public interface c {
    }

    public static final class d extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
            super(false);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1633319140")) {
                iSurgeon.surgeon$dispatch("1633319140", new Object[]{this});
                return;
            }
            GuideLayout guideLayout = GuideLayout.this;
            int i = guideLayout.mBackMode;
            if (i == 1) {
                guideLayout.preStep();
            } else {
                if (i != 2) {
                    return;
                }
                guideLayout.dismiss();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideLayout(@NotNull Context context) {
        this(context, null);
        i.f(context, "context");
    }

    public static void a(GuideLayout guideLayout, com.lazada.msg.ui.view.guide.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115772474")) {
            iSurgeon.surgeon$dispatch("2115772474", new Object[]{guideLayout, cVar});
            return;
        }
        i.f(guideLayout, "this$0");
        i.f(cVar, "$step");
        guideLayout.reLayoutStep(cVar);
    }

    public static void b(View view, GuideLayout guideLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308368924")) {
            iSurgeon.surgeon$dispatch("1308368924", new Object[]{guideLayout, view});
        } else {
            guideLayout.preStep();
        }
    }

    public static void c(GuideLayout guideLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306766638")) {
            iSurgeon.surgeon$dispatch("306766638", new Object[]{guideLayout});
        } else {
            guideLayout.setVisibility(0);
            start$default(guideLayout, 0, 1, null);
        }
    }

    public static void d(View view, GuideLayout guideLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684264131")) {
            iSurgeon.surgeon$dispatch("684264131", new Object[]{guideLayout, view});
        } else {
            guideLayout.nextStep();
        }
    }

    private static /* synthetic */ void getMBackMode$annotations() {
    }

    public static /* synthetic */ void showWithStartDelay$default(GuideLayout guideLayout, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 100;
        }
        guideLayout.showWithStartDelay(j);
    }

    public static /* synthetic */ void start$default(GuideLayout guideLayout, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = guideLayout.e;
        }
        guideLayout.start(i);
    }

    public final void addOnStepChangedListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039042112")) {
            iSurgeon.surgeon$dispatch("-1039042112", new Object[]{this, listener});
            return;
        }
        i.f(listener, "listener");
        ArrayList<b> arrayList = this.d;
        if (arrayList.contains(listener)) {
            return;
        }
        arrayList.add(listener);
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View child, int index, @Nullable ViewGroup.LayoutParams params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228999940")) {
            iSurgeon.surgeon$dispatch("-1228999940", new Object[]{this, child, Integer.valueOf(index), params});
            return;
        }
        if (!checkLayoutParams(params)) {
            params = generateLayoutParams(params);
        }
        if (child != null && (params instanceof LayoutParams)) {
            LayoutParams layoutParams = (LayoutParams) params;
            int i = layoutParams.b;
            layoutParams.i = new com.lazada.msg.ui.view.guide.c(child, this);
        }
        if (child != null) {
            f(child);
        }
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(@Nullable View child, int index, @Nullable ViewGroup.LayoutParams params, boolean preventRequestLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "38104557")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("38104557", new Object[]{this, child, Integer.valueOf(index), params, Boolean.valueOf(preventRequestLayout)})).booleanValue();
        }
        if (!checkLayoutParams(params)) {
            params = generateLayoutParams(params);
        }
        if (child != null && (params instanceof LayoutParams)) {
            LayoutParams layoutParams = (LayoutParams) params;
            int i = layoutParams.b;
            layoutParams.i = new com.lazada.msg.ui.view.guide.c(child, this);
        }
        if (child != null) {
            f(child);
        }
        return super.addViewInLayout(child, index, params, preventRequestLayout);
    }

    public final void bindStepView(int index, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52004693")) {
            iSurgeon.surgeon$dispatch("52004693", new Object[]{this, Integer.valueOf(index), view});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        com.lazada.msg.ui.view.guide.c step = getStep(index);
        if (step != null) {
            step.a(view);
        }
    }

    public final void bindStepViewByType(int stepType, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304909020")) {
            iSurgeon.surgeon$dispatch("-1304909020", new Object[]{this, Integer.valueOf(stepType), view});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        com.lazada.msg.ui.view.guide.c stepByType = getStepByType(stepType);
        if (stepByType != null) {
            stepByType.a(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(@Nullable ViewGroup.LayoutParams p) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1788461149") ? ((Boolean) iSurgeon.surgeon$dispatch("-1788461149", new Object[]{this, p})).booleanValue() : p instanceof LayoutParams;
    }

    public final void dismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027368876")) {
            iSurgeon.surgeon$dispatch("2027368876", new Object[]{this});
            return;
        }
        removeCallbacks(this.j);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1656380949")) {
                iSurgeon2.surgeon$dispatch("-1656380949", new Object[]{this});
                return;
            }
            boolean z = this.e >= getChildCount();
            Iterator<b> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().a(z);
            }
        }
    }

    public final int e(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928447234")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1928447234", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        return (mode == Integer.MIN_VALUE ? size >= i : mode == 0) ? i : size;
    }

    public final void f(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754829267")) {
            iSurgeon.surgeon$dispatch("754829267", new Object[]{this, view});
            return;
        }
        View viewFindViewById = view.findViewById(R.id.button1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.o);
        }
        View viewFindViewById2 = view.findViewById(R.id.button2);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this.p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:153:0x0301  */
    /* JADX WARN: Code duplicated, block: B:154:0x030e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0117 A[PHI: r0 r2 r3 r10
      0x0117: PHI (r0v14 int) = (r0v11 int), (r0v20 int), (r0v20 int), (r0v20 int), (r0v32 int), (r0v32 int), (r0v32 int) binds: [B:96:0x01e5, B:110:0x022a, B:111:0x022c, B:119:0x0253, B:43:0x00d8, B:44:0x00da, B:52:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r2v23 int) = (r2v21 int), (r2v26 int), (r2v26 int), (r2v26 int), (r2v47 int), (r2v47 int), (r2v47 int) binds: [B:96:0x01e5, B:110:0x022a, B:111:0x022c, B:119:0x0253, B:43:0x00d8, B:44:0x00da, B:52:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r3v16 int) = (r3v14 int), (r3v27 int), (r3v27 int), (r3v27 int), (r3v52 int), (r3v52 int), (r3v52 int) binds: [B:96:0x01e5, B:110:0x022a, B:111:0x022c, B:119:0x0253, B:43:0x00d8, B:44:0x00da, B:52:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r10v6 int) = (r10v4 int), (r10v9 int), (r10v9 int), (r10v9 int), (r10v15 int), (r10v15 int), (r10v15 int) binds: [B:96:0x01e5, B:110:0x022a, B:111:0x022c, B:119:0x0253, B:43:0x00d8, B:44:0x00da, B:52:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:77:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bf  */
    public final void g(View view) {
        int measuredWidth;
        int measuredWidth2;
        int measuredHeight;
        int i;
        int i2;
        int measuredHeight2;
        float fCenterY;
        f fVar;
        com.google.android.material.shape.a.C0032a c0032aF;
        float fCenterY2;
        f fVar2;
        int measuredWidth3;
        int measuredHeight3;
        int measuredWidth4;
        int i3;
        int measuredHeight4;
        int i4;
        float fCenterY3;
        f fVar3;
        float fCenterY4;
        f fVar4;
        int measuredWidth5;
        int i5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499011604")) {
            iSurgeon.surgeon$dispatch("1499011604", new Object[]{this, view});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        com.lazada.msg.ui.view.guide.c cVar = layoutParams2.i;
        if (cVar == null) {
            throw new IllegalArgumentException("step is null");
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean z = ViewCompat.e.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int i6 = width - paddingRight;
        int paddingBottom = height - getPaddingBottom();
        int layoutDirection = getLayoutDirection();
        int i7 = layoutParams2.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, layoutDirection);
        if (i7 == -1) {
            i7 = 17;
        }
        boolean z2 = view instanceof p;
        int i8 = z2 ? (int) this.g : 0;
        p pVar = z2 ? (p) view : null;
        com.google.android.material.shape.a shapeAppearanceModel = pVar != null ? pVar.getShapeAppearanceModel() : null;
        f fVar5 = this.i;
        float f = layoutParams2.j;
        int i9 = layoutParams2.c;
        int i10 = i8;
        boolean z3 = z;
        g gVar = this.h;
        Rect rect = cVar.h;
        if (i9 == 0) {
            if (z3) {
                int i11 = rect.right + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + i10;
                measuredWidth2 = i11;
                measuredWidth = view.getMeasuredWidth() + i11;
            } else {
                measuredWidth = (rect.left - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin) - i10;
                measuredWidth2 = measuredWidth - view.getMeasuredWidth();
            }
            int i12 = i7 & 112;
            if (i12 == 16) {
                measuredHeight = (((paddingBottom - paddingTop) - view.getMeasuredHeight()) / 2) + paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            } else if (i12 == 48 || i12 != 80) {
                int i13 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                i2 = paddingTop + i13;
                measuredHeight2 = view.getMeasuredHeight() + i2;
                if (shapeAppearanceModel != null && gVar != null) {
                    if (z3) {
                        if (f == Float.MIN_VALUE) {
                            fCenterY2 = rect.centerY() - ((i2 + measuredHeight2) / 2);
                        } else {
                            fCenterY2 = f;
                        }
                        fVar2 = shapeAppearanceModel.l;
                        i.e(fVar2, "shapeableModel.leftEdge");
                        if ((fVar2 instanceof h) || ((h) fVar2).b != fCenterY2) {
                            c0032aF = shapeAppearanceModel.f();
                            c0032aF.l = new h(gVar, fCenterY2);
                            c0032aF.i = fVar5;
                            c0032aF.j = fVar5;
                            c0032aF.k = fVar5;
                            measuredWidth3 = measuredWidth;
                            measuredHeight3 = i2;
                        }
                    } else {
                        if (f == Float.MIN_VALUE) {
                            fCenterY = ((i2 + measuredHeight2) / 2) - rect.centerY();
                        } else {
                            fCenterY = f;
                        }
                        fVar = shapeAppearanceModel.j;
                        i.e(fVar, "shapeableModel.rightEdge");
                        if ((fVar instanceof h) || ((h) fVar).b != fCenterY) {
                            c0032aF = shapeAppearanceModel.f();
                            c0032aF.l = fVar5;
                            c0032aF.i = fVar5;
                            c0032aF.j = new h(gVar, fCenterY);
                            c0032aF.k = fVar5;
                            measuredWidth3 = measuredWidth;
                            measuredHeight3 = i2;
                        }
                    }
                }
                measuredWidth3 = measuredWidth;
                measuredHeight3 = i2;
                c0032aF = null;
            } else {
                measuredHeight = paddingBottom - view.getMeasuredHeight();
                i = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            }
            i2 = measuredHeight - i;
            measuredHeight2 = view.getMeasuredHeight() + i2;
            if (shapeAppearanceModel != null) {
                if (z3) {
                    if (f == Float.MIN_VALUE) {
                        fCenterY2 = rect.centerY() - ((i2 + measuredHeight2) / 2);
                    } else {
                        fCenterY2 = f;
                    }
                    fVar2 = shapeAppearanceModel.l;
                    i.e(fVar2, "shapeableModel.leftEdge");
                    if (fVar2 instanceof h) {
                    }
                    c0032aF = shapeAppearanceModel.f();
                    c0032aF.l = new h(gVar, fCenterY2);
                    c0032aF.i = fVar5;
                    c0032aF.j = fVar5;
                    c0032aF.k = fVar5;
                    measuredWidth3 = measuredWidth;
                    measuredHeight3 = i2;
                } else {
                    if (f == Float.MIN_VALUE) {
                        fCenterY = ((i2 + measuredHeight2) / 2) - rect.centerY();
                    } else {
                        fCenterY = f;
                    }
                    fVar = shapeAppearanceModel.j;
                    i.e(fVar, "shapeableModel.rightEdge");
                    if (fVar instanceof h) {
                    }
                    c0032aF = shapeAppearanceModel.f();
                    c0032aF.l = fVar5;
                    c0032aF.i = fVar5;
                    c0032aF.j = new h(gVar, fCenterY);
                    c0032aF.k = fVar5;
                    measuredWidth3 = measuredWidth;
                    measuredHeight3 = i2;
                }
            }
            measuredWidth3 = measuredWidth;
            measuredHeight3 = i2;
            c0032aF = null;
        } else if (i9 == 1) {
            measuredHeight2 = (rect.top - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - i10;
            measuredHeight3 = measuredHeight2 - view.getMeasuredHeight();
            int i14 = absoluteGravity & 7;
            if (i14 == 1) {
                measuredWidth4 = (((i6 - paddingLeft) - view.getMeasuredWidth()) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                i3 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            } else if (i14 == 3 || i14 != 5) {
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                measuredWidth2 = paddingLeft + i15;
                measuredWidth3 = view.getMeasuredWidth() + measuredWidth2;
                if (shapeAppearanceModel != null || gVar == null) {
                    c0032aF = null;
                } else {
                    float fCenterX = f == Float.MIN_VALUE ? rect.centerX() - ((measuredWidth3 + measuredWidth2) / 2) : f;
                    f fVar6 = shapeAppearanceModel.k;
                    i.e(fVar6, "shapeableModel.bottomEdge");
                    if ((fVar6 instanceof h) && ((h) fVar6).b == fCenterX) {
                        c0032aF = null;
                    } else {
                        c0032aF = shapeAppearanceModel.f();
                        c0032aF.l = fVar5;
                        c0032aF.i = fVar5;
                        c0032aF.j = fVar5;
                        c0032aF.k = new h(gVar, fCenterX);
                    }
                }
            } else {
                measuredWidth4 = i6 - view.getMeasuredWidth();
                i3 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            }
            measuredWidth2 = measuredWidth4 - i3;
            measuredWidth3 = view.getMeasuredWidth() + measuredWidth2;
            if (shapeAppearanceModel != null) {
                c0032aF = null;
            } else {
                c0032aF = null;
            }
        } else if (i9 != 2) {
            measuredHeight3 = rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + i10;
            measuredHeight2 = view.getMeasuredHeight() + measuredHeight3;
            int i16 = absoluteGravity & 7;
            if (i16 == 1) {
                measuredWidth5 = (((i6 - paddingLeft) - view.getMeasuredWidth()) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                i5 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            } else if (i16 == 3 || i16 != 5) {
                int i17 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                measuredWidth2 = paddingLeft + i17;
                measuredWidth3 = view.getMeasuredWidth() + measuredWidth2;
                if (shapeAppearanceModel != null || gVar == null) {
                    c0032aF = null;
                } else {
                    float fCenterX2 = f == Float.MIN_VALUE ? ((measuredWidth3 + measuredWidth2) / 2) - rect.centerX() : f;
                    f fVar7 = shapeAppearanceModel.i;
                    i.e(fVar7, "shapeableModel.topEdge");
                    if ((fVar7 instanceof h) && ((h) fVar7).b == fCenterX2) {
                        c0032aF = null;
                    } else {
                        c0032aF = shapeAppearanceModel.f();
                        c0032aF.l = fVar5;
                        c0032aF.i = new h(gVar, fCenterX2);
                        c0032aF.j = fVar5;
                        c0032aF.k = fVar5;
                    }
                }
            } else {
                measuredWidth5 = i6 - view.getMeasuredWidth();
                i5 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
            }
            measuredWidth2 = measuredWidth5 - i5;
            measuredWidth3 = view.getMeasuredWidth() + measuredWidth2;
            if (shapeAppearanceModel != null) {
                c0032aF = null;
            } else {
                c0032aF = null;
            }
        } else {
            if (z3) {
                measuredWidth = (rect.left - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin) - i10;
                measuredWidth2 = measuredWidth - view.getMeasuredWidth();
            } else {
                int i18 = rect.right + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + i10;
                measuredWidth2 = i18;
                measuredWidth = view.getMeasuredWidth() + i18;
            }
            int i19 = i7 & 112;
            if (i19 == 16) {
                measuredHeight4 = (((paddingBottom - paddingTop) - view.getMeasuredHeight()) / 2) + paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                i4 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            } else if (i19 == 48 || i19 != 80) {
                int i20 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                i2 = paddingTop + i20;
                measuredHeight2 = view.getMeasuredHeight() + i2;
                if (shapeAppearanceModel != null && gVar != null) {
                    if (z3) {
                        if (f == Float.MIN_VALUE) {
                            fCenterY4 = ((i2 + measuredHeight2) / 2) - rect.centerY();
                        } else {
                            fCenterY4 = f;
                        }
                        fVar4 = shapeAppearanceModel.j;
                        i.e(fVar4, "shapeableModel.rightEdge");
                        if ((fVar4 instanceof h) || ((h) fVar4).b != fCenterY4) {
                            c0032aF = shapeAppearanceModel.f();
                            c0032aF.l = fVar5;
                            c0032aF.i = fVar5;
                            c0032aF.j = new h(gVar, fCenterY4);
                            c0032aF.k = fVar5;
                            measuredWidth3 = measuredWidth;
                            measuredHeight3 = i2;
                        }
                    } else {
                        if (f == Float.MIN_VALUE) {
                            fCenterY3 = rect.centerY() - ((i2 + measuredHeight2) / 2);
                        } else {
                            fCenterY3 = f;
                        }
                        fVar3 = shapeAppearanceModel.l;
                        i.e(fVar3, "shapeableModel.leftEdge");
                        if ((fVar3 instanceof h) || ((h) fVar3).b != fCenterY3) {
                            c0032aF = shapeAppearanceModel.f();
                            c0032aF.l = new h(gVar, fCenterY3);
                            c0032aF.i = fVar5;
                            c0032aF.j = fVar5;
                            c0032aF.k = fVar5;
                            measuredWidth3 = measuredWidth;
                            measuredHeight3 = i2;
                        }
                    }
                }
                measuredWidth3 = measuredWidth;
                measuredHeight3 = i2;
                c0032aF = null;
            } else {
                measuredHeight4 = paddingBottom - view.getMeasuredHeight();
                i4 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
            }
            i2 = measuredHeight4 - i4;
            measuredHeight2 = view.getMeasuredHeight() + i2;
            if (shapeAppearanceModel != null) {
                if (z3) {
                    if (f == Float.MIN_VALUE) {
                        fCenterY4 = ((i2 + measuredHeight2) / 2) - rect.centerY();
                    } else {
                        fCenterY4 = f;
                    }
                    fVar4 = shapeAppearanceModel.j;
                    i.e(fVar4, "shapeableModel.rightEdge");
                    if (fVar4 instanceof h) {
                    }
                    c0032aF = shapeAppearanceModel.f();
                    c0032aF.l = fVar5;
                    c0032aF.i = fVar5;
                    c0032aF.j = new h(gVar, fCenterY4);
                    c0032aF.k = fVar5;
                    measuredWidth3 = measuredWidth;
                    measuredHeight3 = i2;
                } else {
                    if (f == Float.MIN_VALUE) {
                        fCenterY3 = rect.centerY() - ((i2 + measuredHeight2) / 2);
                    } else {
                        fCenterY3 = f;
                    }
                    fVar3 = shapeAppearanceModel.l;
                    i.e(fVar3, "shapeableModel.leftEdge");
                    if (fVar3 instanceof h) {
                    }
                    c0032aF = shapeAppearanceModel.f();
                    c0032aF.l = new h(gVar, fCenterY3);
                    c0032aF.i = fVar5;
                    c0032aF.j = fVar5;
                    c0032aF.k = fVar5;
                    measuredWidth3 = measuredWidth;
                    measuredHeight3 = i2;
                }
            }
            measuredWidth3 = measuredWidth;
            measuredHeight3 = i2;
            c0032aF = null;
        }
        if (pVar != null && c0032aF != null) {
            pVar.setShapeAppearanceModel(c0032aF.a());
        }
        view.layout(measuredWidth2, measuredHeight3, measuredWidth3, measuredHeight2);
    }

    public final int getGuideLastVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1571870419") ? ((Integer) iSurgeon.surgeon$dispatch("-1571870419", new Object[]{this})).intValue() : this.l;
    }

    public final int getGuideLocalVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "440754132") ? ((Integer) iSurgeon.surgeon$dispatch("440754132", new Object[]{this})).intValue() : this.k;
    }

    @Nullable
    public final com.lazada.msg.ui.view.guide.c getStep(int index) {
        View childAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740039548")) {
            return (com.lazada.msg.ui.view.guide.c) iSurgeon.surgeon$dispatch("1740039548", new Object[]{this, Integer.valueOf(index)});
        }
        if (index < 0 || index >= getChildCount() || (childAt = getChildAt(index)) == null) {
            return null;
        }
        return getStep(childAt);
    }

    @Nullable
    public final com.lazada.msg.ui.view.guide.c getStepByType(int stepType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484770739")) {
            return (com.lazada.msg.ui.view.guide.c) iSurgeon.surgeon$dispatch("-484770739", new Object[]{this, Integer.valueOf(stepType)});
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
            i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (layoutParams2.b == stepType) {
                return layoutParams2.i;
            }
        }
        return null;
    }

    public final void h(int i, int i2, View view) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37591610")) {
            iSurgeon.surgeon$dispatch("-37591610", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        com.lazada.msg.ui.view.guide.c cVar = layoutParams2.i;
        if (cVar == null) {
            throw new IllegalArgumentException("step is null");
        }
        int i7 = view instanceof p ? (int) this.g : 0;
        int i8 = layoutParams2.c;
        Rect rect = cVar.h;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        i5 = rect.bottom;
                    }
                    view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i, 1073741824), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) layoutParams2).width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams2).height));
                }
                i3 = rect.right;
                i4 = 0;
                view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i, 1073741824), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) layoutParams2).width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams2).height));
            }
            i5 = i2 - rect.top;
            i4 = i5 + i7;
            view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i, 1073741824), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) layoutParams2).width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams2).height));
        }
        i3 = i - rect.left;
        i6 = i3 + i7;
        i4 = 0;
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i, 1073741824), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) layoutParams2).width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams2).height));
    }

    public final void i(com.lazada.msg.ui.view.guide.c cVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716879806")) {
            iSurgeon.surgeon$dispatch("-1716879806", new Object[]{this, cVar, Boolean.valueOf(z)});
            return;
        }
        int iIndexOfChild = indexOfChild(cVar.a);
        if (iIndexOfChild < 0 || this.e != iIndexOfChild) {
            return;
        }
        if (cVar.c() || z) {
            boolean zIsLayoutRequested = isLayoutRequested();
            View view = cVar.a;
            if (zIsLayoutRequested || !isLaidOut()) {
                view.forceLayout();
                return;
            }
            h(getWidth(), getHeight(), view);
            g(view);
            invalidate();
        }
    }

    public final void j() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702832933")) {
            iSurgeon.surgeon$dispatch("702832933", new Object[]{this});
            return;
        }
        Context context = getContext();
        i.e(context, "context");
        while (!(context instanceof ComponentActivity)) {
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            if (context == null) {
                context = null;
                break;
            }
        }
        ComponentActivity componentActivity = (ComponentActivity) context;
        if (componentActivity == null || (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        d dVar = this.n;
        i.f(dVar, "onBackPressedCallback");
        onBackPressedDispatcher.b(dVar);
    }

    public final void k(com.lazada.msg.ui.view.guide.c cVar, com.lazada.msg.ui.view.guide.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1366212338")) {
            iSurgeon.surgeon$dispatch("-1366212338", new Object[]{this, cVar, cVar2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1378773080")) {
            iSurgeon2.surgeon$dispatch("-1378773080", new Object[]{this, cVar, cVar2});
        } else {
            Iterator<b> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().b(cVar, cVar2);
            }
        }
        if (isLayoutRequested()) {
            if (cVar != null) {
                cVar.a.requestLayout();
            }
            if (cVar2 != null) {
                cVar2.a.requestLayout();
                return;
            }
            return;
        }
        if (!isLaidOut()) {
            if (cVar != null) {
                cVar.a.requestLayout();
            }
            if (cVar2 != null) {
                cVar2.a.requestLayout();
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1724545815")) {
            iSurgeon3.surgeon$dispatch("1724545815", new Object[]{this, cVar});
        } else if (cVar != null) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            View view = cVar.a;
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            view.layout(0, 0, 0, 0);
            invalidate();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1125064466")) {
            iSurgeon4.surgeon$dispatch("1125064466", new Object[]{this, cVar2});
        } else if (cVar2 == null) {
            invalidate();
        } else {
            i(cVar2, true);
        }
    }

    public final void nextStep() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744633899")) {
            iSurgeon.surgeon$dispatch("-744633899", new Object[]{this});
            return;
        }
        if (this.e >= getChildCount()) {
            return;
        }
        com.lazada.msg.ui.view.guide.c step = getStep(this.e);
        int i = this.e + 1;
        this.e = i;
        com.lazada.msg.ui.view.guide.c step2 = i < getChildCount() ? getStep(this.e) : null;
        k(step, step2);
        if (step2 == null && this.f) {
            dismiss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724225786")) {
            iSurgeon.surgeon$dispatch("-724225786", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.mBackMode != 0) {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1105830231")) {
            iSurgeon.surgeon$dispatch("-1105830231", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        this.n.b();
        removeCallbacks(this.j);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615279404")) {
            iSurgeon.surgeon$dispatch("-1615279404", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "7461585")) {
            iSurgeon2.surgeon$dispatch("7461585", new Object[]{this});
        } else {
            Drawable drawable = this.a;
            if (this.b && drawable != null) {
                drawable.setBounds(0, 0, getWidth(), getHeight());
                this.b = false;
            }
        }
        int iSaveLayer = canvas.saveLayer(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), null);
        super.onDraw(canvas);
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        com.lazada.msg.ui.view.guide.c step = getStep(this.e);
        if (step != null) {
            canvas.drawPath(step.c, this.c);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273382807")) {
            iSurgeon.surgeon$dispatch("-1273382807", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(l), Integer.valueOf(t), Integer.valueOf(r), Integer.valueOf(b2)});
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (i == this.e) {
                i.e(childAt, "child");
                g(childAt);
            } else {
                childAt.layout(0, 0, 0, 0);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591863287")) {
            iSurgeon.surgeon$dispatch("1591863287", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        int iE = e(getSuggestedMinimumWidth(), widthMeasureSpec);
        int iE2 = e(getSuggestedMinimumHeight(), heightMeasureSpec);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (i == this.e) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
                com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
                if (cVar != null) {
                    cVar.b();
                }
                h(iE, iE2, childAt);
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
        }
        setMeasuredDimension(iE, iE2);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464405278")) {
            iSurgeon.surgeon$dispatch("-1464405278", new Object[]{this, Integer.valueOf(w), Integer.valueOf(h), Integer.valueOf(oldw), Integer.valueOf(oldh)});
        } else {
            super.onSizeChanged(w, h, oldw, oldh);
            this.b = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357388653")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1357388653", new Object[]{this, event})).booleanValue();
        }
        return true;
    }

    @Override // com.lazada.msg.ui.view.guide.c.a
    public void postReLayoutStep(@NotNull com.lazada.msg.ui.view.guide.c step) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658936594")) {
            iSurgeon.surgeon$dispatch("658936594", new Object[]{this, step});
        } else {
            i.f(step, "step");
            post(new a(this, step, i));
        }
    }

    public final void preStep() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654087687")) {
            iSurgeon.surgeon$dispatch("654087687", new Object[]{this});
            return;
        }
        int i = this.e;
        if (i <= 0) {
            return;
        }
        com.lazada.msg.ui.view.guide.c step = getStep(i);
        int i2 = this.e - 1;
        this.e = i2;
        k(step, i2 >= 0 ? getStep(i2) : null);
    }

    @Override // com.lazada.msg.ui.view.guide.c.a
    public void reLayoutStep(@NotNull com.lazada.msg.ui.view.guide.c step) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1856500014")) {
            iSurgeon.surgeon$dispatch("-1856500014", new Object[]{this, step});
        } else {
            i.f(step, "step");
            i(step, false);
        }
    }

    public final void removeAllOnStepChangedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515702508")) {
            iSurgeon.surgeon$dispatch("-515702508", new Object[]{this});
        } else {
            this.d.clear();
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258382188")) {
            iSurgeon.surgeon$dispatch("-258382188", new Object[]{this});
            return;
        }
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt = getChildAt(childCount);
            ViewGroup.LayoutParams layoutParams = childAt != null ? childAt.getLayoutParams() : null;
            i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
            com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
            if (cVar != null) {
                cVar.d();
            }
        }
        super.removeAllViewsInLayout();
    }

    public final void removeOnStepChangedListener(@NotNull b listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "88745477")) {
            iSurgeon.surgeon$dispatch("88745477", new Object[]{this, listener});
        } else {
            i.f(listener, "listener");
            this.d.remove(listener);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907373049")) {
            iSurgeon.surgeon$dispatch("-907373049", new Object[]{this, view});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
        com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
        if (cVar != null) {
            cVar.d();
        }
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811933643")) {
            iSurgeon.surgeon$dispatch("811933643", new Object[]{this, Integer.valueOf(index)});
            return;
        }
        View childAt = getChildAt(index);
        ViewGroup.LayoutParams layoutParams = childAt != null ? childAt.getLayoutParams() : null;
        i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
        com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
        if (cVar != null) {
            cVar.d();
        }
        super.removeViewAt(index);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831059562")) {
            iSurgeon.surgeon$dispatch("-1831059562", new Object[]{this, view});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
        com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
        if (cVar != null) {
            cVar.d();
        }
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2120780596")) {
            iSurgeon.surgeon$dispatch("-2120780596", new Object[]{this, Integer.valueOf(start), Integer.valueOf(count)});
            return;
        }
        int i = start + count;
        for (int i2 = start; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            ViewGroup.LayoutParams layoutParams = childAt != null ? childAt.getLayoutParams() : null;
            i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
            com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
            if (cVar != null) {
                cVar.d();
            }
        }
        super.removeViews(start, count);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933200989")) {
            iSurgeon.surgeon$dispatch("1933200989", new Object[]{this, Integer.valueOf(start), Integer.valueOf(count)});
            return;
        }
        int i = start + count;
        for (int i2 = start; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            ViewGroup.LayoutParams layoutParams = childAt != null ? childAt.getLayoutParams() : null;
            i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.view.guide.GuideLayout.LayoutParams");
            com.lazada.msg.ui.view.guide.c cVar = ((LayoutParams) layoutParams).i;
            if (cVar != null) {
                cVar.d();
            }
        }
        super.removeViewsInLayout(start, count);
    }

    public final void setAutoDismiss(boolean autoDismiss) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611088281")) {
            iSurgeon.surgeon$dispatch("1611088281", new Object[]{this, Boolean.valueOf(autoDismiss)});
        } else {
            this.f = autoDismiss;
        }
    }

    public final void setBackMode(int backMode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565048455")) {
            iSurgeon.surgeon$dispatch("-1565048455", new Object[]{this, Integer.valueOf(backMode)});
            return;
        }
        if (this.mBackMode == backMode) {
            return;
        }
        d dVar = this.n;
        if (backMode == 0) {
            dVar.c(false);
            dVar.b();
        } else {
            dVar.c(true);
            if (isAttachedToWindow()) {
                j();
            }
        }
        this.mBackMode = backMode;
    }

    @Override // android.view.View
    @Deprecated(message = "Deprecated in Java")
    public void setBackgroundDrawable(@Nullable Drawable background) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338324692")) {
            iSurgeon.surgeon$dispatch("-338324692", new Object[]{this, background});
            return;
        }
        if (i.a(background, this.a)) {
            return;
        }
        Drawable drawable = this.a;
        if (drawable != null) {
            if (isAttachedToWindow()) {
                drawable.setVisible(false, false);
            }
            drawable.setCallback(null);
            unscheduleDrawable(drawable);
        }
        if (background != null) {
            p1.a.c(background, getLayoutDirection());
            this.a = background;
            if (background.isStateful()) {
                background.setState(getDrawableState());
            }
            if (isAttachedToWindow()) {
                background.setVisible(getWindowVisibility() == 0 && isShown(), false);
            }
            background.setCallback(this);
        } else {
            this.a = null;
        }
        this.b = true;
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList tint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1223404405")) {
            throw new UnsupportedOperationException("setBackgroundTintList is not supported");
        }
        iSurgeon.surgeon$dispatch("-1223404405", new Object[]{this, tint});
    }

    public final void setGuideVersions(int localGuideVersion, int lastGuideVersion) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560696929")) {
            iSurgeon.surgeon$dispatch("-1560696929", new Object[]{this, Integer.valueOf(localGuideVersion), Integer.valueOf(lastGuideVersion)});
        } else {
            this.k = localGuideVersion;
            this.l = lastGuideVersion;
        }
    }

    public final void setStepChecker(@Nullable c stepChecker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "825359401")) {
            iSurgeon.surgeon$dispatch("825359401", new Object[]{this, stepChecker});
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678492961")) {
            iSurgeon.surgeon$dispatch("1678492961", new Object[]{this, Integer.valueOf(visibility)});
            return;
        }
        super.setVisibility(visibility);
        if (visibility != 0) {
            removeCallbacks(this.j);
        }
    }

    @JvmOverloads
    public final void showWithStartDelay() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671040176")) {
            iSurgeon.surgeon$dispatch("-671040176", new Object[]{this});
        } else {
            showWithStartDelay$default(this, 0L, 1, null);
        }
    }

    @JvmOverloads
    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322044652")) {
            iSurgeon.surgeon$dispatch("-322044652", new Object[]{this});
        } else {
            start$default(this, 0, 1, null);
        }
    }

    public final void unbindStepView(int index, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008654244")) {
            iSurgeon.surgeon$dispatch("-2008654244", new Object[]{this, Integer.valueOf(index), view});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        com.lazada.msg.ui.view.guide.c step = getStep(index);
        if (step != null) {
            step.e(view);
        }
    }

    public final void unbindStepViewByType(int stepType, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953751275")) {
            iSurgeon.surgeon$dispatch("1953751275", new Object[]{this, Integer.valueOf(stepType), view});
            return;
        }
        i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        com.lazada.msg.ui.view.guide.c stepByType = getStepByType(stepType);
        if (stepByType != null) {
            stepByType.e(view);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        i.f(context, "context");
    }

    @Override // android.view.ViewGroup
    @NotNull
    public LayoutParams generateLayoutParams(@Nullable AttributeSet attrs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314558838")) {
            return (LayoutParams) iSurgeon.surgeon$dispatch("-1314558838", new Object[]{this, attrs});
        }
        Context context = getContext();
        i.e(context, "context");
        return new LayoutParams(context, attrs);
    }

    @JvmOverloads
    public final void showWithStartDelay(long delay) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672621428")) {
            iSurgeon.surgeon$dispatch("672621428", new Object[]{this, Long.valueOf(delay)});
            return;
        }
        com.lazada.msg.ui.view.guide.b bVar = this.j;
        removeCallbacks(bVar);
        postDelayed(bVar, delay);
    }

    @JvmOverloads
    public final void start(int index) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393420177")) {
            iSurgeon.surgeon$dispatch("-1393420177", new Object[]{this, Integer.valueOf(index)});
            return;
        }
        int i = this.e;
        com.lazada.msg.ui.view.guide.c step = (i < 0 || i == index) ? null : getStep(i);
        this.e = index;
        k(step, index < getChildCount() ? getStep(this.e) : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        i.f(context, "context");
    }

    @Override // android.view.ViewGroup
    @NotNull
    public ViewGroup.LayoutParams generateLayoutParams(@Nullable ViewGroup.LayoutParams lp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478782459")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1478782459", new Object[]{this, lp});
        }
        if (lp == null) {
            Context context = getContext();
            i.e(context, "context");
            return new LayoutParams(context, null);
        }
        if (lp instanceof LayoutParams) {
            LayoutParams layoutParams = (LayoutParams) lp;
            LayoutParams layoutParams2 = new LayoutParams(layoutParams);
            layoutParams2.a = -1;
            layoutParams2.c = 3;
            layoutParams2.j = Float.MIN_VALUE;
            layoutParams2.a = layoutParams.a;
            layoutParams2.c = layoutParams.c;
            layoutParams2.d = layoutParams.d;
            layoutParams2.e = layoutParams.e;
            layoutParams2.f = layoutParams.f;
            layoutParams2.g = layoutParams.g;
            layoutParams2.h = layoutParams.h;
            layoutParams2.j = layoutParams.j;
            return layoutParams2;
        }
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams3 = new LayoutParams((ViewGroup.MarginLayoutParams) lp);
            layoutParams3.a = -1;
            layoutParams3.c = 3;
            layoutParams3.j = Float.MIN_VALUE;
            return layoutParams3;
        }
        LayoutParams layoutParams4 = new LayoutParams(lp);
        layoutParams4.a = -1;
        layoutParams4.c = 3;
        layoutParams4.j = Float.MIN_VALUE;
        return layoutParams4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.c = paint;
        this.d = new ArrayList<>();
        this.f = true;
        this.i = new f();
        this.j = new com.lazada.msg.ui.view.guide.b(this, 0);
        this.n = new d();
        this.o = new t(this, 2);
        this.p = new com.aliexpress.android.tracking.ui.dialog.a(this, 2);
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.z1, i, i2);
        i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        this.e = Math.max(0, typedArrayObtainStyledAttributes.getInteger(4, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            start$default(this, 0, 1, null);
        }
        this.f = typedArrayObtainStyledAttributes.getBoolean(1, this.f);
        int i3 = typedArrayObtainStyledAttributes.getInt(2, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, BitmapDescriptorFactory.HUE_RED);
        this.g = dimension;
        float fSqrt = dimension <= BitmapDescriptorFactory.HUE_RED ? BitmapDescriptorFactory.HUE_RED : (float) (((double) dimension) / (Math.sqrt(2.0d) - ((double) 1)));
        this.h = fSqrt != BitmapDescriptorFactory.HUE_RED ? new g(fSqrt) : null;
        setBackMode(i3);
        typedArrayObtainStyledAttributes.recycle();
        setSystemUiVisibility(1280);
        setClipChildren(false);
    }

    @Nullable
    public final com.lazada.msg.ui.view.guide.c getStep(@NotNull View child) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191484789")) {
            return (com.lazada.msg.ui.view.guide.c) iSurgeon.surgeon$dispatch("-191484789", new Object[]{this, child});
        }
        i.f(child, "child");
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? (LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            return layoutParams2.i;
        }
        return null;
    }
}
