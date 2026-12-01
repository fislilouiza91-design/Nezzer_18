package com.aliexpress.android.aehome.modules.topBar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.Space;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.TopBarItemType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/ui/TopBarContainerView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Llw/i;", "state", "Llw/g;", "floor", "Lkotlin/l;", "renderState", "(Llw/i;Llw/g;)V", "Lvv/e;", "theme", "applyTheme", "(Lvv/e;)V", "Landroid/view/View;", "view", "attachZipEntry", "(Landroid/view/View;)V", "detachZipEntry", "()V", "currentZipEntryView$ae_home_harness_release", "()Landroid/view/View;", "currentZipEntryView", "Lcom/aliexpress/android/aehome/modules/topBar/ui/LogoEntryView;", "a", "Lcom/aliexpress/android/aehome/modules/topBar/ui/LogoEntryView;", "getLogoView", "()Lcom/aliexpress/android/aehome/modules/topBar/ui/LogoEntryView;", "logoView", "Lcom/aliexpress/android/aehome/modules/topBar/ui/CoinEntryView;", "b", "Lcom/aliexpress/android/aehome/modules/topBar/ui/CoinEntryView;", "getCoinView", "()Lcom/aliexpress/android/aehome/modules/topBar/ui/CoinEntryView;", "coinView", "Lcom/aliexpress/android/aehome/modules/topBar/ui/PigEntryView;", "c", "Lcom/aliexpress/android/aehome/modules/topBar/ui/PigEntryView;", "getPigView", "()Lcom/aliexpress/android/aehome/modules/topBar/ui/PigEntryView;", "pigView", "Lcom/aliexpress/android/aehome/modules/topBar/ui/MessageEntryView;", "d", "Lcom/aliexpress/android/aehome/modules/topBar/ui/MessageEntryView;", "getMessageView", "()Lcom/aliexpress/android/aehome/modules/topBar/ui/MessageEntryView;", "messageView", "Companion", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TopBarContainerView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final int EDGE_MARGIN_DP = 16;
    public static final int ITEM_GAP_DP = 16;
    public static final int ITEM_SECTION_MARGIN_DP = 8;
    public static final int LOGO_SIZE_DP = 44;
    public static final int MESSAGE_MARGIN_END_DP = 8;
    public static final int MESSAGE_MARGIN_START_DP = 8;
    public static final int MESSAGE_SIZE_DP = 40;
    public static final int ZIP_SLOT_MARGIN_DP = 4;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LogoEntryView logoView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoinEntryView coinView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final PigEntryView pigView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MessageEntryView messageView;

    @NotNull
    public final LinearLayout e;

    @NotNull
    public final LinearLayout f;

    @Nullable
    public View g;

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.topBar.ui.TopBarContainerView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopBarContainerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public final void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599565952")) {
            iSurgeon.surgeon$dispatch("-599565952", new Object[]{this, view});
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        LinearLayout linearLayout = this.e;
        boolean z = linearLayout.getChildCount() == 0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams != null ? layoutParams.width : -2, layoutParams != null ? layoutParams.height : -2);
        if (!z) {
            layoutParams2.setMarginStart(b(16));
        }
        layoutParams2.gravity = 16;
        linearLayout.addView(view, layoutParams2);
    }

    public final void applyTheme(@NotNull vv.e theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525417628")) {
            iSurgeon.surgeon$dispatch("525417628", new Object[]{this, theme});
            return;
        }
        i.f(theme, "theme");
        this.logoView.applyTheme(theme);
        this.coinView.applyTheme(theme);
        this.pigView.applyTheme(theme);
        this.messageView.applyTheme(theme);
    }

    public final void attachZipEntry(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852718014")) {
            iSurgeon.surgeon$dispatch("852718014", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        detachZipEntry();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        LinearLayout linearLayout = this.f;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        l lVar = l.a;
        linearLayout.addView(view, layoutParams);
        this.g = view;
        linearLayout.setVisibility(0);
    }

    public final int b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "802532792") ? ((Integer) iSurgeon.surgeon$dispatch("802532792", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Nullable
    public final View currentZipEntryView$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1189187356") ? (View) iSurgeon.surgeon$dispatch("-1189187356", new Object[]{this}) : this.g;
    }

    public final void detachZipEntry() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1378021242")) {
            iSurgeon.surgeon$dispatch("-1378021242", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f;
        linearLayout.removeAllViews();
        this.g = null;
        linearLayout.setVisibility(8);
    }

    @NotNull
    public final CoinEntryView getCoinView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1411436306") ? (CoinEntryView) iSurgeon.surgeon$dispatch("-1411436306", new Object[]{this}) : this.coinView;
    }

    @NotNull
    public final LogoEntryView getLogoView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1809790802") ? (LogoEntryView) iSurgeon.surgeon$dispatch("-1809790802", new Object[]{this}) : this.logoView;
    }

    @NotNull
    public final MessageEntryView getMessageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739825390") ? (MessageEntryView) iSurgeon.surgeon$dispatch("-1739825390", new Object[]{this}) : this.messageView;
    }

    @NotNull
    public final PigEntryView getPigView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1279467488") ? (PigEntryView) iSurgeon.surgeon$dispatch("1279467488", new Object[]{this}) : this.pigView;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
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
    public final void renderState(@NotNull lw.i state, @Nullable lw.g floor) {
        ViewParent parent;
        ViewGroup viewGroup;
        List<lw.h> listE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503426524")) {
            iSurgeon.surgeon$dispatch("503426524", new Object[]{this, state, floor});
            return;
        }
        i.f(state, "state");
        this.logoView.render(state);
        PigEntryView pigEntryView = this.pigView;
        if (floor == null || (listE = floor.e()) == null) {
            parent = pigEntryView.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(pigEntryView);
            }
        } else {
            List<lw.h> list = listE;
            if ((list instanceof Collection) && list.isEmpty()) {
                parent = pigEntryView.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(pigEntryView);
                }
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((lw.h) it.next()).d() == TopBarItemType.PIG) {
                        if (pigEntryView.getParent() == null) {
                            a(pigEntryView);
                        }
                    }
                }
                parent = pigEntryView.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(pigEntryView);
                }
            }
        }
        this.coinView.render(state.a());
        pigEntryView.render(state.e());
        this.messageView.render(state.d());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TopBarContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ TopBarContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView] */
    @JvmOverloads
    public TopBarContainerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        AttributeSet attributeSet2 = null;
        ?? logoEntryView = new LogoEntryView(context, attributeSet2, 2, attributeSet2);
        this.logoView = logoEntryView;
        CoinEntryView coinEntryView = new CoinEntryView(context, null, 0, 6, null);
        this.coinView = coinEntryView;
        this.pigView = new PigEntryView(context, null, 0, 6, null);
        MessageEntryView messageEntryView = new MessageEntryView(context, null, 0, 6, null);
        this.messageView = messageEntryView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        this.e = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        linearLayout2.setVisibility(8);
        this.f = linearLayout2;
        setOrientation(0);
        setGravity(16);
        setClipChildren(false);
        setClipToPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, b(44));
        layoutParams.setMarginStart(b(16));
        layoutParams.gravity = 16;
        l lVar = l.a;
        addView((View) logoEntryView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginStart(b(4));
        layoutParams2.gravity = 16;
        addView(linearLayout2, layoutParams2);
        addView(new Space(context), new LinearLayout.LayoutParams(0, 0, 1.0f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        addView(linearLayout, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(b(40), b(40));
        layoutParams4.setMarginStart(b(8));
        layoutParams4.setMarginEnd(b(8));
        layoutParams4.gravity = 16;
        addView(messageEntryView, layoutParams4);
        a(coinEntryView);
    }
}
