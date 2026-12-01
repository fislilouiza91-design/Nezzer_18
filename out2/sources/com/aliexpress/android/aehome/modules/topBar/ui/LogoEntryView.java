package com.aliexpress.android.aehome.modules.topBar.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/ui/LogoEntryView;", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/l;", "onAttachedToWindow", "()V", "Llw/i;", "state", "render", "(Llw/i;)V", "Lvv/e;", "theme", "applyTheme", "(Lvv/e;)V", InitSecurityBridge.BLANK_STRING, "currentTargetUrl$ae_home_harness_release", "()Ljava/lang/String;", "currentTargetUrl", "Companion", "b", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LogoEntryView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String CONTENT_DESCRIPTION = "AliExpress";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final float DEFAULT_INTRINSIC_RATIO = 2.4375f;
    public static final float LOGO_HEIGHT = 44.0f;

    @Nullable
    public String C;

    @Nullable
    public String D;
    public boolean E;

    @Nullable
    public String F;

    public static final class a implements we.h<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final boolean a(@NotNull ImageView imageView, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-684905411")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-684905411", new Object[]{this, imageView, obj})).booleanValue();
            }
            i.f(imageView, "view");
            nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
            if (cVar != null) {
                cVar.setLoopCount(1);
            }
            LogoEntryView.access$resizeWidthByIntrinsicRatio(LogoEntryView.this, obj instanceof Drawable ? (Drawable) obj : null);
            return false;
        }

        public final boolean b(@NotNull ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1370490669")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1370490669", new Object[]{this, imageView})).booleanValue();
            }
            i.f(imageView, "view");
            return false;
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView$b, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public LogoEntryView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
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
    public static final void access$resizeWidthByIntrinsicRatio(LogoEntryView logoEntryView, Drawable drawable) {
        ViewGroup.LayoutParams layoutParams;
        logoEntryView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043694937")) {
            iSurgeon.surgeon$dispatch("2043694937", new Object[]{logoEntryView, drawable});
            return;
        }
        if (drawable == null) {
            return;
        }
        drawable.mutate();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0 || (layoutParams = logoEntryView.getLayoutParams()) == null) {
            return;
        }
        int iD = layoutParams.height;
        if (iD <= 0) {
            iD = logoEntryView.d();
        }
        int i = (int) ((intrinsicWidth / intrinsicHeight) * iD);
        if (i > 0 && layoutParams.width != i) {
            layoutParams.width = i;
            logoEntryView.setLayoutParams(layoutParams);
        }
        ImageView.ScaleType scaleType = ((RemoteImageView) logoEntryView).scaleType;
        int iOrdinal = scaleType != null ? scaleType.ordinal() : 0;
        tw.f fVar = tw.f.a;
        String str = logoEntryView.F;
        o40.f fVar2 = new o40.f(str, i, iD);
        fVar2.f = iOrdinal;
        l lVar = l.a;
        fVar.e(str, fVar2);
    }

    public final void applyTheme(@NotNull vv.e theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820303104")) {
            iSurgeon.surgeon$dispatch("-820303104", new Object[]{this, theme});
            return;
        }
        i.f(theme, "theme");
        this.E = theme.d();
        f();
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
    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426183053")) {
            iSurgeon.surgeon$dispatch("426183053", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        Drawable drawableB = ContextCompat.c.b(getContext(), z ? 2131234385 : 2131234386);
        setImageDrawable(drawableB);
        setDefaultDrawable(drawableB);
        setErrorDrawable(drawableB);
    }

    @Nullable
    public final String currentTargetUrl$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600324878")) {
            return (String) iSurgeon.surgeon$dispatch("600324878", new Object[]{this});
        }
        return e() ? this.C : this.D;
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
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1967630564") ? ((Integer) iSurgeon.surgeon$dispatch("-1967630564", new Object[]{this, 44})).intValue() : (int) ((44 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-257737259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-257737259", new Object[]{this})).booleanValue();
        }
        return this.E || dh0.f.d();
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157174136")) {
            iSurgeon.surgeon$dispatch("1157174136", new Object[]{this});
            return;
        }
        boolean zE = e();
        c(zE);
        String str = zE ? this.C : this.D;
        this.F = str;
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            load(this.F);
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[LogoEntryView] RemoteImageView.load threw url=" + this.F + ' ' + th.getMessage());
                System.out.println((Object) sb.toString());
            }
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
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475756632")) {
            iSurgeon.surgeon$dispatch("1475756632", new Object[]{this});
            return;
        }
        super/*android.widget.ImageView*/.onAttachedToWindow();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "935655174")) {
            iSurgeon2.surgeon$dispatch("935655174", new Object[]{this});
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && layoutParams.width <= 0) {
            int iD = layoutParams.height;
            if (iD <= 0) {
                iD = d();
            }
            layoutParams.width = (int) (iD * 2.4375f);
            setLayoutParams(layoutParams);
        }
    }

    public final void render(@NotNull lw.i state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695495954")) {
            iSurgeon.surgeon$dispatch("-695495954", new Object[]{this, state});
            return;
        }
        i.f(state, "state");
        this.C = state.b();
        this.D = state.c();
        this.E = state.f();
        f();
    }

    public /* synthetic */ LogoEntryView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public LogoEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        ((RemoteImageView) this).scaleType = ImageView.ScaleType.FIT_START;
        setAdjustViewBounds(true);
        setContentDescription(CONTENT_DESCRIPTION);
        setLoadOriginal(true);
        c(dh0.f.d());
        setImageLoadListener(new a());
    }
}
