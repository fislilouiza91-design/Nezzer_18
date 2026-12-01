package com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.ui.view.EndPointProgressBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/EndPointProgressBar;", "Landroid/widget/ProgressBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "progress", "Lkotlin/l;", "setProgress", "(I)V", "setProgressNotNeedCallBack", InitSecurityBridge.BLANK_STRING, "startColor", "endColor", "bgColor", "setProgressStyle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/EndPointProgressBar$a;", "a", "Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/EndPointProgressBar$a;", "getOnProgressChangeListener", "()Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/EndPointProgressBar$a;", "setOnProgressChangeListener", "(Lcom/aliexpress/android/moduleaidetail/legacy/detailbase/ui/view/EndPointProgressBar$a;)V", "onProgressChangeListener", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EndPointProgressBar extends ProgressBar {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public a onProgressChangeListener;

    public interface a {
        void a(@NotNull EndPointProgressBar endPointProgressBar, int i, float f, float f2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EndPointProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(EndPointProgressBar endPointProgressBar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588330304")) {
            iSurgeon.surgeon$dispatch("588330304", new Object[]{endPointProgressBar, Integer.valueOf(i)});
        } else {
            i.f(endPointProgressBar, "this$0");
            endPointProgressBar.b(i, false);
        }
    }

    public static /* synthetic */ void setProgressInner$default(EndPointProgressBar endPointProgressBar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        endPointProgressBar.b(i, z);
    }

    public final void b(final int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123428498")) {
            iSurgeon.surgeon$dispatch("-1123428498", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                setProgress(i, true);
            } else {
                super.setProgress(i);
            }
            int max = getMax();
            Integer numValueOf = Integer.valueOf(max);
            l lVar = null;
            if (max <= 0) {
                numValueOf = null;
            }
            float fIntValue = numValueOf != null ? i / numValueOf.intValue() : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            Drawable progressDrawable = getProgressDrawable();
            if (progressDrawable == null) {
                return;
            }
            int iWidth = (progressDrawable.getBounds().width() - getPaddingLeft()) - getPaddingRight();
            if (iWidth == 0 && z) {
                postDelayed(new Runnable() { // from class: o50.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        EndPointProgressBar.a(this.a, i);
                    }
                }, 100L);
            }
            float paddingLeft = (iWidth * fIntValue) + getPaddingLeft();
            float paddingTop = getPaddingTop();
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            if (com.aliexpress.service.utils.a.p(getContext())) {
                float f = (iArr[0] + iWidth) - paddingLeft;
                float f2 = iArr[1] + paddingTop;
                a aVar = this.onProgressChangeListener;
                if (aVar != null) {
                    aVar.a(this, i, f, f2);
                    lVar = l.a;
                }
            } else {
                float f3 = iArr[0] + paddingLeft;
                float f4 = iArr[1] + paddingTop;
                a aVar2 = this.onProgressChangeListener;
                if (aVar2 != null) {
                    aVar2.a(this, i, f3, f4);
                    lVar = l.a;
                }
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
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
    public final void c(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630891586")) {
            iSurgeon.surgeon$dispatch("-630891586", new Object[]{this, str, str2, str3});
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor(str), Color.parseColor(str2)});
        gradientDrawable.setCornerRadius(com.aliexpress.service.utils.a.a(getContext(), 12.0f));
        gradientDrawable.setShape(0);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable, 8388611, 1);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(Color.parseColor(str3));
        shapeDrawable.setIntrinsicHeight(20);
        shapeDrawable.setIntrinsicWidth(-1);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, clipDrawable});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        setProgressDrawable(layerDrawable);
    }

    @Nullable
    public final a getOnProgressChangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-959962735") ? (a) iSurgeon.surgeon$dispatch("-959962735", new Object[]{this}) : this.onProgressChangeListener;
    }

    public final void setOnProgressChangeListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410835729")) {
            iSurgeon.surgeon$dispatch("-1410835729", new Object[]{this, aVar});
        } else {
            this.onProgressChangeListener = aVar;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967043028")) {
            iSurgeon.surgeon$dispatch("-1967043028", new Object[]{this, Integer.valueOf(progress)});
        } else {
            setProgressInner$default(this, progress, false, 2, null);
        }
    }

    public final void setProgressNotNeedCallBack(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1130608862")) {
            iSurgeon.surgeon$dispatch("1130608862", new Object[]{this, Integer.valueOf(progress)});
        } else {
            setProgress(progress);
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
    public final void setProgressStyle(@NotNull String startColor, @NotNull String endColor, @NotNull String bgColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193734752")) {
            iSurgeon.surgeon$dispatch("-1193734752", new Object[]{this, startColor, endColor, bgColor});
            return;
        }
        i.f(startColor, "startColor");
        i.f(endColor, "endColor");
        i.f(bgColor, "bgColor");
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                Drawable drawableMutate = getProgressDrawable().mutate();
                i.d(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                LayerDrawable layerDrawable = (LayerDrawable) drawableMutate;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(2131362292);
                i.d(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) drawableFindDrawableByLayerId).setColor(Color.parseColor(bgColor));
                Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(2131365547);
                i.d(drawableFindDrawableByLayerId2, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
                Drawable drawable = ((ClipDrawable) drawableFindDrawableByLayerId2).getDrawable();
                i.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) drawable).setColors(new int[]{Color.parseColor(startColor), Color.parseColor(endColor)});
                setProgressDrawable(layerDrawable);
            } else {
                c(startColor, endColor, bgColor);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EndPointProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ EndPointProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.progressBarStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EndPointProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
    }
}
