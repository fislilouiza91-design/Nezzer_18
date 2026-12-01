package com.aliexpress.module.smart.sku.ui.view;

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
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 N2\u00020\u0001:\u0003OPQB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010,\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u00104\u001a\u00020-2\u0006\u0010 \u001a\u00020-8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00108\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010'\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R.\u0010@\u001a\u0004\u0018\u0001092\b\u0010 \u001a\u0004\u0018\u0001098\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010H\u001a\u00020A2\u0006\u0010 \u001a\u00020A8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0011\u0010J\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bL\u0010KR\u0011\u0010M\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bM\u0010K¨\u0006R"}, d2 = {"Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "reset", "()V", "clipTextPadding", "toggle", "expand", "collapse", "getLineHeight", "()Ljava/lang/Integer;", "Landroid/content/res/TypedArray;", "typedArray", "setTypeArray", "(Landroid/content/res/TypedArray;)V", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$b;", "d", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$b;", "getStateChangeListener", "()Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$b;", "setStateChangeListener", "(Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$b;)V", "stateChangeListener", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$State;", "value", "e", "Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$State;", "setCurrentState", "(Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$State;)V", "currentState", "g", "I", "getCollapsedLines", "()I", "setCollapsedLines", "(I)V", "collapsedLines", "", "h", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "text", "i", "getTextColor", "setTextColor", "textColor", "Landroid/graphics/Typeface;", "j", "Landroid/graphics/Typeface;", "getTextTypeface", "()Landroid/graphics/Typeface;", "setTextTypeface", "(Landroid/graphics/Typeface;)V", "textTypeface", "", "k", "F", "getTextSize", "()F", "setTextSize", "(F)V", "textSize", "", "isCollapsible", "()Z", "isExpanded", "isCollapsed", "Companion", "a", "b", "State", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
public final class FoldableTextView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_MAX_LINES = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f38359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f38360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f38361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b stateChangeListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public State currentState;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38364f;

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
    public HashMap f38370l;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/module/smart/sku/ui/view/FoldableTextView$State;", "", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "module-smart-sku_release"}, k = 1, mv = {1, 4, 1})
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
        public final /* synthetic */ CharSequence f38372b;

        public c(CharSequence charSequence) {
            this.f38372b = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "334695732")) {
                iSurgeon.surgeon$dispatch("334695732", new Object[]{this});
            } else {
                FoldableTextView.access$updateText(FoldableTextView.this, this.f38372b);
            }
        }
    }

    @JvmOverloads
    public FoldableTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    public static final void access$updateText(FoldableTextView foldableTextView, CharSequence charSequence) {
        foldableTextView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703526733")) {
            iSurgeon.surgeon$dispatch("703526733", new Object[]{foldableTextView, charSequence});
            return;
        }
        int width = (foldableTextView.getWidth() - foldableTextView.getPaddingLeft()) - foldableTextView.getPaddingRight();
        if (width < 0) {
            return;
        }
        TextView textView = foldableTextView.f38359a;
        textView.setMaxLines(Integer.MAX_VALUE);
        textView.setText(charSequence);
        boolean z12 = new StaticLayout(charSequence, textView.getPaint(), width, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding()).getLineCount() > foldableTextView.collapsedLines;
        foldableTextView.f38364f = z12;
        if (!z12 || foldableTextView.isExpanded() || charSequence == null || charSequence.length() == 0) {
            foldableTextView.a();
            return;
        }
        textView.setMaxLines(foldableTextView.collapsedLines);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-453651652")) {
            iSurgeon2.surgeon$dispatch("-453651652", new Object[]{foldableTextView});
        } else {
            foldableTextView.f38360b.setVisibility(0);
            foldableTextView.f38361c.setVisibility(0);
        }
    }

    private final void setCurrentState(State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093926069")) {
            iSurgeon.surgeon$dispatch("-2093926069", new Object[]{this, state});
            return;
        }
        this.currentState = state;
        int i12 = e.f38487a[state.ordinal()];
        TextView textView = this.f38359a;
        if (i12 == 1) {
            textView.setMaxLines(Integer.MAX_VALUE);
            a();
        } else if (i12 == 2) {
            textView.setMaxLines(this.collapsedLines);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-453651652")) {
                iSurgeon2.surgeon$dispatch("-453651652", new Object[]{this});
            } else {
                this.f38360b.setVisibility(0);
                this.f38361c.setVisibility(0);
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
        if (InstrumentAPI.support(iSurgeon, "-771704931")) {
            iSurgeon.surgeon$dispatch("-771704931", new Object[]{this, typedArray});
            return;
        }
        this.f38359a.setEllipsize(TextUtils.TruncateAt.END);
        this.collapsedLines = typedArray.getInteger(1, 4);
        String string = typedArray.getString(0);
        if (string == null) {
            string = "";
        }
        setText(string);
        setTextColor(typedArray.getColor(2, -16777216));
        try {
            setTextTypeface(Build.VERSION.SDK_INT >= 26 ? typedArray.getFont(3) : androidx.core.content.res.a.c(typedArray.getResourceId(3, 0), getContext()));
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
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
        } catch (Throwable th3) {
            Result.m197constructorimpl(kotlin.g.a(th3));
        }
        Context context2 = getContext();
        kotlin.jvm.internal.i.e(context2, "context");
        setTextSize(typedArray.getDimensionPixelSize(4, context2.getResources().getDimensionPixelSize(2131165586)));
        typedArray.recycle();
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-841789748")) {
            iSurgeon.surgeon$dispatch("-841789748", new Object[]{this});
            return;
        }
        HashMap map = this.f38370l;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1632306106")) {
            return (View) iSurgeon.surgeon$dispatch("-1632306106", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f38370l == null) {
            this.f38370l = new HashMap();
        }
        View view = (View) this.f38370l.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f38370l.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2141675095")) {
            iSurgeon.surgeon$dispatch("2141675095", new Object[]{this});
        } else {
            this.f38360b.setVisibility(8);
            this.f38361c.setVisibility(8);
        }
    }

    public final void clipTextPadding() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832272631")) {
            iSurgeon.surgeon$dispatch("832272631", new Object[]{this});
        } else {
            this.f38359a.setPadding(0, 0, 0, 0);
        }
    }

    public final void collapse() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157978290")) {
            iSurgeon.surgeon$dispatch("157978290", new Object[]{this});
        } else {
            if (!this.f38364f || isCollapsed() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.COLLAPSED);
        }
    }

    public final void expand() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909410597")) {
            iSurgeon.surgeon$dispatch("1909410597", new Object[]{this});
        } else {
            if (!this.f38364f || isExpanded() || this.text.length() == 0) {
                return;
            }
            setCurrentState(State.EXPANDED);
        }
    }

    public final int getCollapsedLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "371968000") ? ((Integer) iSurgeon.surgeon$dispatch("371968000", new Object[]{this})).intValue() : this.collapsedLines;
    }

    @Nullable
    public final Integer getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602700671")) {
            return (Integer) iSurgeon.surgeon$dispatch("-602700671", new Object[]{this});
        }
        TextView textView = this.f38359a;
        if (textView != null) {
            return Integer.valueOf(textView.getLineHeight());
        }
        return null;
    }

    @Nullable
    public final b getStateChangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1223072203") ? (b) iSurgeon.surgeon$dispatch("1223072203", new Object[]{this}) : this.stateChangeListener;
    }

    @NotNull
    public final CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "416374546") ? (CharSequence) iSurgeon.surgeon$dispatch("416374546", new Object[]{this}) : this.text;
    }

    public final int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1299384562") ? ((Integer) iSurgeon.surgeon$dispatch("1299384562", new Object[]{this})).intValue() : this.textColor;
    }

    public final float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-603257257") ? ((Float) iSurgeon.surgeon$dispatch("-603257257", new Object[]{this})).floatValue() : this.textSize;
    }

    @Nullable
    public final Typeface getTextTypeface() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1355736761") ? (Typeface) iSurgeon.surgeon$dispatch("-1355736761", new Object[]{this}) : this.textTypeface;
    }

    public final boolean isCollapsed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115179070")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-115179070", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.COLLAPSED;
    }

    public final boolean isCollapsible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "244392751") ? ((Boolean) iSurgeon.surgeon$dispatch("244392751", new Object[]{this})).booleanValue() : this.f38364f;
    }

    public final boolean isExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720130592")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1720130592", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.EXPANDED;
    }

    public final void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982105604")) {
            iSurgeon.surgeon$dispatch("-982105604", new Object[]{this});
        } else {
            setCurrentState(State.COLLAPSED);
            setText("");
        }
    }

    public final void setCollapsedLines(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182346914")) {
            iSurgeon.surgeon$dispatch("1182346914", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.collapsedLines = i12;
        }
    }

    public final void setStateChangeListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996459455")) {
            iSurgeon.surgeon$dispatch("-1996459455", new Object[]{this, bVar});
        } else {
            this.stateChangeListener = bVar;
        }
    }

    public final void setText(@NotNull CharSequence value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114884544")) {
            iSurgeon.surgeon$dispatch("1114884544", new Object[]{this, value});
            return;
        }
        kotlin.jvm.internal.i.f(value, "value");
        this.text = value;
        post(new c(value));
    }

    public final void setTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205197224")) {
            iSurgeon.surgeon$dispatch("-205197224", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.textColor = i12;
            this.f38359a.setTextColor(i12);
        }
    }

    public final void setTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610326203")) {
            iSurgeon.surgeon$dispatch("-610326203", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.textSize = f12;
            this.f38359a.setTextSize(0, f12);
        }
    }

    public final void setTextTypeface(@Nullable Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636056929")) {
            iSurgeon.surgeon$dispatch("1636056929", new Object[]{this, typeface});
        } else {
            this.textTypeface = typeface;
            this.f38359a.setTypeface(typeface);
        }
    }

    public final void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460634581")) {
            iSurgeon.surgeon$dispatch("-1460634581", new Object[]{this});
            return;
        }
        int i12 = e.f38488b[this.currentState.ordinal()];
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
    public FoldableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FoldableTextView(Context context, AttributeSet attributeSet, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        kotlin.jvm.internal.i.f(context, "context");
        this.currentState = State.COLLAPSED;
        this.collapsedLines = 4;
        this.text = "";
        this.textColor = -16777216;
        this.textSize = com.aliexpress.service.utils.a.a(context, 14.0f);
        LayoutInflater.from(context).inflate(2131559896, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367670);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.tv_origin_text)");
        TextView textView = (TextView) viewFindViewById;
        this.f38359a = textView;
        View viewFindViewById2 = findViewById(2131368369);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.view_gradient)");
        this.f38360b = viewFindViewById2;
        View viewFindViewById3 = findViewById(2131364173);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.iv_collapse)");
        this.f38361c = viewFindViewById3;
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25033i1, i12, 0);
        kotlin.jvm.internal.i.e(typedArray, "typedArray");
        setTypeArray(typedArray);
        if (com.aliexpress.service.utils.a.p(textView.getContext())) {
            textView.setGravity(5);
            viewFindViewById2.setRotation(180.0f);
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59021713")) {
            iSurgeon.surgeon$dispatch("59021713", new Object[]{this});
        } else {
            textView.setOnClickListener(new f(this));
        }
    }
}
