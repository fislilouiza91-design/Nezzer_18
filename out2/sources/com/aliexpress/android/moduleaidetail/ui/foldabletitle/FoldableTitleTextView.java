package com.aliexpress.android.moduleaidetail.ui.foldabletitle;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import av0.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.util.b0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002EFB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R0\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000f\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020,8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010:\u001a\u0002032\u0006\u0010-\u001a\u0002038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010;\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010!R\u0014\u0010<\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010!R\u0011\u0010=\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b=\u0010!R\u0011\u0010?\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b>\u0010\u0019R\u0011\u0010C\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/FoldableTitleTextView;", "Landroid/widget/RelativeLayout;", "Lcom/aliexpress/android/moduleaisku/util/b0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "oldw", "oldh", "Lkotlin/l;", "onSizeChanged", "(IIII)V", "onDetachedFromWindow", "()V", "onFinishInflate", "toggle", "e", "I", "getCollapsedLines", "()I", "setCollapsedLines", "(I)V", "collapsedLines", InitSecurityBridge.BLANK_STRING, "g", "Z", "getKeepExpanded", "()Z", "setKeepExpanded", "(Z)V", "keepExpanded", "Lkotlin/Function1;", "Lkv1/l;", "getOnExpandStateChanged", "()Lkv1/l;", "setOnExpandStateChanged", "(Lkv1/l;)V", "onExpandStateChanged", "Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/FoldableTitleTextView$State;", "value", "i", "Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/FoldableTitleTextView$State;", "setCurrentState", "(Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/FoldableTitleTextView$State;)V", "currentState", InitSecurityBridge.BLANK_STRING, "j", "Ljava/lang/CharSequence;", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", AEDetailRichTextBannerItem.TYPE_TEXT, "isLayoutStateCollapsible", "isLayoutStateExpanded", "isExpanded", "getTextLineHeight", "textLineHeight", "Landroid/text/TextPaint;", "getTextPaint", "()Landroid/text/TextPaint;", "textPaint", "Companion", "a", "State", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FoldableTitleTextView extends RelativeLayout implements b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEFAULT_COLLAPSED_LINES = 2;
    public TextView a;
    public View b;
    public View c;
    public FrameLayout d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int collapsedLines;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean keepExpanded;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public l<? super Boolean, kotlin.l> onExpandStateChanged;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public State currentState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public CharSequence text;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.pager.c k;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/FoldableTitleTextView$State;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum State {
        EXPANDED,
        COLLAPSED
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            iArr[State.EXPANDED.ordinal()] = 1;
            iArr[State.COLLAPSED.ordinal()] = 2;
            a = iArr;
        }
    }

    public static final class c extends ShapeDrawable.ShaderFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        @NotNull
        public final Shader resize(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1728264270") ? (Shader) iSurgeon.surgeon$dispatch("1728264270", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}) : new LinearGradient(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, i, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 0, -1, Shader.TileMode.CLAMP);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldableTitleTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(FoldableTitleTextView foldableTitleTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15061999")) {
            iSurgeon.surgeon$dispatch("15061999", new Object[]{foldableTitleTextView});
        } else {
            foldableTitleTextView.d(foldableTitleTextView.text);
        }
    }

    public static void b(FoldableTitleTextView foldableTitleTextView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603108554")) {
            iSurgeon.surgeon$dispatch("-1603108554", new Object[]{foldableTitleTextView, view});
        } else if (foldableTitleTextView.f && foldableTitleTextView.currentState == State.COLLAPSED) {
            foldableTitleTextView.toggle();
        }
    }

    private final void setCurrentState(State state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134754832")) {
            iSurgeon.surgeon$dispatch("-1134754832", new Object[]{this, state});
            return;
        }
        this.currentState = state;
        int i = b.a[state.ordinal()];
        if (i == 1) {
            TextView textView = this.a;
            if (textView == null) {
                i.o("tvText");
                throw null;
            }
            textView.setMaxLines(Integer.MAX_VALUE);
            TextView textView2 = this.a;
            if (textView2 == null) {
                i.o("tvText");
                throw null;
            }
            textView2.setEllipsize(null);
            c();
            return;
        }
        if (i != 2) {
            return;
        }
        TextView textView3 = this.a;
        if (textView3 == null) {
            i.o("tvText");
            throw null;
        }
        textView3.setMaxLines(this.collapsedLines);
        TextView textView4 = this.a;
        if (textView4 == null) {
            i.o("tvText");
            throw null;
        }
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "965006306")) {
            iSurgeon2.surgeon$dispatch("965006306", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        } else {
            i.o("expandContainer");
            throw null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-734634243")) {
            iSurgeon.surgeon$dispatch("-734634243", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        } else {
            i.o("expandContainer");
            throw null;
        }
    }

    public final void d(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966692979")) {
            iSurgeon.surgeon$dispatch("1966692979", new Object[]{this, charSequence});
            return;
        }
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        if (width <= 0) {
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            i.o("tvText");
            throw null;
        }
        textView.setMaxLines(Integer.MAX_VALUE);
        TextView textView2 = this.a;
        if (textView2 == null) {
            i.o("tvText");
            throw null;
        }
        textView2.setEllipsize(null);
        TextView textView3 = this.a;
        if (textView3 == null) {
            i.o("tvText");
            throw null;
        }
        textView3.setText(charSequence);
        TextView textView4 = this.a;
        if (textView4 == null) {
            i.o("tvText");
            throw null;
        }
        TextPaint paint = textView4.getPaint();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        TextView textView5 = this.a;
        if (textView5 == null) {
            i.o("tvText");
            throw null;
        }
        float lineSpacingMultiplier = textView5.getLineSpacingMultiplier();
        TextView textView6 = this.a;
        if (textView6 == null) {
            i.o("tvText");
            throw null;
        }
        float lineSpacingExtra = textView6.getLineSpacingExtra();
        TextView textView7 = this.a;
        if (textView7 == null) {
            i.o("tvText");
            throw null;
        }
        boolean z = new StaticLayout(charSequence, paint, width, alignment, lineSpacingMultiplier, lineSpacingExtra, textView7.getIncludeFontPadding()).getLineCount() > this.collapsedLines;
        this.f = z;
        boolean z2 = this.keepExpanded && z;
        if (!z || charSequence == null || charSequence.length() == 0) {
            c();
            return;
        }
        if (z2) {
            TextView textView8 = this.a;
            if (textView8 == null) {
                i.o("tvText");
                throw null;
            }
            textView8.setMaxLines(Integer.MAX_VALUE);
            TextView textView9 = this.a;
            if (textView9 == null) {
                i.o("tvText");
                throw null;
            }
            textView9.setEllipsize(null);
            setCurrentState(State.EXPANDED);
            return;
        }
        TextView textView10 = this.a;
        if (textView10 == null) {
            i.o("tvText");
            throw null;
        }
        textView10.setMaxLines(this.collapsedLines);
        TextView textView11 = this.a;
        if (textView11 == null) {
            i.o("tvText");
            throw null;
        }
        textView11.setEllipsize(TextUtils.TruncateAt.END);
        setCurrentState(State.COLLAPSED);
    }

    public final int getCollapsedLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1400691738") ? ((Integer) iSurgeon.surgeon$dispatch("1400691738", new Object[]{this})).intValue() : this.collapsedLines;
    }

    public final boolean getKeepExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1655071349") ? ((Boolean) iSurgeon.surgeon$dispatch("1655071349", new Object[]{this})).booleanValue() : this.keepExpanded;
    }

    @Nullable
    public final l<Boolean, kotlin.l> getOnExpandStateChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "547900873") ? (l) iSurgeon.surgeon$dispatch("547900873", new Object[]{this}) : this.onExpandStateChanged;
    }

    @NotNull
    public final CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "191317304") ? (CharSequence) iSurgeon.surgeon$dispatch("191317304", new Object[]{this}) : this.text;
    }

    public final int getTextLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458616250")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1458616250", new Object[]{this})).intValue();
        }
        TextView textView = this.a;
        if (textView == null) {
            return 0;
        }
        if (textView != null) {
            return textView.getLineHeight();
        }
        i.o("tvText");
        throw null;
    }

    @NotNull
    public final TextPaint getTextPaint() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1389795316")) {
            return (TextPaint) iSurgeon.surgeon$dispatch("-1389795316", new Object[]{this});
        }
        TextView textView = this.a;
        if (textView == null) {
            i.o("tvText");
            throw null;
        }
        TextPaint paint = textView.getPaint();
        i.e(paint, "tvText.paint");
        return paint;
    }

    public final boolean isExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "267718982")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("267718982", new Object[]{this})).booleanValue();
        }
        return this.currentState == State.EXPANDED;
    }

    @Override // com.aliexpress.android.moduleaisku.util.b0
    public boolean isLayoutStateCollapsible() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "803773756") ? ((Boolean) iSurgeon.surgeon$dispatch("803773756", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // com.aliexpress.android.moduleaisku.util.b0
    public boolean isLayoutStateExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1602247373") ? ((Boolean) iSurgeon.surgeon$dispatch("-1602247373", new Object[]{this})).booleanValue() : isExpanded();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910103226")) {
            iSurgeon.surgeon$dispatch("910103226", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            removeCallbacks(this.k);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287996496")) {
            iSurgeon.surgeon$dispatch("287996496", new Object[]{this});
            return;
        }
        super.onFinishInflate();
        View viewFindViewById = findViewById(2131367403);
        i.e(viewFindViewById, "findViewById(R.id.tv_foldable_title)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363314);
        i.e(viewFindViewById2, "findViewById(R.id.expand_container)");
        this.d = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131368230);
        i.e(viewFindViewById3, "findViewById(R.id.v_foldable_gradient)");
        this.b = viewFindViewById3;
        View viewFindViewById4 = findViewById(2131364235);
        i.e(viewFindViewById4, "findViewById(R.id.iv_foldable_arrow)");
        this.c = viewFindViewById4;
        View view = this.b;
        if (view == null) {
            i.o("viewGradient");
            throw null;
        }
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setShaderFactory(new c());
        view.setBackground(paintDrawable);
        TextView textView = this.a;
        if (textView != null) {
            textView.setOnClickListener(new q(this, 1));
        } else {
            i.o("tvText");
            throw null;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841228401")) {
            iSurgeon.surgeon$dispatch("841228401", new Object[]{this, Integer.valueOf(w), Integer.valueOf(h), Integer.valueOf(oldw), Integer.valueOf(oldh)});
            return;
        }
        super.onSizeChanged(w, h, oldw, oldh);
        if (w <= 0 || oldw != 0 || this.text.length() <= 0) {
            return;
        }
        d(this.text);
    }

    public final void setCollapsedLines(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286955576")) {
            iSurgeon.surgeon$dispatch("-1286955576", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.collapsedLines = i;
        }
    }

    public final void setKeepExpanded(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776077937")) {
            iSurgeon.surgeon$dispatch("-1776077937", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.keepExpanded = z;
        }
    }

    public final void setOnExpandStateChanged(@Nullable l<? super Boolean, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156063597")) {
            iSurgeon.surgeon$dispatch("1156063597", new Object[]{this, lVar});
        } else {
            this.onExpandStateChanged = lVar;
        }
    }

    public final void setText(@NotNull CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566922662")) {
            iSurgeon.surgeon$dispatch("-1566922662", new Object[]{this, charSequence});
            return;
        }
        i.f(charSequence, "value");
        this.text = charSequence;
        com.aliexpress.android.aesearch.recommend.module.pager.c cVar = this.k;
        removeCallbacks(cVar);
        post(cVar);
    }

    public final void toggle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371343791")) {
            iSurgeon.surgeon$dispatch("-1371343791", new Object[]{this});
            return;
        }
        State state = this.currentState;
        State state2 = State.EXPANDED;
        if (state == state2) {
            return;
        }
        setCurrentState(state2);
        this.keepExpanded = true;
        l<? super Boolean, kotlin.l> lVar = this.onExpandStateChanged;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldableTitleTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ FoldableTitleTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldableTitleTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.collapsedLines = 2;
        this.currentState = State.COLLAPSED;
        this.text = InitSecurityBridge.BLANK_STRING;
        this.k = new com.aliexpress.android.aesearch.recommend.module.pager.c(this, 1);
    }
}
