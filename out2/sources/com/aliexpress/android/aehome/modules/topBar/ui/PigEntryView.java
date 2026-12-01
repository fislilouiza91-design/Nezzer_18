package com.aliexpress.android.aehome.modules.topBar.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.b0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 '2\u00020\u0001:\u0001(B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aRA\u0010&\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/ui/PigEntryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/ImageView;", "currentIconView$ae_home_harness_release", "()Landroid/widget/ImageView;", "currentIconView", "Lcom/aliexpress/android/aehome/modules/topBar/ui/BadgeRedDotView;", "currentRedDot$ae_home_harness_release", "()Lcom/aliexpress/android/aehome/modules/topBar/ui/BadgeRedDotView;", "currentRedDot", "Llw/f;", "state", "Lkotlin/l;", "render", "(Llw/f;)V", "Lvv/e;", "theme", "applyTheme", "(Lvv/e;)V", "Lkotlin/Function1;", InitSecurityBridge.BLANK_STRING, "Lkotlin/ParameterName;", "name", "actionUrl", "d", "Lkv1/l;", "getOnPigClick", "()Lkv1/l;", "setOnPigClick", "(Lkv1/l;)V", "onPigClick", "Companion", "a", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PigEntryView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final int ICON_SIZE_DP = 24;
    public static final int RED_DOT_OFFSET_DP = 2;
    public static final int VIEW_SIZE_DP = 30;

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final BadgeRedDotView b;

    @Nullable
    public String c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public l<? super String, kotlin.l> onPigClick;

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.topBar.ui.PigEntryView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    public static final class b implements we.h<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;

        public b(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1988759362")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1988759362", new Object[]{this, imageView, obj})).booleanValue();
            }
            tw.f fVar = tw.f.a;
            String str = this.a;
            int i = this.b;
            o40.f fVar2 = new o40.f(str, i, i);
            fVar2.f = ImageView.ScaleType.FIT_CENTER.ordinal();
            fVar2.g = false;
            kotlin.l lVar = kotlin.l.a;
            fVar.e(str, fVar2);
            return false;
        }

        public final boolean b(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1666340088")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1666340088", new Object[]{this, imageView})).booleanValue();
            }
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PigEntryView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(PigEntryView pigEntryView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395951009")) {
            iSurgeon.surgeon$dispatch("-1395951009", new Object[]{pigEntryView, view});
            return;
        }
        l<? super String, kotlin.l> lVar = pigEntryView.onPigClick;
        if (lVar != null) {
            lVar.invoke(pigEntryView.c);
        }
    }

    public final void applyTheme(@NotNull vv.e theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456143641")) {
            iSurgeon.surgeon$dispatch("456143641", new Object[]{this, theme});
        } else {
            i.f(theme, "theme");
        }
    }

    public final int b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "624618997") ? ((Integer) iSurgeon.surgeon$dispatch("624618997", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    @NotNull
    public final ImageView currentIconView$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1452548921") ? (ImageView) iSurgeon.surgeon$dispatch("1452548921", new Object[]{this}) : this.a;
    }

    @NotNull
    public final BadgeRedDotView currentRedDot$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181917853") ? (BadgeRedDotView) iSurgeon.surgeon$dispatch("1181917853", new Object[]{this}) : this.b;
    }

    @Nullable
    public final l<String, kotlin.l> getOnPigClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1817200590") ? (l) iSurgeon.surgeon$dispatch("1817200590", new Object[]{this}) : this.onPigClick;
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
    public final void render(@NotNull lw.f state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134781751")) {
            iSurgeon.surgeon$dispatch("-2134781751", new Object[]{this, state});
            return;
        }
        i.f(state, "state");
        this.c = state.a();
        if (!state.e()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        String strC = state.c();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "539767527")) {
            iSurgeon2.surgeon$dispatch("539767527", new Object[]{this, strC});
        } else if (strC == null || strC.length() == 0) {
            setBackground(null);
        } else {
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(Color.parseColor(strC));
                setBackground(gradientDrawable);
            } catch (Throwable unused) {
            }
        }
        String strB = state.b();
        if (strB != null && strB.length() != 0) {
            try {
                te.g.n().q(this.a, RequestParams.p().O0(strB).t0(new b(strB, b(24))));
            } catch (Throwable th) {
                if (vw.e.a.f()) {
                    StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                    StringBuilder sb2 = new StringBuilder("[PigEntryView] painter loadPhoto threw url=");
                    sb2.append(strB);
                    sb2.append(' ');
                    System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, sb2, sb));
                }
            }
        }
        this.b.setShowRedDot(state.d());
    }

    public final void setOnPigClick(@Nullable l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002654968")) {
            iSurgeon.surgeon$dispatch("-2002654968", new Object[]{this, lVar});
        } else {
            this.onPigClick = lVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PigEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ PigEntryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PigEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        View remoteImageView = new RemoteImageView(context);
        remoteImageView.setLayoutParams(new FrameLayout.LayoutParams(b(24), b(24), 17));
        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.a = remoteImageView;
        BadgeRedDotView badgeRedDotView = new BadgeRedDotView(context, null, 0, 6, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b(9), b(9), 8388661);
        layoutParams.topMargin = -b(2);
        badgeRedDotView.setLayoutParams(layoutParams);
        this.b = badgeRedDotView;
        setLayoutParams(new FrameLayout.LayoutParams(b(30), b(30)));
        setClipChildren(false);
        setClipToPadding(false);
        addView(remoteImageView);
        addView(badgeRedDotView);
        setOnClickListener(new b0(this, 1));
        setVisibility(8);
    }
}
