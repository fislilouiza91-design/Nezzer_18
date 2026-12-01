package com.aliexpress.android.moduleaisku.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Px;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.b0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0003QRSB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u00105\u001a\u00020.2\u0006\u0010!\u001a\u00020.8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R*\u00109\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R.\u0010A\u001a\u0004\u0018\u00010:2\b\u0010!\u001a\u0004\u0018\u00010:8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010I\u001a\u00020B2\u0006\u0010!\u001a\u00020B8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010LR\u0011\u0010N\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bN\u0010LR\u0011\u0010O\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bO\u0010L¨\u0006T"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView;", "Landroid/widget/FrameLayout;", "Lcom/aliexpress/android/moduleaisku/util/b0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "reset", "()V", "clipTextPadding", "toggle", "expand", "collapse", "getLineHeight", "()Ljava/lang/Integer;", "Landroid/content/res/TypedArray;", "typedArray", "setTypeArray", "(Landroid/content/res/TypedArray;)V", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$b;", "d", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$b;", "getStateChangeListener", "()Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$b;", "setStateChangeListener", "(Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$b;)V", "stateChangeListener", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$State;", "value", "e", "Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$State;", "setCurrentState", "(Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$State;)V", "currentState", "g", "I", "getCollapsedLines", "()I", "setCollapsedLines", "(I)V", "collapsedLines", InitSecurityBridge.BLANK_STRING, "h", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", AEDetailRichTextBannerItem.TYPE_TEXT, "i", "getTextColor", "setTextColor", "textColor", "Landroid/graphics/Typeface;", "j", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "textTypeface", InitSecurityBridge.BLANK_STRING, "k", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", InitSecurityBridge.BLANK_STRING, "isLayoutStateCollapsible", "()Z", "isLayoutStateExpanded", "isExpanded", "isCollapsed", "Companion", "a", "b", "State", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuFoldableTextView extends FrameLayout implements b0 {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuFoldableTextView$State;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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
    public AISkuFoldableTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(AISkuFoldableTextView aISkuFoldableTextView, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346594723")) {
            iSurgeon.surgeon$dispatch("346594723", new Object[]{aISkuFoldableTextView, charSequence});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-693174094")) {
            iSurgeon2.surgeon$dispatch("-693174094", new Object[]{aISkuFoldableTextView, charSequence});
            return;
        }
        int width = (aISkuFoldableTextView.getWidth() - aISkuFoldableTextView.getPaddingLeft()) - aISkuFoldableTextView.getPaddingRight();
        if (width < 0) {
            return;
        }
        TextView textView = aISkuFoldableTextView.a;
        textView.setMaxLines(Integer.MAX_VALUE);
        textView.setText(charSequence);
        boolean z = new StaticLayout(charSequence, textView.getPaint(), width, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding()).getLineCount() > aISkuFoldableTextView.collapsedLines;
        aISkuFoldableTextView.f = z;
        if (!z || aISkuFoldableTextView.isExpanded() || charSequence.length() == 0) {
            aISkuFoldableTextView.c();
            return;
        }
        textView.setMaxLines(aISkuFoldableTextView.collapsedLines);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1444338657")) {
            iSurgeon3.surgeon$dispatch("1444338657", new Object[]{aISkuFoldableTextView});
        } else {
            aISkuFoldableTextView.b.setVisibility(0);
            aISkuFoldableTextView.c.setVisibility(0);
        }
    }

    public static void b(AISkuFoldableTextView aISkuFoldableTextView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953221611")) {
            iSurgeon.surgeon$dispatch("-1953221611", new Object[]{aISkuFoldableTextView, view});
        } else {
            if (aISkuFoldableTextView.isExpanded()) {
                return;
            }
            aISkuFoldableTextView.toggle();
        }
    }

    private final void setCurrentState(State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363446448")) {
            iSurgeon.surgeon$dispatch("-1363446448", new Object[]{this, state});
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
            if (InstrumentAPI.support(iSurgeon2, "1444338657")) {
                iSurgeon2.surgeon$dispatch("1444338657", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1464075970")) {
            iSurgeon.surgeon$dispatch("1464075970", new Object[]{this, typedArray});
            return;
        }
        this.a.setEllipsize(TextUtils.TruncateAt.END);
        this.collapsedLines = typedArray.getInteger(1, 4);
        String string = typedArray.getString(0);
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        setText(string);
        setTextColor(typedArray.getColor(2, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR));
        try {
            setTextTypeface(Build.VERSION.SDK_INT >= 26 ? typedArray.getFont(3) : androidx.core.content.res.a.c(typedArray.getResourceId(3, 0), getContext()));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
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
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        setTextSize(typedArray.getDimensionPixelSize(4, getContext().getResources().getDimensionPixelSize(2131165586)));
        typedArray.recycle();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255301892")) {
            iSurgeon.surgeon$dispatch("-255301892", new Object[]{this});
        } else {
            this.b.setVisibility(8);
            this.c.setVisibility(8);
        }
    }

    public final void clipTextPadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140424114")) {
            iSurgeon.surgeon$dispatch("2140424114", new Object[]{this});
        } else {
            this.a.setPadding(0, 0, 0, 0);
        }
    }

    public final void collapse() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916603479")) {
            iSurgeon.surgeon$dispatch("1916603479", new Object[]{this});
        } else {
            if (!this.f || isCollapsed() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.COLLAPSED);
        }
    }

    public final void expand() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1476465142")) {
            iSurgeon.surgeon$dispatch("-1476465142", new Object[]{this});
        } else {
            if (!this.f || isExpanded() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.EXPANDED);
        }
    }

    public final int getCollapsedLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-919874565") ? ((Integer) iSurgeon.surgeon$dispatch("-919874565", new Object[]{this})).intValue() : this.collapsedLines;
    }

    @Nullable
    public final Integer getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691700420")) {
            return (Integer) iSurgeon.surgeon$dispatch("-691700420", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "-431756272") ? (b) iSurgeon.surgeon$dispatch("-431756272", new Object[]{this}) : this.stateChangeListener;
    }

    @NotNull
    public final CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1106240247") ? (CharSequence) iSurgeon.surgeon$dispatch("1106240247", new Object[]{this}) : this.text;
    }

    public final int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-405525481") ? ((Integer) iSurgeon.surgeon$dispatch("-405525481", new Object[]{this})).intValue() : this.textColor;
    }

    public final float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "588671634") ? ((Float) iSurgeon.surgeon$dispatch("588671634", new Object[]{this})).floatValue() : this.textSize;
    }

    @Nullable
    public final Typeface getTextTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "282829890") ? (Typeface) iSurgeon.surgeon$dispatch("282829890", new Object[]{this}) : this.textTypeface;
    }

    public final boolean isCollapsed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076749821")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1076749821", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.COLLAPSED;
    }

    public final boolean isExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458177403")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-458177403", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.EXPANDED;
    }

    @Override // com.aliexpress.android.moduleaisku.util.b0
    public boolean isLayoutStateCollapsible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "699283003") ? ((Boolean) iSurgeon.surgeon$dispatch("699283003", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // com.aliexpress.android.moduleaisku.util.b0
    public boolean isLayoutStateExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876463252") ? ((Boolean) iSurgeon.surgeon$dispatch("876463252", new Object[]{this})).booleanValue() : isExpanded();
    }

    public final void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17051255")) {
            iSurgeon.surgeon$dispatch("17051255", new Object[]{this});
        } else {
            setCurrentState(State.COLLAPSED);
            setText(InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void setCollapsedLines(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210066937")) {
            iSurgeon.surgeon$dispatch("-210066937", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.collapsedLines = i;
        }
    }

    public final void setStateChangeListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468467856")) {
            iSurgeon.surgeon$dispatch("-1468467856", new Object[]{this, bVar});
        } else {
            this.stateChangeListener = bVar;
        }
    }

    public final void setText(@NotNull CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025884795")) {
            iSurgeon.surgeon$dispatch("1025884795", new Object[]{this, charSequence});
            return;
        }
        kotlin.jvm.internal.i.f(charSequence, "value");
        this.text = charSequence;
        post(new e(this, charSequence, 0));
    }

    public final void setTextColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517801005")) {
            iSurgeon.surgeon$dispatch("-1517801005", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.textColor = i;
            this.a.setTextColor(i);
        }
    }

    public final void setTextSize(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979731050")) {
            iSurgeon.surgeon$dispatch("1979731050", new Object[]{this, Float.valueOf(f)});
        } else {
            this.textSize = f;
            this.a.setTextSize(0, f);
        }
    }

    public final void setTextTypeface(@Nullable Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892015558")) {
            iSurgeon.surgeon$dispatch("892015558", new Object[]{this, typeface});
        } else {
            this.textTypeface = typeface;
            this.a.setTypeface(typeface);
        }
    }

    public final void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551543024")) {
            iSurgeon.surgeon$dispatch("-551543024", new Object[]{this});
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
    public AISkuFoldableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AISkuFoldableTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuFoldableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.currentState = State.COLLAPSED;
        this.collapsedLines = 4;
        this.text = InitSecurityBridge.BLANK_STRING;
        this.textColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        this.textSize = com.aliexpress.service.utils.a.a(context, 14.0f);
        LayoutInflater.from(context).inflate(2131559896, (ViewGroup) this, true);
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107117196")) {
            iSurgeon.surgeon$dispatch("107117196", new Object[]{this});
        } else {
            textView.setOnClickListener(new ap0.a(this, 2));
        }
    }
}
