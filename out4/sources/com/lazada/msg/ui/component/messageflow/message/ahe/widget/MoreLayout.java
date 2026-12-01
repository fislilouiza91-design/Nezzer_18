package com.lazada.msg.ui.component.messageflow.message.ahe.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.lazada.msg.ui.view.FadingEdgeHelper;
import com.taobao.accs.common.Constants;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\b\u0016\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u0084\u0001\u0085\u0001\u0086\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00112\b\b\u0001\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J#\u0010\u0017\u001a\u00020\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u000b2\b\b\u0001\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u00020\u00112\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u0013J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u0013J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0013J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u0013J\u0017\u0010'\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u0013J/\u0010*\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010-J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u0013J\u0017\u00108\u001a\u00020\u00112\u0006\u00107\u001a\u000201H\u0016¢\u0006\u0004\b8\u00104J\u000f\u00109\u001a\u000201H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00112\u0006\u0010;\u001a\u000201H\u0016¢\u0006\u0004\b<\u00104J\u000f\u0010=\u001a\u000201H\u0016¢\u0006\u0004\b=\u0010:J\u000f\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b>\u0010-J\u000f\u0010?\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010-J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020@H\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020@H\u0016¢\u0006\u0004\bD\u0010BJ\u000f\u0010E\u001a\u00020@H\u0016¢\u0006\u0004\bE\u0010BJ\u000f\u0010F\u001a\u000201H\u0016¢\u0006\u0004\bF\u0010:J\u000f\u0010G\u001a\u00020\u000bH\u0016¢\u0006\u0004\bG\u0010-J\u000f\u0010H\u001a\u00020\u000bH\u0016¢\u0006\u0004\bH\u0010-J\u000f\u0010I\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010-J\u000f\u0010J\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010-J\u0015\u0010M\u001a\u00020\u00112\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\u001f\u0010M\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010O\u001a\u00020\u000b¢\u0006\u0004\bM\u0010PJ!\u0010M\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bM\u0010SJ)\u0010M\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010O\u001a\u00020\u000b2\b\u0010R\u001a\u0004\u0018\u00010Q¢\u0006\u0004\bM\u0010TJ\u000f\u0010V\u001a\u00020UH\u0014¢\u0006\u0004\bV\u0010WJ\u0019\u0010X\u001a\u00020U2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u0002012\b\u0010Z\u001a\u0004\u0018\u00010QH\u0014¢\u0006\u0004\b[\u0010\\J\u0019\u0010X\u001a\u00020U2\b\u0010]\u001a\u0004\u0018\u00010QH\u0014¢\u0006\u0004\bX\u0010^J\u001f\u0010a\u001a\u00020\u00112\u0006\u0010_\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\u000bH\u0014¢\u0006\u0004\ba\u0010\u0018J7\u0010e\u001a\u00020\u00112\u0006\u0010b\u001a\u0002012\u0006\u0010c\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010d\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0014¢\u0006\u0004\be\u0010fJ'\u0010k\u001a\u0002012\u0006\u0010h\u001a\u00020g2\u0006\u0010L\u001a\u00020K2\u0006\u0010j\u001a\u00020iH\u0014¢\u0006\u0004\bk\u0010lJ)\u0010m\u001a\u0002012\u0006\u0010h\u001a\u00020g2\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bm\u0010lR\u001c\u0010r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bn\u0010o\u0012\u0004\bp\u0010qR$\u0010v\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010-\"\u0004\bu\u0010\u0013R$\u0010z\u001a\u0002012\u0006\u0010w\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010:\"\u0004\by\u00104R$\u0010~\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b|\u0010-\"\u0004\b}\u0010\u0013R'\u0010\u0082\u0001\u001a\u0002012\u0006\u0010\u007f\u001a\u0002018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010:\"\u0005\b\u0081\u0001\u00104¨\u0006\u0087\u0001"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout;", "Landroid/view/ViewGroup;", "", "Lcom/lazada/msg/ui/view/FadingEdgeHelper$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "alpha", "Lkotlin/l;", "setFadingStartAlpha", "(I)V", "setFadingEndAlpha", Constants.KEY_START, "end", "setFadingAlpha", "(II)V", "", "alphas", "", "positions", "setFadingAlphas", "([I[F)V", "gravity", "setFadingEdgeGravity", "padding", "setFadingPaddingStart", "setFadingPaddingTop", "setFadingPaddingEnd", "setFadingPaddingBottom", "setFadingPaddingHorizontal", "setFadingPaddingVertical", ProtocolConst.VAL_CORNER_TYPE_TOP, ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "setFadingPadding", "(IIII)V", "getFadingPaddingStart", "()I", "getFadingPaddingTop", "getFadingPaddingEnd", "getFadingPaddingBottom", "", "alwaysFading", "setAlwaysFading", "(Z)V", "length", "setFadingEdgeLength", "verticalFadingEdgeEnabled", "setVerticalFadingEdgeEnabled", "isVerticalFadingEdgeEnabled", "()Z", "horizontalFadingEdgeEnabled", "setHorizontalFadingEdgeEnabled", "isHorizontalFadingEdgeEnabled", "getVerticalFadingEdgeLength", "getHorizontalFadingEdgeLength", "", "getTopFadingEdgeStrength", "()F", "getBottomFadingEdgeStrength", "getLeftFadingEdgeStrength", "getRightFadingEdgeStrength", "isPaddingOffsetRequired", "getLeftPaddingOffset", "getTopPaddingOffset", "getRightPaddingOffset", "getBottomPaddingOffset", "Landroid/view/View;", "child", "addView", "(Landroid/view/View;)V", "index", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout$LayoutParams;", "generateDefaultLayoutParams", "()Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout$LayoutParams;", "generateLayoutParams", "(Landroid/util/AttributeSet;)Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout$LayoutParams;", "p", "checkLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)Z", "lp", "(Landroid/view/ViewGroup$LayoutParams;)Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout$LayoutParams;", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "changed", "left", "right", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "", "drawingTime", "drawChild", "(Landroid/graphics/Canvas;Landroid/view/View;J)Z", "onSuperDraw", "c", "I", "getMMoreVisibility$annotations", "()V", "mMoreVisibility", AKPopConfig.TAK_ABILITY_SHOW_POP_MAX_HEIGHT, "getContentMaxHeight", "setContentMaxHeight", "contentMaxHeight", "stack", "getStackChild", "setStackChild", "stackChild", RemoteMessageConst.Notification.VISIBILITY, "getMoreVisibility", "setMoreVisibility", "moreVisibility", "resize", "getResizeContentToMaxHeight", "setResizeContentToMaxHeight", "resizeContentToMaxHeight", "Companion", "a", "LayoutParams", "VisibilityMode", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreLayout.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,574:1\n59#2,2:575\n1#3:577\n*S KotlinDebug\n*F\n+ 1 MoreLayout.kt\ncom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout\n*L\n72#1:575,2\n*E\n"})
public class MoreLayout extends ViewGroup implements FadingEdgeHelper.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int VISIBILITY_AUTO = 0;
    public static final int VISIBILITY_GONE = 2;
    public static final int VISIBILITY_VISIBLE = 1;
    public int a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int mMoreVisibility;
    public boolean d;

    @Nullable
    public final FadingEdgeHelper e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout$LayoutParams;", "Landroid/view/ViewGroup$MarginLayoutParams;", "Landroid/content/Context;", "c", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "c");
            this.a = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.z2);
            i.e(typedArrayObtainStyledAttributes, "c.obtainStyledAttributes…leable.MoreLayout_Layout)");
            this.a = typedArrayObtainStyledAttributes.getInt(0, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-992680274") ? ((Integer) iSurgeon.surgeon$dispatch("-992680274", new Object[]{this})).intValue() : this.a;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/lazada/msg/ui/component/messageflow/message/ahe/widget/MoreLayout$VisibilityMode;", "", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface VisibilityMode {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoreLayout(@NotNull Context context) {
        this(context, null);
        i.f(context, "context");
    }

    private static /* synthetic */ void getMMoreVisibility$annotations() {
    }

    @Override // android.view.ViewGroup
    public final void addView(@NotNull View child) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-803002833")) {
            iSurgeon.surgeon$dispatch("-803002833", new Object[]{this, child});
            return;
        }
        i.f(child, "child");
        if (getChildCount() > 1) {
            throw new IllegalStateException("MoreLayout can host only two direct child");
        }
        super.addView(child);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(@Nullable ViewGroup.LayoutParams p) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1536348496") ? ((Boolean) iSurgeon.surgeon$dispatch("1536348496", new Object[]{this, p})).booleanValue() : p instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@NotNull Canvas canvas, @NotNull View child, long drawingTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1671881866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1671881866", new Object[]{this, canvas, child, Long.valueOf(drawingTime)})).booleanValue();
        }
        i.f(canvas, "canvas");
        i.f(child, "child");
        if (!child.equals(getChildAt(0))) {
            return super.drawChild(canvas, child, drawingTime);
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        return fadingEdgeHelper == null ? super.drawChild(canvas, child, drawingTime) : fadingEdgeHelper.b(canvas, child, drawingTime);
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public float getBottomFadingEdgeStrength() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "81290849")) {
            return ((Float) iSurgeon.surgeon$dispatch("81290849", new Object[]{this})).floatValue();
        }
        if (getChildCount() <= 1) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        View childAt = getChildAt(1);
        if (childAt.getVisibility() == 8 || childAt.getHeight() <= 0 || childAt.getWidth() <= 0) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        return 1.0f;
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public int getBottomPaddingOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "771753649") ? ((Integer) iSurgeon.surgeon$dispatch("771753649", new Object[]{this})).intValue() : getPaddingBottom();
    }

    public final int getContentMaxHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1493654708") ? ((Integer) iSurgeon.surgeon$dispatch("1493654708", new Object[]{this})).intValue() : this.a;
    }

    public int getFadingPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526491097")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1526491097", new Object[]{this})).intValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.c();
        }
        return 0;
    }

    public int getFadingPaddingEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26650077")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-26650077", new Object[]{this})).intValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.d();
        }
        return 0;
    }

    public int getFadingPaddingStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196667460")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-196667460", new Object[]{this})).intValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.e();
        }
        return 0;
    }

    public int getFadingPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404068201")) {
            return ((Integer) iSurgeon.surgeon$dispatch("404068201", new Object[]{this})).intValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.f();
        }
        return 0;
    }

    @Override // android.view.View
    public int getHorizontalFadingEdgeLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1803055942")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1803055942", new Object[]{this})).intValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.g();
        }
        return 0;
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public float getLeftFadingEdgeStrength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1709524603") ? ((Float) iSurgeon.surgeon$dispatch("-1709524603", new Object[]{this})).floatValue() : super.getLeftFadingEdgeStrength();
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public int getLeftPaddingOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-413709043") ? ((Integer) iSurgeon.surgeon$dispatch("-413709043", new Object[]{this})).intValue() : -getPaddingLeft();
    }

    public final int getMoreVisibility() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323895041") ? ((Integer) iSurgeon.surgeon$dispatch("-1323895041", new Object[]{this})).intValue() : this.mMoreVisibility;
    }

    public final boolean getResizeContentToMaxHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "910510668") ? ((Boolean) iSurgeon.surgeon$dispatch("910510668", new Object[]{this})).booleanValue() : this.d;
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public float getRightFadingEdgeStrength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1954711596") ? ((Float) iSurgeon.surgeon$dispatch("-1954711596", new Object[]{this})).floatValue() : super.getRightFadingEdgeStrength();
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public int getRightPaddingOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "329029982") ? ((Integer) iSurgeon.surgeon$dispatch("329029982", new Object[]{this})).intValue() : getPaddingRight();
    }

    public final boolean getStackChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1563776963") ? ((Boolean) iSurgeon.surgeon$dispatch("1563776963", new Object[]{this})).booleanValue() : this.b;
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public float getTopFadingEdgeStrength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248471877") ? ((Float) iSurgeon.surgeon$dispatch("-248471877", new Object[]{this})).floatValue() : super.getTopFadingEdgeStrength();
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public int getTopPaddingOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-513245673") ? ((Integer) iSurgeon.surgeon$dispatch("-513245673", new Object[]{this})).intValue() : -getPaddingTop();
    }

    @Override // android.view.View
    public int getVerticalFadingEdgeLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341498828")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1341498828", new Object[]{this})).intValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.h();
        }
        return 0;
    }

    @Override // android.view.View
    public boolean isHorizontalFadingEdgeEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705526480")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1705526480", new Object[]{this})).booleanValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.j();
        }
        return false;
    }

    @Override // android.view.View, com.lazada.msg.ui.view.FadingEdgeHelper.a
    public boolean isPaddingOffsetRequired() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "703842068") ? ((Boolean) iSurgeon.surgeon$dispatch("703842068", new Object[]{this})).booleanValue() : true ^ getClipToPadding();
    }

    @Override // android.view.View
    public boolean isVerticalFadingEdgeEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730667682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("730667682", new Object[]{this})).booleanValue();
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            return fadingEdgeHelper.l();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int i;
        int i2;
        int i3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274813924")) {
            iSurgeon.surgeon$dispatch("-274813924", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (right - left) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (bottom - top) - getPaddingBottom();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getVisibility() == 8 || (measuredWidth <= 0 && measuredHeight <= 0)) {
                childAt.layout(0, 0, 0, 0);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                i.d(layoutParams, "null cannot be cast to non-null type com.lazada.msg.ui.component.messageflow.message.ahe.widget.MoreLayout.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                int iA = layoutParams2.a();
                if (iA == -1) {
                    iA = 8388611;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(iA, getLayoutDirection()) & 7;
                if (absoluteGravity == 1) {
                    i = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                } else if (absoluteGravity == 3 || absoluteGravity != 5) {
                    int i5 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                    i3 = i5 + paddingLeft;
                    if (this.b || i4 != 1) {
                        int i6 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        int i7 = measuredHeight + i6;
                        childAt.layout(i3, i6, measuredWidth + i3, i7);
                        paddingTop = i7 + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    } else {
                        int i8 = paddingBottom - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        childAt.layout(i3, i8 - measuredHeight, measuredWidth + i3, i8);
                    }
                } else {
                    i = paddingRight - measuredWidth;
                    i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                }
                i3 = i - i2;
                if (this.b) {
                    int i9 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                    int i10 = measuredHeight + i9;
                    childAt.layout(i3, i9, measuredWidth + i3, i10);
                    paddingTop = i10 + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                } else {
                    int i11 = paddingTop + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                    int i12 = measuredHeight + i11;
                    childAt.layout(i3, i11, measuredWidth + i3, i12);
                    paddingTop = i12 + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00de  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d4  */
    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMax;
        int iMin;
        int measuredWidth;
        int iMin2;
        boolean z;
        boolean z2;
        int i;
        int iMax2;
        View childAt;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View childAt2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int measuredHeight;
        int i2;
        boolean z3;
        View childAt3;
        int measuredHeight2;
        boolean z4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1785080938")) {
            iSurgeon.surgeon$dispatch("1785080938", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i3 = this.a;
        if (i3 < 0) {
            int mode = View.MeasureSpec.getMode(heightMeasureSpec);
            int size = View.MeasureSpec.getSize(heightMeasureSpec);
            if (mode != Integer.MIN_VALUE) {
                iMin = mode != 1073741824 ? NetworkUtil.UNAVAILABLE : size;
            } else {
                iMax = Math.max(Math.max(size, getSuggestedMinimumHeight()), paddingTop + paddingBottom);
            }
            if (childCount > 0) {
                childAt3 = getChildAt(0);
                if (childAt3.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt3.getLayoutParams();
                    i.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                    childAt3.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, marginLayoutParams3.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin, 0));
                    measuredWidth = childAt3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin + paddingLeft + paddingRight;
                    measuredHeight2 = childAt3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + paddingTop + paddingBottom;
                    if (measuredHeight2 > iMin) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    iMin2 = measuredHeight2;
                    z = z4;
                } else {
                    measuredWidth = paddingLeft + paddingRight;
                    iMin2 = paddingTop + paddingBottom;
                }
                if (z || !this.d) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (childCount > 1) {
                    i = measuredWidth;
                    childAt = getChildAt(1);
                    if ((!z || this.mMoreVisibility == 1) && !(z && this.mMoreVisibility == 2)) {
                        if (childAt.getVisibility() != 8) {
                            measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                            i.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            childAt2 = getChildAt(0);
                            ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                            i.d(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                            if (!z && this.mMoreVisibility == 1) {
                                iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                                if (iMin2 > iMin || !this.d) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                if (this.b) {
                                    measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                                    i2 = marginLayoutParams2.bottomMargin;
                                } else {
                                    measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                                    i2 = marginLayoutParams2.bottomMargin;
                                }
                                childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                            }
                            iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                            iMin2 = Math.min(iMin2, iMin);
                            z2 = false;
                        }
                        if (z2) {
                            View childAt4 = getChildAt(0);
                            ViewGroup.LayoutParams layoutParams4 = childAt4.getLayoutParams();
                            i.d(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                            childAt4.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, marginLayoutParams4.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams4.topMargin) + marginLayoutParams4.bottomMargin), 1073741824));
                        } else {
                            iMin = Math.min(iMin2, iMin);
                        }
                        setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
                } else {
                    i = measuredWidth;
                }
                iMax2 = i;
                if (z2) {
                    View childAt5 = getChildAt(0);
                    ViewGroup.LayoutParams layoutParams5 = childAt5.getLayoutParams();
                    i.d(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    childAt5.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin, marginLayoutParams5.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams5.topMargin) + marginLayoutParams5.bottomMargin), 1073741824));
                } else {
                    iMin = Math.min(iMin2, iMin);
                }
                setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
            }
            measuredWidth = 0;
            iMin2 = 0;
            z = false;
            if (z) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (childCount > 1) {
                i = measuredWidth;
                childAt = getChildAt(1);
                if (z) {
                    if (childAt.getVisibility() != 8) {
                        measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                        ViewGroup.LayoutParams layoutParams6 = childAt.getLayoutParams();
                        i.d(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
                        childAt2 = getChildAt(0);
                        ViewGroup.LayoutParams layoutParams7 = childAt2.getLayoutParams();
                        i.d(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams7;
                        if (!z) {
                            iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                            if (iMin2 > iMin) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            z2 = z3;
                        }
                        if (z2) {
                            if (this.b) {
                                measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                                i2 = marginLayoutParams2.bottomMargin;
                            } else {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                                i2 = marginLayoutParams2.bottomMargin;
                            }
                            childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                        }
                        iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                        iMin2 = Math.min(iMin2, iMin);
                        z2 = false;
                    }
                } else if (childAt.getVisibility() != 8) {
                    measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                    ViewGroup.LayoutParams layoutParams8 = childAt.getLayoutParams();
                    i.d(layoutParams8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams8;
                    childAt2 = getChildAt(0);
                    ViewGroup.LayoutParams layoutParams9 = childAt2.getLayoutParams();
                    i.d(layoutParams9, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams9;
                    if (!z) {
                        iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        if (iMin2 > iMin) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        z2 = z3;
                    }
                    if (z2) {
                        if (this.b) {
                            measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                            i2 = marginLayoutParams2.bottomMargin;
                        } else {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                            i2 = marginLayoutParams2.bottomMargin;
                        }
                        childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                    }
                    iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                    iMin2 = Math.min(iMin2, iMin);
                    z2 = false;
                }
                if (z2) {
                    View childAt6 = getChildAt(0);
                    ViewGroup.LayoutParams layoutParams10 = childAt6.getLayoutParams();
                    i.d(layoutParams10, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams10;
                    childAt6.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin, marginLayoutParams6.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams6.topMargin) + marginLayoutParams6.bottomMargin), 1073741824));
                } else {
                    iMin = Math.min(iMin2, iMin);
                }
                setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
            }
            i = measuredWidth;
            iMax2 = i;
            if (z2) {
                View childAt7 = getChildAt(0);
                ViewGroup.LayoutParams layoutParams11 = childAt7.getLayoutParams();
                i.d(layoutParams11, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams11;
                childAt7.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams7.leftMargin + marginLayoutParams7.rightMargin, marginLayoutParams7.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams7.topMargin) + marginLayoutParams7.bottomMargin), 1073741824));
            } else {
                iMin = Math.min(iMin2, iMin);
            }
            setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
        }
        iMax = Math.max(Math.max(i3, getSuggestedMinimumHeight()), paddingTop + paddingBottom);
        iMin = iMax;
        if (childCount > 0) {
            childAt3 = getChildAt(0);
            if (childAt3.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams12 = childAt3.getLayoutParams();
                i.d(layoutParams12, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams12;
                childAt3.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams8.leftMargin + marginLayoutParams8.rightMargin, marginLayoutParams8.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams8.topMargin + marginLayoutParams8.bottomMargin, 0));
                measuredWidth = childAt3.getMeasuredWidth() + marginLayoutParams8.leftMargin + marginLayoutParams8.rightMargin + paddingLeft + paddingRight;
                measuredHeight2 = childAt3.getMeasuredHeight() + marginLayoutParams8.topMargin + marginLayoutParams8.bottomMargin + paddingTop + paddingBottom;
                if (measuredHeight2 > iMin) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                iMin2 = measuredHeight2;
                z = z4;
            } else {
                measuredWidth = paddingLeft + paddingRight;
                iMin2 = paddingTop + paddingBottom;
            }
            if (z) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (childCount > 1) {
                i = measuredWidth;
                childAt = getChildAt(1);
                if (z) {
                    if (childAt.getVisibility() != 8) {
                        measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                        ViewGroup.LayoutParams layoutParams13 = childAt.getLayoutParams();
                        i.d(layoutParams13, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams13;
                        childAt2 = getChildAt(0);
                        ViewGroup.LayoutParams layoutParams14 = childAt2.getLayoutParams();
                        i.d(layoutParams14, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams14;
                        if (!z) {
                            iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                            if (iMin2 > iMin) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            z2 = z3;
                        }
                        if (z2) {
                            if (this.b) {
                                measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                                i2 = marginLayoutParams2.bottomMargin;
                            } else {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                                i2 = marginLayoutParams2.bottomMargin;
                            }
                            childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                        }
                        iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                        iMin2 = Math.min(iMin2, iMin);
                        z2 = false;
                    }
                } else if (childAt.getVisibility() != 8) {
                    measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                    ViewGroup.LayoutParams layoutParams15 = childAt.getLayoutParams();
                    i.d(layoutParams15, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams15;
                    childAt2 = getChildAt(0);
                    ViewGroup.LayoutParams layoutParams16 = childAt2.getLayoutParams();
                    i.d(layoutParams16, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams16;
                    if (!z) {
                        iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        if (iMin2 > iMin) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        z2 = z3;
                    }
                    if (z2) {
                        if (this.b) {
                            measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                            i2 = marginLayoutParams2.bottomMargin;
                        } else {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                            i2 = marginLayoutParams2.bottomMargin;
                        }
                        childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                    }
                    iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                    iMin2 = Math.min(iMin2, iMin);
                    z2 = false;
                }
                if (z2) {
                    View childAt8 = getChildAt(0);
                    ViewGroup.LayoutParams layoutParams17 = childAt8.getLayoutParams();
                    i.d(layoutParams17, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams17;
                    childAt8.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams9.leftMargin + marginLayoutParams9.rightMargin, marginLayoutParams9.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams9.topMargin) + marginLayoutParams9.bottomMargin), 1073741824));
                } else {
                    iMin = Math.min(iMin2, iMin);
                }
                setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
            }
            i = measuredWidth;
            iMax2 = i;
            if (z2) {
                View childAt9 = getChildAt(0);
                ViewGroup.LayoutParams layoutParams18 = childAt9.getLayoutParams();
                i.d(layoutParams18, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams10 = (ViewGroup.MarginLayoutParams) layoutParams18;
                childAt9.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams10.leftMargin + marginLayoutParams10.rightMargin, marginLayoutParams10.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams10.topMargin) + marginLayoutParams10.bottomMargin), 1073741824));
            } else {
                iMin = Math.min(iMin2, iMin);
            }
            setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
        }
        measuredWidth = 0;
        iMin2 = 0;
        z = false;
        if (z) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (childCount > 1) {
            i = measuredWidth;
            childAt = getChildAt(1);
            if (z) {
                if (childAt.getVisibility() != 8) {
                    measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                    ViewGroup.LayoutParams layoutParams19 = childAt.getLayoutParams();
                    i.d(layoutParams19, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams19;
                    childAt2 = getChildAt(0);
                    ViewGroup.LayoutParams layoutParams110 = childAt2.getLayoutParams();
                    i.d(layoutParams110, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams110;
                    if (!z) {
                        iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        if (iMin2 > iMin) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        z2 = z3;
                    }
                    if (z2) {
                        if (this.b) {
                            measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                            i2 = marginLayoutParams2.bottomMargin;
                        } else {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                            i2 = marginLayoutParams2.bottomMargin;
                        }
                        childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                    }
                    iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                    iMin2 = Math.min(iMin2, iMin);
                    z2 = false;
                }
            } else if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, widthMeasureSpec, 0, heightMeasureSpec, 0);
                ViewGroup.LayoutParams layoutParams111 = childAt.getLayoutParams();
                i.d(layoutParams111, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams111;
                childAt2 = getChildAt(0);
                ViewGroup.LayoutParams layoutParams112 = childAt2.getLayoutParams();
                i.d(layoutParams112, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams112;
                if (!z) {
                    iMin2 += childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    if (iMin2 > iMin) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    z2 = z3;
                }
                if (z2) {
                    if (this.b) {
                        measuredHeight = paddingTop + paddingBottom + marginLayoutParams2.topMargin;
                        i2 = marginLayoutParams2.bottomMargin;
                    } else {
                        measuredHeight = childAt.getMeasuredHeight() + paddingTop + paddingBottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + marginLayoutParams2.topMargin;
                        i2 = marginLayoutParams2.bottomMargin;
                    }
                    childAt2.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width), View.MeasureSpec.makeMeasureSpec(iMin - (measuredHeight + i2), 1073741824));
                }
                iMax2 = Math.max(childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, childAt2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) + paddingLeft + paddingRight;
                iMin2 = Math.min(iMin2, iMin);
                z2 = false;
            }
            if (z2) {
                View childAt10 = getChildAt(0);
                ViewGroup.LayoutParams layoutParams113 = childAt10.getLayoutParams();
                i.d(layoutParams113, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams11 = (ViewGroup.MarginLayoutParams) layoutParams113;
                childAt10.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams11.leftMargin + marginLayoutParams11.rightMargin, marginLayoutParams11.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams11.topMargin) + marginLayoutParams11.bottomMargin), 1073741824));
            } else {
                iMin = Math.min(iMin2, iMin);
            }
            setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
        }
        i = measuredWidth;
        iMax2 = i;
        if (z2) {
            View childAt11 = getChildAt(0);
            ViewGroup.LayoutParams layoutParams114 = childAt11.getLayoutParams();
            i.d(layoutParams114, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams12 = (ViewGroup.MarginLayoutParams) layoutParams114;
            childAt11.measure(ViewGroup.getChildMeasureSpec(widthMeasureSpec, paddingLeft + paddingRight + marginLayoutParams12.leftMargin + marginLayoutParams12.rightMargin, marginLayoutParams12.width), View.MeasureSpec.makeMeasureSpec(iMin - (((paddingTop + paddingBottom) + marginLayoutParams12.topMargin) + marginLayoutParams12.bottomMargin), 1073741824));
        } else {
            iMin = Math.min(iMin2, iMin);
        }
        setMeasuredDimension(View.resolveSize(Math.max(iMax2, getSuggestedMinimumWidth()), widthMeasureSpec), iMin);
    }

    @Override // com.lazada.msg.ui.view.FadingEdgeHelper.a
    public boolean onSuperDraw(@NotNull Canvas canvas, @Nullable View child, long drawingTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092226450")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2092226450", new Object[]{this, canvas, child, Long.valueOf(drawingTime)})).booleanValue();
        }
        i.f(canvas, "canvas");
        return super.drawChild(canvas, child, drawingTime);
    }

    public void setAlwaysFading(boolean alwaysFading) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831899339")) {
            iSurgeon.surgeon$dispatch("-831899339", new Object[]{this, Boolean.valueOf(alwaysFading)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.n(alwaysFading);
        }
    }

    public final void setContentMaxHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110957422")) {
            iSurgeon.surgeon$dispatch("1110957422", new Object[]{this, Integer.valueOf(i)});
        } else if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    public void setFadingAlpha(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int start, @IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int end) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458283746")) {
            iSurgeon.surgeon$dispatch("-458283746", new Object[]{this, Integer.valueOf(start), Integer.valueOf(end)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.o(start, end);
        }
    }

    public void setFadingAlphas(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) @Nullable int[] alphas, @FloatRange(from = 0.0d, to = 1.0d) @Nullable float[] positions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141009582")) {
            iSurgeon.surgeon$dispatch("-141009582", new Object[]{this, alphas, positions});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.p(alphas, positions);
        }
    }

    public void setFadingEdgeGravity(int gravity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8190648")) {
            iSurgeon.surgeon$dispatch("8190648", new Object[]{this, Integer.valueOf(gravity)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.q(gravity);
        }
    }

    @Override // android.view.View
    public void setFadingEdgeLength(int length) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294153560")) {
            iSurgeon.surgeon$dispatch("294153560", new Object[]{this, Integer.valueOf(length)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.r(length);
        }
    }

    public void setFadingEndAlpha(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int alpha) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104249176")) {
            iSurgeon.surgeon$dispatch("1104249176", new Object[]{this, Integer.valueOf(alpha)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.s(alpha);
        }
    }

    public void setFadingPadding(int start, int top, int end, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "175115819")) {
            iSurgeon.surgeon$dispatch("175115819", new Object[]{this, Integer.valueOf(start), Integer.valueOf(top), Integer.valueOf(end), Integer.valueOf(bottom)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.t(start, top, end, bottom);
        }
    }

    public void setFadingPaddingBottom(int padding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295683779")) {
            iSurgeon.surgeon$dispatch("295683779", new Object[]{this, Integer.valueOf(padding)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper == null) {
            return;
        }
        fadingEdgeHelper.u(padding);
    }

    public void setFadingPaddingEnd(int padding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226149343")) {
            iSurgeon.surgeon$dispatch("1226149343", new Object[]{this, Integer.valueOf(padding)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper == null) {
            return;
        }
        fadingEdgeHelper.v(padding);
    }

    public void setFadingPaddingHorizontal(int padding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137446716")) {
            iSurgeon.surgeon$dispatch("1137446716", new Object[]{this, Integer.valueOf(padding)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.w(padding);
        }
    }

    public void setFadingPaddingStart(int padding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958402458")) {
            iSurgeon.surgeon$dispatch("-958402458", new Object[]{this, Integer.valueOf(padding)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper == null) {
            return;
        }
        fadingEdgeHelper.x(padding);
    }

    public void setFadingPaddingTop(int padding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1693514073")) {
            iSurgeon.surgeon$dispatch("1693514073", new Object[]{this, Integer.valueOf(padding)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper == null) {
            return;
        }
        fadingEdgeHelper.y(padding);
    }

    public void setFadingPaddingVertical(int padding) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-334257138")) {
            iSurgeon.surgeon$dispatch("-334257138", new Object[]{this, Integer.valueOf(padding)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.z(padding);
        }
    }

    public void setFadingStartAlpha(@IntRange(from = RemoteMessageConst.DEFAULT_SEND_TIME, to = 255) int alpha) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23064591")) {
            iSurgeon.surgeon$dispatch("-23064591", new Object[]{this, Integer.valueOf(alpha)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper != null) {
            fadingEdgeHelper.A(alpha);
        }
    }

    @Override // android.view.View
    public void setHorizontalFadingEdgeEnabled(boolean horizontalFadingEdgeEnabled) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726517832")) {
            iSurgeon.surgeon$dispatch("-1726517832", new Object[]{this, Boolean.valueOf(horizontalFadingEdgeEnabled)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper == null) {
            return;
        }
        fadingEdgeHelper.B(horizontalFadingEdgeEnabled);
    }

    public final void setMoreVisibility(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150200195")) {
            iSurgeon.surgeon$dispatch("150200195", new Object[]{this, Integer.valueOf(i)});
        } else if (this.mMoreVisibility != i) {
            this.mMoreVisibility = i;
            requestLayout();
        }
    }

    public final void setResizeContentToMaxHeight(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924262760")) {
            iSurgeon.surgeon$dispatch("-1924262760", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.d != z) {
            this.d = z;
            requestLayout();
        }
    }

    public final void setStackChild(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292338433")) {
            iSurgeon.surgeon$dispatch("292338433", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.b != z) {
            this.b = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVerticalFadingEdgeEnabled(boolean verticalFadingEdgeEnabled) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054087130")) {
            iSurgeon.surgeon$dispatch("-2054087130", new Object[]{this, Boolean.valueOf(verticalFadingEdgeEnabled)});
            return;
        }
        FadingEdgeHelper fadingEdgeHelper = this.e;
        if (fadingEdgeHelper == null) {
            return;
        }
        fadingEdgeHelper.C(verticalFadingEdgeEnabled);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoreLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        i.f(context, "context");
    }

    @Override // android.view.ViewGroup
    @NotNull
    public LayoutParams generateDefaultLayoutParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732562340")) {
            return (LayoutParams) iSurgeon.surgeon$dispatch("1732562340", new Object[]{this});
        }
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.a = -1;
        return layoutParams;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoreLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        i.f(context, "context");
    }

    @Override // android.view.ViewGroup
    @NotNull
    public LayoutParams generateLayoutParams(@Nullable AttributeSet attrs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349845215")) {
            return (LayoutParams) iSurgeon.surgeon$dispatch("349845215", new Object[]{this, attrs});
        }
        Context context = getContext();
        i.e(context, "context");
        return new LayoutParams(context, attrs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        i.f(context, "context");
        this.a = -2;
        FadingEdgeHelper fadingEdgeHelper = new FadingEdgeHelper(this);
        fadingEdgeHelper.m(context, attributeSet, i);
        this.e = fadingEdgeHelper;
        super.setFadingEdgeLength(0);
        super.setVerticalFadingEdgeEnabled(false);
        super.setHorizontalFadingEdgeEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.y2, i, i2);
        i.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(s…efStyleAttr, defStyleRes)");
        this.a = typedArrayObtainStyledAttributes.getLayoutDimension(0, -2);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(@Nullable View child, int index) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876745396")) {
            iSurgeon.surgeon$dispatch("876745396", new Object[]{this, child, Integer.valueOf(index)});
        } else {
            if (getChildCount() <= 1) {
                super.addView(child, index);
                return;
            }
            throw new IllegalStateException("MoreLayout can host only two direct child");
        }
    }

    @Override // android.view.ViewGroup
    @NotNull
    public LayoutParams generateLayoutParams(@Nullable ViewGroup.LayoutParams lp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "482332912")) {
            return (LayoutParams) iSurgeon.surgeon$dispatch("482332912", new Object[]{this, lp});
        }
        if (lp == null) {
            return generateDefaultLayoutParams();
        }
        if (lp instanceof LayoutParams) {
            LayoutParams layoutParams = (LayoutParams) lp;
            LayoutParams layoutParams2 = new LayoutParams(layoutParams);
            layoutParams2.a = -1;
            layoutParams2.a = layoutParams.a;
            return layoutParams2;
        }
        if (lp instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams3 = new LayoutParams((ViewGroup.MarginLayoutParams) lp);
            layoutParams3.a = -1;
            return layoutParams3;
        }
        LayoutParams layoutParams4 = new LayoutParams(lp);
        layoutParams4.a = -1;
        return layoutParams4;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(@Nullable View child, @Nullable ViewGroup.LayoutParams params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362682418")) {
            iSurgeon.surgeon$dispatch("-1362682418", new Object[]{this, child, params});
        } else {
            if (getChildCount() <= 1) {
                super.addView(child, params);
                return;
            }
            throw new IllegalStateException("MoreLayout can host only two direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(@Nullable View child, int index, @Nullable ViewGroup.LayoutParams params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575205271")) {
            iSurgeon.surgeon$dispatch("-575205271", new Object[]{this, child, Integer.valueOf(index), params});
        } else {
            if (getChildCount() <= 1) {
                super.addView(child, index, params);
                return;
            }
            throw new IllegalStateException("MoreLayout can host only two direct child");
        }
    }
}
