package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.searchframework.rcmd.detail.DetailStoreRcmdManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/headerimage/RecommendationPageView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lc70/a;", "helperProvider", "<init>", "(Landroid/content/Context;Lkv1/a;)V", InitSecurityBridge.BLANK_STRING, "getRecommendationTopMargin", "()I", "La60/c$e;", "item", InitSecurityBridge.BLANK_STRING, "isLongImage", "Lkotlin/l;", "bindData", "(La60/c$e;Z)V", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RecommendationPageView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<c70.a> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationPageView(@NotNull Context context, @NotNull kv1.a<c70.a> aVar) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(aVar, "helperProvider");
        this.a = aVar;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public static /* synthetic */ void bindData$default(RecommendationPageView recommendationPageView, a60.c.e eVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        recommendationPageView.bindData(eVar, z);
    }

    private final int getRecommendationTopMargin() {
        View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212944969")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-212944969", new Object[]{this})).intValue();
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (viewFindViewById = activity.findViewById(2131366872)) != null) {
            Integer numValueOf = Integer.valueOf(viewFindViewById.getHeight());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
        }
        return com.aliexpress.service.utils.a.a(getContext(), 36.0f);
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
    public final void bindData(@NotNull a60.c.e item, boolean isLongImage) {
        DetailStoreRcmdManager detailStoreRcmdManagerA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374160011")) {
            iSurgeon.surgeon$dispatch("-374160011", new Object[]{this, item, Boolean.valueOf(isLongImage)});
            return;
        }
        kotlin.jvm.internal.i.f(item, "item");
        removeAllViews();
        kv1.a<c70.a> aVar = this.a;
        c70.a aVar2 = (c70.a) aVar.invoke();
        boolean zB = aVar2 != null ? aVar2.b() : item.a();
        setBackground(zB ? new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT), Color.parseColor("#F7F7F7"), Color.parseColor("#EBEBEB")}) : new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#000000"), Color.parseColor("#888888")}));
        c70.a aVar3 = (c70.a) aVar.invoke();
        View topStoreRcmdView = (aVar3 == null || (detailStoreRcmdManagerA = aVar3.a(null)) == null) ? null : detailStoreRcmdManagerA.getTopStoreRcmdView(this);
        if (topStoreRcmdView == null) {
            return;
        }
        ViewParent parent = topStoreRcmdView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = getRecommendationTopMargin();
        addView(frameLayout, layoutParams);
        int i = zB ? -2 : com.aliexpress.service.utils.a.i(getContext()) - com.aliexpress.service.utils.a.a(getContext(), 70.0f);
        frameLayout.addView(topStoreRcmdView, !isLongImage ? new FrameLayout.LayoutParams(i, i, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
    }
}
