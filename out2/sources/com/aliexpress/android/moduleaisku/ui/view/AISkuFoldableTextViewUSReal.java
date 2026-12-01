package com.aliexpress.android.moduleaisku.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Px;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.k0;
import com.aliexpress.android.moduleaisku.util.b0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.cart.impl.ChoiceBarBean;
import com.aliexpress.module.cart.us_choicetab.UniCartChoiceBarView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0003PQRB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010,\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u00104\u001a\u00020-2\u0006\u0010 \u001a\u00020-8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00108\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010'\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R.\u0010@\u001a\u0004\u0018\u0001092\b\u0010 \u001a\u0004\u0018\u0001098\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010H\u001a\u00020A2\u0006\u0010 \u001a\u00020A8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010KR\u0011\u0010M\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bM\u0010KR\u0011\u0010N\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bN\u0010K¨\u0006S"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal;", "Landroid/widget/FrameLayout;", "Lcom/aliexpress/android/moduleaisku/util/b0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onFinishInflate", "()V", "toggle", "expand", "collapse", "getLineHeight", "()Ljava/lang/Integer;", "Landroid/content/res/TypedArray;", "typedArray", "setTypeArray", "(Landroid/content/res/TypedArray;)V", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$b;", "d", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$b;", "getStateChangeListener", "()Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$b;", "setStateChangeListener", "(Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$b;)V", "stateChangeListener", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$State;", "value", "e", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$State;", "setCurrentState", "(Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$State;)V", "currentState", "g", "I", "getCollapsedLines", "()I", "setCollapsedLines", "(I)V", "collapsedLines", InitSecurityBridge.BLANK_STRING, "h", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", AEDetailRichTextBannerItem.TYPE_TEXT, "i", "getTextColor", "setTextColor", "textColor", "Landroid/graphics/Typeface;", "j", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "textTypeface", InitSecurityBridge.BLANK_STRING, "k", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", InitSecurityBridge.BLANK_STRING, "isLayoutStateCollapsible", "()Z", "isLayoutStateExpanded", "isExpanded", "isCollapsed", "Companion", "a", "b", "State", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AISkuFoldableTextViewUSReal extends FrameLayout implements b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_MAX_LINES = 4;

    @NotNull
    public final TextView a;

    @NotNull
    public final View b;

    @NotNull
    public final View c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public b stateChangeListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public State currentState;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int collapsedLines;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public CharSequence text;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Typeface textTypeface;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Px
    public float textSize;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextViewUSReal$State;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum State {
        EXPANDED,
        COLLAPSED
    }

    public interface b {
        void a(@NotNull State state);
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            iArr[State.EXPANDED.ordinal()] = 1;
            iArr[State.COLLAPSED.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuFoldableTextViewUSReal(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(AISkuFoldableTextViewUSReal aISkuFoldableTextViewUSReal, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654972852")) {
            iSurgeon.surgeon$dispatch("-1654972852", new Object[]{aISkuFoldableTextViewUSReal, view});
        } else {
            if (aISkuFoldableTextViewUSReal.isExpanded()) {
                return;
            }
            aISkuFoldableTextViewUSReal.toggle();
        }
    }

    public static void b(AISkuFoldableTextViewUSReal aISkuFoldableTextViewUSReal, CharSequence charSequence) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475495197")) {
            iSurgeon.surgeon$dispatch("-1475495197", new Object[]{aISkuFoldableTextViewUSReal, charSequence});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "249337814")) {
            iSurgeon2.surgeon$dispatch("249337814", new Object[]{aISkuFoldableTextViewUSReal, charSequence});
            return;
        }
        int width = (aISkuFoldableTextViewUSReal.getWidth() - aISkuFoldableTextViewUSReal.getPaddingLeft()) - aISkuFoldableTextViewUSReal.getPaddingRight();
        if (width < 0) {
            return;
        }
        TextView textView = aISkuFoldableTextViewUSReal.a;
        textView.setMaxLines(Integer.MAX_VALUE);
        textView.setText(charSequence);
        aISkuFoldableTextViewUSReal.f = new StaticLayout(charSequence, textView.getPaint(), width, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding()).getLineCount() > aISkuFoldableTextViewUSReal.collapsedLines;
        try {
            ViewTreeObserver viewTreeObserver = textView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new g(aISkuFoldableTextViewUSReal, charSequence));
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        if (!aISkuFoldableTextViewUSReal.f || aISkuFoldableTextViewUSReal.isExpanded() || charSequence.length() == 0) {
            aISkuFoldableTextViewUSReal.c();
            return;
        }
        textView.setMaxLines(aISkuFoldableTextViewUSReal.collapsedLines);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-988498939")) {
            iSurgeon3.surgeon$dispatch("-988498939", new Object[]{aISkuFoldableTextViewUSReal});
        } else {
            aISkuFoldableTextViewUSReal.b.setVisibility(0);
            aISkuFoldableTextViewUSReal.c.setVisibility(0);
        }
    }

    private final void setCurrentState(State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309107696")) {
            iSurgeon.surgeon$dispatch("-1309107696", new Object[]{this, state});
            return;
        }
        this.currentState = state;
        int i = c.a[state.ordinal()];
        TextView textView = this.a;
        if (i == 1) {
            textView.setMaxLines(Integer.MAX_VALUE);
            c();
        } else if (i == 2) {
            textView.setMaxLines(this.collapsedLines);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-988498939")) {
                iSurgeon2.surgeon$dispatch("-988498939", new Object[]{this});
            } else {
                this.b.setVisibility(0);
                this.c.setVisibility(0);
            }
        }
        b bVar = this.stateChangeListener;
        if (bVar != null) {
            bVar.a(state);
        }
    }

    private final void setTypeArray(TypedArray typedArray) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792067866")) {
            iSurgeon.surgeon$dispatch("-792067866", new Object[]{this, typedArray});
            return;
        }
        this.collapsedLines = typedArray.getInteger(1, 4);
        String string = typedArray.getString(0);
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        setText(string);
        setTextColor(typedArray.getColor(2, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR));
        try {
            v7.a.a aVar = v7.a.c;
            Context context = getContext();
            kotlin.jvm.internal.i.e(context, "context");
            aVar.getClass();
            Typeface typefaceC = v7.a.a.c(context);
            if (typefaceC != null) {
                setTextTypeface(typefaceC);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        setTextSize(typedArray.getDimensionPixelSize(4, getContext().getResources().getDimensionPixelSize(2131165586)));
        typedArray.recycle();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606827808")) {
            iSurgeon.surgeon$dispatch("1606827808", new Object[]{this});
        } else {
            this.b.setVisibility(8);
            this.c.setVisibility(8);
        }
    }

    public final void collapse() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141080453")) {
            iSurgeon.surgeon$dispatch("-141080453", new Object[]{this});
        } else {
            if (!this.f || isCollapsed() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.COLLAPSED);
        }
    }

    public final void expand() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304304850")) {
            iSurgeon.surgeon$dispatch("-1304304850", new Object[]{this});
        } else {
            if (!this.f || isExpanded() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.EXPANDED);
        }
    }

    public final int getCollapsedLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "971571287") ? ((Integer) iSurgeon.surgeon$dispatch("971571287", new Object[]{this})).intValue() : this.collapsedLines;
    }

    @Nullable
    public final Integer getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1176512360")) {
            return (Integer) iSurgeon.surgeon$dispatch("-1176512360", new Object[]{this});
        }
        TextView textView = this.a;
        if (textView != null) {
            return Integer.valueOf(textView.getLineHeight());
        }
        return null;
    }

    @Nullable
    public final b getStateChangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "947582800") ? (b) iSurgeon.surgeon$dispatch("947582800", new Object[]{this}) : this.stateChangeListener;
    }

    @NotNull
    public final CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-156324837") ? (CharSequence) iSurgeon.surgeon$dispatch("-156324837", new Object[]{this}) : this.text;
    }

    public final int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2141959739") ? ((Integer) iSurgeon.surgeon$dispatch("2141959739", new Object[]{this})).intValue() : this.textColor;
    }

    public final float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100098066") ? ((Float) iSurgeon.surgeon$dispatch("-2100098066", new Object[]{this})).floatValue() : this.textSize;
    }

    @Nullable
    public final Typeface getTextTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "691043486") ? (Typeface) iSurgeon.surgeon$dispatch("691043486", new Object[]{this}) : this.textTypeface;
    }

    public final boolean isCollapsed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612019879")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1612019879", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.COLLAPSED;
    }

    public final boolean isExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087487401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2087487401", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.EXPANDED;
    }

    @Override // com.aliexpress.android.moduleaisku.util.b0
    public boolean isLayoutStateCollapsible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-487347617") ? ((Boolean) iSurgeon.surgeon$dispatch("-487347617", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // com.aliexpress.android.moduleaisku.util.b0
    public boolean isLayoutStateExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1872061168") ? ((Boolean) iSurgeon.surgeon$dispatch("1872061168", new Object[]{this})).booleanValue() : isExpanded();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606303795")) {
            iSurgeon.surgeon$dispatch("-606303795", new Object[]{this});
            return;
        }
        super.onFinishInflate();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1976273640")) {
            iSurgeon2.surgeon$dispatch("1976273640", new Object[]{this});
        } else {
            this.c.setOnClickListener(new k0(this, 1));
        }
    }

    public final void setCollapsedLines(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1704787669")) {
            iSurgeon.surgeon$dispatch("-1704787669", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.collapsedLines = i;
        }
    }

    public final void setStateChangeListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868007480")) {
            iSurgeon.surgeon$dispatch("868007480", new Object[]{this, bVar});
        } else {
            this.stateChangeListener = bVar;
        }
    }

    public final void setText(@NotNull final CharSequence charSequence) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541072855")) {
            iSurgeon.surgeon$dispatch("541072855", new Object[]{this, charSequence});
            return;
        }
        kotlin.jvm.internal.i.f(charSequence, "value");
        this.text = charSequence;
        post(new Runnable() { // from class: com.aliexpress.android.moduleaisku.ui.view.f
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        AISkuFoldableTextViewUSReal.b((AISkuFoldableTextViewUSReal) this, (CharSequence) charSequence);
                        break;
                    default:
                        UniCartChoiceBarView.f(this, (ChoiceBarBean) charSequence);
                        break;
                }
            }
        });
    }

    public final void setTextColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144829487")) {
            iSurgeon.surgeon$dispatch("144829487", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.textColor = i;
            this.a.setTextColor(i);
        }
    }

    public final void setTextSize(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232248974")) {
            iSurgeon.surgeon$dispatch("232248974", new Object[]{this, Float.valueOf(f)});
        } else {
            this.textSize = f;
            this.a.setTextSize(0, f);
        }
    }

    public final void setTextTypeface(@Nullable Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661735146")) {
            iSurgeon.surgeon$dispatch("661735146", new Object[]{this, typeface});
        } else {
            this.textTypeface = typeface;
            this.a.setTypeface(typeface);
        }
    }

    public final void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-379382732")) {
            iSurgeon.surgeon$dispatch("-379382732", new Object[]{this});
            return;
        }
        int i = c.a[this.currentState.ordinal()];
        if (i == 1) {
            collapse();
        } else {
            if (i != 2) {
                return;
            }
            expand();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuFoldableTextViewUSReal(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AISkuFoldableTextViewUSReal(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuFoldableTextViewUSReal(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.currentState = State.COLLAPSED;
        this.collapsedLines = 4;
        this.text = InitSecurityBridge.BLANK_STRING;
        this.textColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        this.textSize = com.aliexpress.service.utils.a.a(context, 14.0f);
        LayoutInflater.from(context).inflate(2131559897, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367670);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_origin_text)");
        TextView textView = (TextView) viewFindViewById;
        this.a = textView;
        View viewFindViewById2 = findViewById(2131368369);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.view_gradient)");
        this.b = viewFindViewById2;
        View viewFindViewById3 = findViewById(2131364173);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.iv_collapse)");
        this.c = viewFindViewById3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.i1, i, 0);
        kotlin.jvm.internal.i.e(typedArrayObtainStyledAttributes, "typedArray");
        setTypeArray(typedArrayObtainStyledAttributes);
        if (com.aliexpress.service.utils.a.p(textView.getContext())) {
            textView.setGravity(5);
            viewFindViewById2.setRotation(180.0f);
        }
    }
}
