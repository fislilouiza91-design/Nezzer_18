package com.aliexpress.component.ahe.view.tablayout;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.tablayout.AnimationTabLayout;
import com.aliexpress.service.utils.a;
import dc0.b;
import dc0.c;
import dc0.d;
import dc0.e;
import dc0.f;
import java.util.ArrayList;
import java.util.List;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002\u001f B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/aliexpress/component/ahe/view/tablayout/AnimationTabLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ldc0/f;", ManifestProperty.FetchType.CONFIG, InitSecurityBridge.BLANK_STRING, "windowWith", "windowHeight", "Lkotlin/l;", "setConfig", "(Ldc0/f;II)V", "currentPosition", "selectIndex", "getRealPosition", "(II)I", "position", "changeTap", "(I)V", "Ldc0/e;", "h", "Ldc0/e;", "getTabChangListener", "()Ldc0/e;", "setTabChangListener", "(Ldc0/e;)V", "tabChangListener", "LinearIndicator", "TabView", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AnimationTabLayout extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;

    @NotNull
    public final ArrayList b;
    public int c;
    public int d;

    @Nullable
    public LinearIndicator e;

    @Nullable
    public LinearLayout f;

    @Nullable
    public ValueAnimator g;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public e tabChangListener;
    public boolean i;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/component/ahe/view/tablayout/AnimationTabLayout$LinearIndicator;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", InitSecurityBridge.BLANK_STRING, "initWidth", "indicatorHeight", "Ldc0/f;", ManifestProperty.FetchType.CONFIG, "Lkotlin/l;", "init", "(IILdc0/f;)V", InitSecurityBridge.BLANK_STRING, "getIndicatorTranslateX", "()F", "offset", "setMoveOffset", "(F)V", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class LinearIndicator extends FrameLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public View a;

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public LinearIndicator(@NotNull Context context) {
            i.f(context, "context");
            AttributeSet attributeSet = null;
            this(context, attributeSet, 2, attributeSet);
        }

        public void _$_clearFindViewByIdCache() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1826860400")) {
                iSurgeon.surgeon$dispatch("1826860400", new Object[]{this});
            }
        }

        public final float getIndicatorTranslateX() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1215196136")) {
                return ((Float) iSurgeon.surgeon$dispatch("1215196136", new Object[]{this})).floatValue();
            }
            View view = this.a;
            return view == null ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : view.getTranslationX();
        }

        public final void init(int initWidth, int indicatorHeight, @NotNull f config) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "122750855")) {
                iSurgeon.surgeon$dispatch("122750855", new Object[]{this, Integer.valueOf(initWidth), Integer.valueOf(indicatorHeight), config});
                return;
            }
            i.f(config, ManifestProperty.FetchType.CONFIG);
            removeAllViews();
            setBackgroundColor(config.a());
            View view = new View(getContext());
            this.a = view;
            view.setBackgroundColor(config.c());
            addView(this.a, new LinearLayout.LayoutParams(initWidth, indicatorHeight));
        }

        public final void setMoveOffset(float offset) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-832431081")) {
                iSurgeon.surgeon$dispatch("-832431081", new Object[]{this, Float.valueOf(offset)});
                return;
            }
            View view = this.a;
            if (view == null) {
                return;
            }
            view.setTranslationX(offset);
        }

        public /* synthetic */ LinearIndicator(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i & 2) != 0 ? null : attributeSet);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public LinearIndicator(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "context");
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/component/ahe/view/tablayout/AnimationTabLayout$TabView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "Lkotlin/l;", "setOnClick", "(Landroid/view/View$OnClickListener;)V", InitSecurityBridge.BLANK_STRING, "select", "setTabSelect", "(Z)V", "Ldc0/d;", "tabBean", "isLast", InitSecurityBridge.BLANK_STRING, "windowHeight", "setTabBean", "(Ldc0/d;ZI)V", InitSecurityBridge.BLANK_STRING, "alpha", "switchStyle", "(ZF)V", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class TabView extends FrameLayout {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public RemoteImageView a;

        @Nullable
        public TextView b;

        @Nullable
        public TextView c;

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public TabView(@NotNull Context context) {
            i.f(context, "context");
            AttributeSet attributeSet = null;
            this(context, attributeSet, 2, attributeSet);
        }

        public void _$_clearFindViewByIdCache() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "762399712")) {
                iSurgeon.surgeon$dispatch("762399712", new Object[]{this});
            }
        }

        public final void setOnClick(@NotNull View.OnClickListener onClickListener) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-141390123")) {
                iSurgeon.surgeon$dispatch("-141390123", new Object[]{this, onClickListener});
            } else {
                i.f(onClickListener, "onClickListener");
                setOnClickListener(onClickListener);
            }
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
        public final void setTabBean(@NotNull d tabBean, boolean isLast, int windowHeight) {
            RemoteImageView remoteImageView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1343588587")) {
                iSurgeon.surgeon$dispatch("1343588587", new Object[]{this, tabBean, Boolean.valueOf(isLast), Integer.valueOf(windowHeight)});
                return;
            }
            i.f(tabBean, "tabBean");
            tabBean.d();
            removeAllViews();
            this.a = new RemoteImageView(getContext());
            String strA = tabBean.a();
            if (strA != null && (remoteImageView = this.a) != null) {
                remoteImageView.load(strA);
            }
            addView((View) this.a, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(windowHeight, windowHeight));
            TextView textView = new TextView(getContext());
            textView.setTextSize(tabBean.f());
            textView.setTextColor(tabBean.e());
            Typeface typeface = Typeface.DEFAULT;
            textView.setTypeface(typeface, 1);
            textView.setText(tabBean.h());
            textView.setMaxLines(1);
            l lVar = l.a;
            this.b = textView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            addView(this.b, layoutParams);
            TextView textView2 = new TextView(getContext());
            textView2.setTextSize(tabBean.c());
            textView2.setTextColor(tabBean.b());
            textView2.setText(tabBean.g());
            textView2.setTypeface(typeface, 1);
            textView2.setMaxLines(2);
            this.c = textView2;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 17;
            addView(this.c, layoutParams2);
            switchStyle(tabBean.d(), 1.0f);
            if (isLast) {
                return;
            }
            View view = new View(getContext());
            view.setBackgroundColor(Color.parseColor("#D6D1CF"));
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(a.a(getContext(), 1.0f), a.a(getContext(), 19.5f));
            layoutParams3.gravity = 8388629;
            addView(view, layoutParams3);
        }

        public final void setTabSelect(boolean select) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-30718856")) {
                iSurgeon.surgeon$dispatch("-30718856", new Object[]{this, Boolean.valueOf(select)});
            }
        }

        public final void switchStyle(boolean select, float alpha) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1614801966")) {
                iSurgeon.surgeon$dispatch("1614801966", new Object[]{this, Boolean.valueOf(select), Float.valueOf(alpha)});
                return;
            }
            if (select) {
                TextView textView = this.b;
                if (textView != null) {
                    textView.setAlpha(alpha);
                }
                RemoteImageView remoteImageView = this.a;
                if (remoteImageView != null) {
                    remoteImageView.setAlpha(alpha);
                }
                TextView textView2 = this.c;
                if (textView2 == null) {
                    return;
                }
                textView2.setAlpha(1 - alpha);
                return;
            }
            TextView textView3 = this.b;
            if (textView3 != null) {
                textView3.setAlpha(1 - alpha);
            }
            RemoteImageView remoteImageView2 = this.a;
            if (remoteImageView2 != null) {
                remoteImageView2.setAlpha(1 - alpha);
            }
            TextView textView4 = this.c;
            if (textView4 == null) {
                return;
            }
            textView4.setAlpha(alpha);
        }

        public /* synthetic */ TabView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i & 2) != 0 ? null : attributeSet);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public TabView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            i.f(context, "context");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public AnimationTabLayout(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(AnimationTabLayout animationTabLayout, int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2133916525")) {
            iSurgeon.surgeon$dispatch("2133916525", new Object[]{animationTabLayout, Integer.valueOf(i), view});
            return;
        }
        animationTabLayout.changeTap(i);
        e tabChangListener = animationTabLayout.getTabChangListener();
        if (tabChangListener == null) {
            return;
        }
        tabChangListener.a(i);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625359946")) {
            iSurgeon.surgeon$dispatch("1625359946", new Object[]{this});
        }
    }

    public final void changeTap(int position) {
        int size;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416261197")) {
            iSurgeon.surgeon$dispatch("1416261197", new Object[]{this, Integer.valueOf(position)});
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() != 0 && (size = position % arrayList.size()) >= 0 && size < arrayList.size() && size != (i = this.a)) {
            TabView tabView = (TabView) arrayList.get(i);
            TabView tabView2 = (TabView) arrayList.get(size);
            this.a = size;
            tabView.setTabSelect(false);
            tabView2.setTabSelect(true);
            int i2 = this.c;
            int i3 = this.d;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "786474672")) {
                iSurgeon2.surgeon$dispatch("786474672", new Object[]{this, Integer.valueOf(size), Integer.valueOf(i2), Integer.valueOf(i3), tabView, tabView2});
                return;
            }
            if (arrayList.size() == 1) {
                return;
            }
            int size2 = arrayList.size();
            float indicatorTranslateX = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            if (size2 != 2) {
                int i4 = i2 - i3;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i4);
                LinearIndicator linearIndicator = this.e;
                if (linearIndicator != null) {
                    indicatorTranslateX = linearIndicator.getIndicatorTranslateX();
                }
                valueAnimatorOfInt.addUpdateListener(new b(i4, this, (size * i3) - indicatorTranslateX, indicatorTranslateX, tabView, i2, tabView2, i3));
                valueAnimatorOfInt.setDuration(350L);
                this.g = valueAnimatorOfInt;
                valueAnimatorOfInt.start();
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1985835139")) {
                iSurgeon3.surgeon$dispatch("-1985835139", new Object[]{this, Integer.valueOf(i2), tabView, tabView2, Integer.valueOf(size)});
                return;
            }
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 350);
            LinearIndicator linearIndicator2 = this.e;
            float indicatorTranslateX2 = linearIndicator2 == null ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : linearIndicator2.getIndicatorTranslateX();
            valueAnimatorOfInt2.addUpdateListener(new c(this, (size * i2) - indicatorTranslateX2, indicatorTranslateX2, tabView, tabView2));
            valueAnimatorOfInt2.setDuration(350L);
            this.g = valueAnimatorOfInt2;
            valueAnimatorOfInt2.start();
        }
    }

    public final int getRealPosition(int currentPosition, int selectIndex) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641431553")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-641431553", new Object[]{this, Integer.valueOf(currentPosition), Integer.valueOf(selectIndex)})).intValue();
        }
        ArrayList arrayList = this.b;
        if (arrayList.size() == 0) {
            return 0;
        }
        return (arrayList.size() * (currentPosition / arrayList.size())) + selectIndex;
    }

    @Nullable
    public final e getTabChangListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "809388810") ? (e) iSurgeon.surgeon$dispatch("809388810", new Object[]{this}) : this.tabChangListener;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0230 A[LOOP:0: B:90:0x01de->B:101:0x0230, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x023e  */
    /* JADX WARN: Code duplicated, block: B:106:0x024a  */
    /* JADX WARN: Code duplicated, block: B:107:0x025e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0273  */
    /* JADX WARN: Code duplicated, block: B:110:0x027e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0236 A[EDGE_INSN: B:117:0x0236->B:102:0x0236 BREAK  A[LOOP:0: B:90:0x01de->B:101:0x0230], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0150  */
    /* JADX WARN: Code duplicated, block: B:74:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0160  */
    /* JADX WARN: Code duplicated, block: B:78:0x0174  */
    /* JADX WARN: Code duplicated, block: B:79:0x0176  */
    /* JADX WARN: Code duplicated, block: B:82:0x0191  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0202  */
    /* JADX WARN: Code duplicated, block: B:97:0x0218  */
    /* JADX WARN: Code duplicated, block: B:98:0x0224  */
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
    public final void setConfig(@NotNull f config, int windowWith, int windowHeight) {
        char c;
        char c2;
        char c3;
        List list;
        double dF;
        int size;
        int i;
        ISurgeon iSurgeon;
        LinearLayout linearLayout;
        int size2;
        final int i2;
        int i3;
        d dVar;
        TabView tabView;
        char c4;
        boolean z;
        boolean zG;
        int i4;
        ISurgeon iSurgeon2;
        int iD;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1374026221")) {
            iSurgeon3.surgeon$dispatch("1374026221", new Object[]{this, config, Integer.valueOf(windowWith), Integer.valueOf(windowHeight)});
            return;
        }
        i.f(config, ManifestProperty.FetchType.CONFIG);
        if (windowWith == 0) {
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon4, "2130510524");
        ArrayList arrayList = this.b;
        if (zSupport) {
            iSurgeon4.surgeon$dispatch("2130510524", new Object[]{this});
        } else {
            removeAllViews();
            arrayList.clear();
            this.e = null;
            this.f = null;
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g = null;
            this.a = 0;
            this.c = 0;
            this.d = 0;
        }
        JSONArray jSONArrayB = config.b();
        int iE = config.e();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon5, "773544822")) {
            if (jSONArrayB == null) {
                list = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                int size3 = jSONArrayB.size();
                if (size3 > 0) {
                    int i5 = 0;
                    c = 3;
                    while (true) {
                        int i6 = i5 + 1;
                        c2 = 2;
                        try {
                            JSONObject jSONObject = jSONArrayB.getJSONObject(i5);
                            String string = jSONObject.getString("normalTitle");
                            String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
                            String string2 = jSONObject.getString("selectedTitle");
                            String str2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
                            String string3 = jSONObject.getString("imageUrl");
                            boolean z2 = iE == i5;
                            String string4 = jSONObject.getString("selectedTitleColor");
                            String str3 = "#191919";
                            if (string4 == null) {
                                string4 = "#191919";
                            }
                            Float f = jSONObject.getFloat("selectedTitleSize");
                            float fFloatValue = f == null ? 21.0f : f.floatValue();
                            c3 = 0;
                            try {
                                String string5 = jSONObject.getString("normalTitleColor");
                                if (string5 != null) {
                                    str3 = string5;
                                }
                                Float f2 = jSONObject.getFloat("selectedTitleSize");
                                Result.constructor-impl(Boolean.valueOf(arrayList2.add(new d(str2, z2, str, string3, Color.parseColor(string4), fFloatValue, Color.parseColor(str3), f2 == null ? 11.0f : f2.floatValue()))));
                            } catch (Throwable th) {
                                th = th;
                                Result.constructor-impl(g.a(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c3 = 0;
                        }
                        if (i6 >= size3) {
                            break;
                        } else {
                            i5 = i6;
                        }
                    }
                } else {
                    c = 3;
                    c2 = 2;
                    c3 = 0;
                }
                list = arrayList2;
            }
            if (list == null) {
                return;
            }
            if (config.f() == 0.0d) {
                dF = 0.4d;
            } else {
                dF = config.f();
            }
            list.size();
            this.c = (int) (((double) windowWith) * dF);
            if (list.size() == 1) {
                size = 0;
            } else {
                size = (windowWith - this.c) / (list.size() - 1);
            }
            this.d = size;
            i = this.c;
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1103225527")) {
                setOrientation(1);
                if (list.isEmpty()) {
                    linearLayout = new LinearLayout(getContext());
                    this.f = linearLayout;
                    linearLayout.setOrientation(0);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
                    layoutParams.weight = 1.0f;
                    addView(linearLayout, layoutParams);
                    size2 = list.size() - 1;
                    if (size2 >= 0) {
                        i2 = 0;
                        while (true) {
                            i3 = i2 + 1;
                            dVar = (d) list.get(i2);
                            Context context = getContext();
                            i.e(context, "context");
                            AttributeSet attributeSet = null;
                            c4 = 1;
                            tabView = new TabView(context, attributeSet, 2, attributeSet);
                            if (i2 == list.size() - 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tabView.setTabBean(dVar, z, windowHeight);
                            arrayList.add(tabView);
                            tabView.setOnClick(new View.OnClickListener() { // from class: dc0.a
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    AnimationTabLayout.a(this.a, i2, view);
                                }
                            });
                            if (dVar.d()) {
                                this.a = i2;
                                linearLayout.addView(tabView, new LinearLayout.LayoutParams(i, -1));
                            } else {
                                linearLayout.addView(tabView, new LinearLayout.LayoutParams(size, -1));
                            }
                            if (i3 > size2) {
                                break;
                            } else {
                                i2 = i3;
                            }
                        }
                    }
                }
                zG = config.g();
                this.i = zG;
                if (zG) {
                    i4 = this.c;
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "316753796")) {
                        Integer numValueOf = Integer.valueOf(i4);
                        Object[] objArr = new Object[3];
                        objArr[0] = this;
                        objArr[c4] = config;
                        objArr[2] = numValueOf;
                        iSurgeon2.surgeon$dispatch("316753796", objArr);
                        return;
                    }
                    Context context2 = getContext();
                    i.e(context2, "context");
                    AttributeSet attributeSet2 = null;
                    LinearIndicator linearIndicator = new LinearIndicator(context2, attributeSet2, 2, attributeSet2);
                    if (config.d() == -1) {
                        iD = a.a(getContext(), 4.0f);
                    } else {
                        iD = config.d();
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, iD);
                    linearIndicator.init(i4, iD, config);
                    this.e = linearIndicator;
                    addView(linearIndicator, layoutParams2);
                }
            }
            Integer numValueOf2 = Integer.valueOf(i);
            Integer numValueOf3 = Integer.valueOf(size);
            Integer numValueOf4 = Integer.valueOf(windowHeight);
            Object[] objArr2 = new Object[5];
            objArr2[c3] = this;
            objArr2[1] = list;
            objArr2[c2] = numValueOf2;
            objArr2[c] = numValueOf3;
            objArr2[4] = numValueOf4;
            iSurgeon.surgeon$dispatch("-1103225527", objArr2);
            c4 = 1;
            zG = config.g();
            this.i = zG;
            if (zG) {
                i4 = this.c;
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "316753796")) {
                    Integer numValueOf5 = Integer.valueOf(i4);
                    Object[] objArr3 = new Object[3];
                    objArr3[0] = this;
                    objArr3[c4] = config;
                    objArr3[2] = numValueOf5;
                    iSurgeon2.surgeon$dispatch("316753796", objArr3);
                    return;
                }
                Context context3 = getContext();
                i.e(context3, "context");
                AttributeSet attributeSet3 = null;
                LinearIndicator linearIndicator2 = new LinearIndicator(context3, attributeSet3, 2, attributeSet3);
                if (config.d() == -1) {
                    iD = a.a(getContext(), 4.0f);
                } else {
                    iD = config.d();
                }
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, iD);
                linearIndicator2.init(i4, iD, config);
                this.e = linearIndicator2;
                addView(linearIndicator2, layoutParams3);
            }
        }
        list = (List) iSurgeon5.surgeon$dispatch("773544822", new Object[]{this, jSONArrayB, Integer.valueOf(iE)});
        c = 3;
        c2 = 2;
        c3 = 0;
        if (list == null) {
            return;
        }
        if (config.f() == 0.0d) {
            dF = 0.4d;
        } else {
            dF = config.f();
        }
        list.size();
        this.c = (int) (((double) windowWith) * dF);
        if (list.size() == 1) {
            size = 0;
        } else {
            size = (windowWith - this.c) / (list.size() - 1);
        }
        this.d = size;
        i = this.c;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103225527")) {
            setOrientation(1);
            if (list.isEmpty()) {
                linearLayout = new LinearLayout(getContext());
                this.f = linearLayout;
                linearLayout.setOrientation(0);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
                layoutParams4.weight = 1.0f;
                addView(linearLayout, layoutParams4);
                size2 = list.size() - 1;
                if (size2 >= 0) {
                    i2 = 0;
                    while (true) {
                        i3 = i2 + 1;
                        dVar = (d) list.get(i2);
                        Context context4 = getContext();
                        i.e(context4, "context");
                        AttributeSet attributeSet4 = null;
                        c4 = 1;
                        tabView = new TabView(context4, attributeSet4, 2, attributeSet4);
                        if (i2 == list.size() - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        tabView.setTabBean(dVar, z, windowHeight);
                        arrayList.add(tabView);
                        tabView.setOnClick(new View.OnClickListener() { // from class: dc0.a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                AnimationTabLayout.a(this.a, i2, view);
                            }
                        });
                        if (dVar.d()) {
                            this.a = i2;
                            linearLayout.addView(tabView, new LinearLayout.LayoutParams(i, -1));
                        } else {
                            linearLayout.addView(tabView, new LinearLayout.LayoutParams(size, -1));
                        }
                        if (i3 > size2) {
                            break;
                            break;
                        }
                        i2 = i3;
                    }
                }
            }
            zG = config.g();
            this.i = zG;
            if (zG) {
                i4 = this.c;
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "316753796")) {
                    Integer numValueOf6 = Integer.valueOf(i4);
                    Object[] objArr4 = new Object[3];
                    objArr4[0] = this;
                    objArr4[c4] = config;
                    objArr4[2] = numValueOf6;
                    iSurgeon2.surgeon$dispatch("316753796", objArr4);
                    return;
                }
                Context context5 = getContext();
                i.e(context5, "context");
                AttributeSet attributeSet5 = null;
                LinearIndicator linearIndicator3 = new LinearIndicator(context5, attributeSet5, 2, attributeSet5);
                if (config.d() == -1) {
                    iD = a.a(getContext(), 4.0f);
                } else {
                    iD = config.d();
                }
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, iD);
                linearIndicator3.init(i4, iD, config);
                this.e = linearIndicator3;
                addView(linearIndicator3, layoutParams5);
            }
        }
        Integer numValueOf7 = Integer.valueOf(i);
        Integer numValueOf8 = Integer.valueOf(size);
        Integer numValueOf9 = Integer.valueOf(windowHeight);
        Object[] objArr5 = new Object[5];
        objArr5[c3] = this;
        objArr5[1] = list;
        objArr5[c2] = numValueOf7;
        objArr5[c] = numValueOf8;
        objArr5[4] = numValueOf9;
        iSurgeon.surgeon$dispatch("-1103225527", objArr5);
        c4 = 1;
        zG = config.g();
        this.i = zG;
        if (zG) {
            i4 = this.c;
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "316753796")) {
                Integer numValueOf10 = Integer.valueOf(i4);
                Object[] objArr6 = new Object[3];
                objArr6[0] = this;
                objArr6[c4] = config;
                objArr6[2] = numValueOf10;
                iSurgeon2.surgeon$dispatch("316753796", objArr6);
                return;
            }
            Context context6 = getContext();
            i.e(context6, "context");
            AttributeSet attributeSet6 = null;
            LinearIndicator linearIndicator4 = new LinearIndicator(context6, attributeSet6, 2, attributeSet6);
            if (config.d() == -1) {
                iD = a.a(getContext(), 4.0f);
            } else {
                iD = config.d();
            }
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, iD);
            linearIndicator4.init(i4, iD, config);
            this.e = linearIndicator4;
            addView(linearIndicator4, layoutParams6);
        }
    }

    public final void setTabChangListener(@Nullable e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533039098")) {
            iSurgeon.surgeon$dispatch("-1533039098", new Object[]{this, eVar});
        } else {
            this.tabChangListener = eVar;
        }
    }

    public /* synthetic */ AnimationTabLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimationTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.b = new ArrayList();
        this.i = true;
    }
}
