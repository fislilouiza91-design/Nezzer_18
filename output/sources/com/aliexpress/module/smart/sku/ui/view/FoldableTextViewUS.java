package com.aliexpress.module.smart.sku.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Px;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 M2\u00020\u0001:\u0003NOPB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00103\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R.\u0010?\u001a\u0004\u0018\u0001082\b\u0010\u001f\u001a\u0004\u0018\u0001088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010G\u001a\u00020@2\u0006\u0010\u001f\u001a\u00020@8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0011\u0010I\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010K\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bK\u0010JR\u0011\u0010L\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bL\u0010J¨\u0006Q"}, d2 = {"Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "onFinishInflate", "()V", "toggle", "expand", "collapse", "getLineHeight", "()Ljava/lang/Integer;", "Landroid/content/res/TypedArray;", "typedArray", "setTypeArray", "(Landroid/content/res/TypedArray;)V", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$b;", "d", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$b;", "getStateChangeListener", "()Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$b;", "setStateChangeListener", "(Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$b;)V", "stateChangeListener", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$State;", "value", "e", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$State;", "setCurrentState", "(Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$State;)V", "currentState", "g", "I", "getCollapsedLines", "()I", "setCollapsedLines", "(I)V", "collapsedLines", "", "h", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "text", "i", "getTextColor", "setTextColor", "textColor", "Landroid/graphics/Typeface;", "j", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "textTypeface", "", "k", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "", "isCollapsible", "()Z", "isExpanded", "isCollapsed", "Companion", "a", "b", "State", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
public final class FoldableTextViewUS extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_MAX_LINES = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f38373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f38374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f38375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b stateChangeListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public State currentState;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int collapsedLines;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public CharSequence text;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public Typeface textTypeface;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Px
    public float textSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f38384l;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextViewUS$State;", "", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
    public enum State {
        EXPANDED,
        COLLAPSED
    }

    public interface b {
        void a(@NotNull State state);
    }

    public static final class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CharSequence f38386b;

        public c(CharSequence charSequence) {
            this.f38386b = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-60966890")) {
                iSurgeon.surgeon$dispatch("-60966890", new Object[]{this});
            } else {
                FoldableTextViewUS.access$updateText(FoldableTextViewUS.this, this.f38386b);
            }
        }
    }

    @JvmOverloads
    public FoldableTextViewUS(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    public static final void access$updateText(FoldableTextViewUS foldableTextViewUS, CharSequence charSequence) {
        foldableTextViewUS.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172333521")) {
            iSurgeon.surgeon$dispatch("-1172333521", new Object[]{foldableTextViewUS, charSequence});
            return;
        }
        int width = (foldableTextViewUS.getWidth() - foldableTextViewUS.getPaddingLeft()) - foldableTextViewUS.getPaddingRight();
        if (width < 0) {
            return;
        }
        TextView textView = foldableTextViewUS.f38373a;
        textView.setMaxLines(Integer.MAX_VALUE);
        textView.setText(charSequence);
        foldableTextViewUS.f38378f = new StaticLayout(charSequence, textView.getPaint(), width, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding()).getLineCount() > foldableTextViewUS.collapsedLines;
        try {
            textView.getViewTreeObserver().addOnGlobalLayoutListener(new i(foldableTextViewUS, charSequence));
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        if (!foldableTextViewUS.f38378f || foldableTextViewUS.isExpanded() || charSequence == null || charSequence.length() == 0) {
            foldableTextViewUS.a();
            return;
        }
        textView.setMaxLines(foldableTextViewUS.collapsedLines);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-327594850")) {
            iSurgeon2.surgeon$dispatch("-327594850", new Object[]{foldableTextViewUS});
        } else {
            foldableTextViewUS.f38374b.setVisibility(0);
            foldableTextViewUS.f38375c.setVisibility(0);
        }
    }

    private final void setCurrentState(State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834244277")) {
            iSurgeon.surgeon$dispatch("-1834244277", new Object[]{this, state});
            return;
        }
        this.currentState = state;
        int i12 = g.f38490a[state.ordinal()];
        TextView textView = this.f38373a;
        if (i12 == 1) {
            textView.setMaxLines(Integer.MAX_VALUE);
            a();
        } else if (i12 == 2) {
            textView.setMaxLines(this.collapsedLines);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-327594850")) {
                iSurgeon2.surgeon$dispatch("-327594850", new Object[]{this});
            } else {
                this.f38374b.setVisibility(0);
                this.f38375c.setVisibility(0);
            }
        }
        b bVar = this.stateChangeListener;
        if (bVar != null) {
            bVar.a(state);
        }
    }

    private final void setTypeArray(TypedArray typedArray) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627430913")) {
            iSurgeon.surgeon$dispatch("-627430913", new Object[]{this, typedArray});
            return;
        }
        this.collapsedLines = typedArray.getInteger(1, 4);
        String string = typedArray.getString(0);
        if (string == null) {
            string = "";
        }
        setText(string);
        setTextColor(typedArray.getColor(2, -16777216));
        try {
            v7.a.C1013a c1013a = v7.a.f71345c;
            Context context = getContext();
            kotlin.jvm.internal.i.e(context, "context");
            c1013a.getClass();
            Typeface typefaceC = v7.a.C1013a.c(context);
            if (typefaceC != null) {
                setTextTypeface(typefaceC);
                lVar = kotlin.l.f58020a;
            } else {
                lVar = null;
            }
            Result.m197constructorimpl(lVar);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Context context2 = getContext();
        kotlin.jvm.internal.i.e(context2, "context");
        setTextSize(typedArray.getDimensionPixelSize(4, context2.getResources().getDimensionPixelSize(2131165586)));
        typedArray.recycle();
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002093654")) {
            iSurgeon.surgeon$dispatch("-1002093654", new Object[]{this});
            return;
        }
        HashMap map = this.f38384l;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082140072")) {
            return (View) iSurgeon.surgeon$dispatch("2082140072", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f38384l == null) {
            this.f38384l = new HashMap();
        }
        View view = (View) this.f38384l.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f38384l.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2027235399")) {
            iSurgeon.surgeon$dispatch("-2027235399", new Object[]{this});
        } else {
            this.f38374b.setVisibility(8);
            this.f38375c.setVisibility(8);
        }
    }

    public final void collapse() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521762284")) {
            iSurgeon.surgeon$dispatch("-521762284", new Object[]{this});
        } else {
            if (!this.f38378f || isCollapsed() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.COLLAPSED);
        }
    }

    public final void expand() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787382009")) {
            iSurgeon.surgeon$dispatch("-1787382009", new Object[]{this});
        } else {
            if (!this.f38378f || isExpanded() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.EXPANDED);
        }
    }

    public final int getCollapsedLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-15238434") ? ((Integer) iSurgeon.surgeon$dispatch("-15238434", new Object[]{this})).intValue() : this.collapsedLines;
    }

    @Nullable
    public final Integer getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907683105")) {
            return (Integer) iSurgeon.surgeon$dispatch("-907683105", new Object[]{this});
        }
        TextView textView = this.f38373a;
        if (textView != null) {
            return Integer.valueOf(textView.getLineHeight());
        }
        return null;
    }

    @Nullable
    public final b getStateChangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1062667595") ? (b) iSurgeon.surgeon$dispatch("1062667595", new Object[]{this}) : this.stateChangeListener;
    }

    @NotNull
    public final CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1514915060") ? (CharSequence) iSurgeon.surgeon$dispatch("1514915060", new Object[]{this}) : this.text;
    }

    public final int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-975273132") ? ((Integer) iSurgeon.surgeon$dispatch("-975273132", new Object[]{this})).intValue() : this.textColor;
    }

    public final float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "16103349") ? ((Float) iSurgeon.surgeon$dispatch("16103349", new Object[]{this})).floatValue() : this.textSize;
    }

    @Nullable
    public final Typeface getTextTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2122945061") ? (Typeface) iSurgeon.surgeon$dispatch("2122945061", new Object[]{this}) : this.textTypeface;
    }

    public final boolean isCollapsed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504181536")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("504181536", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.COLLAPSED;
    }

    public final boolean isCollapsible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1550519027") ? ((Boolean) iSurgeon.surgeon$dispatch("-1550519027", new Object[]{this})).booleanValue() : this.f38378f;
    }

    public final boolean isExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324467970")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1324467970", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.EXPANDED;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307889644")) {
            iSurgeon.surgeon$dispatch("-307889644", new Object[]{this});
            return;
        }
        super.onFinishInflate();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-101282193")) {
            iSurgeon2.surgeon$dispatch("-101282193", new Object[]{this});
        } else {
            this.f38375c.setOnClickListener(new h(this));
        }
    }

    public final void setCollapsedLines(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063849348")) {
            iSurgeon.surgeon$dispatch("2063849348", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.collapsedLines = i12;
        }
    }

    public final void setStateChangeListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357086203")) {
            iSurgeon.surgeon$dispatch("-1357086203", new Object[]{this, bVar});
        } else {
            this.stateChangeListener = bVar;
        }
    }

    public final void setText(@NotNull CharSequence value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809902110")) {
            iSurgeon.surgeon$dispatch("809902110", new Object[]{this, value});
            return;
        }
        kotlin.jvm.internal.i.f(value, "value");
        this.text = value;
        post(new c(value));
    }

    public final void setTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000109002")) {
            iSurgeon.surgeon$dispatch("-2000109002", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.textColor = i12;
            this.f38373a.setTextColor(i12);
        }
    }

    public final void setTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409983399")) {
            iSurgeon.surgeon$dispatch("1409983399", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.textSize = f12;
            this.f38373a.setTextSize(0, f12);
        }
    }

    public final void setTextTypeface(@Nullable Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101011011")) {
            iSurgeon.surgeon$dispatch("2101011011", new Object[]{this, typeface});
        } else {
            this.textTypeface = typeface;
            this.f38373a.setTypeface(typeface);
        }
    }

    public final void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862459891")) {
            iSurgeon.surgeon$dispatch("-862459891", new Object[]{this});
            return;
        }
        int i12 = g.f38491b[this.currentState.ordinal()];
        if (i12 == 1) {
            expand();
        } else {
            if (i12 != 2) {
                return;
            }
            collapse();
        }
    }

    @JvmOverloads
    public FoldableTextViewUS(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FoldableTextViewUS(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldableTextViewUS(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        kotlin.jvm.internal.i.f(context, "context");
        this.currentState = State.COLLAPSED;
        this.collapsedLines = 4;
        this.text = "";
        this.textColor = -16777216;
        this.textSize = com.aliexpress.service.utils.a.a(context, 14.0f);
        LayoutInflater.from(context).inflate(2131559897, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367670);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_origin_text)");
        TextView textView = (TextView) viewFindViewById;
        this.f38373a = textView;
        View viewFindViewById2 = findViewById(2131368369);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.view_gradient)");
        this.f38374b = viewFindViewById2;
        View viewFindViewById3 = findViewById(2131364173);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.iv_collapse)");
        this.f38375c = viewFindViewById3;
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25033i1, i12, 0);
        kotlin.jvm.internal.i.e(typedArray, "typedArray");
        setTypeArray(typedArray);
        if (com.aliexpress.service.utils.a.p(textView.getContext())) {
            textView.setGravity(5);
            viewFindViewById2.setRotation(180.0f);
        }
    }
}
