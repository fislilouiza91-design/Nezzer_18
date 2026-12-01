package com.alibaba.aliexpresshd.home.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationItemView;
import com.aliexpress.service.utils.a;
import com.google.android.material.internal.BaselineLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class AENavigationBarItemView extends BottomNavigationItemView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AENavigationBarItemView(Context context) {
        super(context);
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
    @Override // com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView
    public void customizeInflateLayout(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575244264")) {
            iSurgeon.surgeon$dispatch("575244264", new Object[]{this, context});
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(2131363666);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = i(8);
        layoutParams.bottomMargin = i(8);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setDuplicateParentStateEnabled(true);
        View view = new View(context);
        view.setId(2131363665);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, 0);
        layoutParams2.gravity = 17;
        view.setLayoutParams(layoutParams2);
        ImageView imageView = new ImageView(context);
        imageView.setId(2131363667);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i(24), i(24));
        layoutParams3.gravity = 17;
        imageView.setLayoutParams(layoutParams3);
        imageView.setContentDescription(null);
        imageView.setDuplicateParentStateEnabled(true);
        frameLayout.addView(view);
        frameLayout.addView(imageView);
        BaselineLayout baselineLayout = new BaselineLayout(context);
        baselineLayout.setId(2131363668);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        baselineLayout.setPadding(0, 0, 0, i(10));
        baselineLayout.setLayoutParams(layoutParams4);
        baselineLayout.setClipChildren(false);
        baselineLayout.setClipToPadding(false);
        baselineLayout.setDuplicateParentStateEnabled(true);
        TextView textView = new TextView(context);
        textView.setId(2131363670);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setDuplicateParentStateEnabled(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextSize(0, getResources().getDimensionPixelSize(2131165829));
        TextView textView2 = new TextView(context);
        textView2.setId(2131363669);
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView2.setDuplicateParentStateEnabled(true);
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setTextSize(0, getResources().getDimensionPixelSize(2131165820));
        textView2.setVisibility(4);
        baselineLayout.addView(textView);
        baselineLayout.addView(textView2);
        addView(frameLayout);
        addView(baselineLayout);
    }

    public final int i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1770842985") ? ((Integer) iSurgeon.surgeon$dispatch("-1770842985", new Object[]{this, Integer.valueOf(i12)})).intValue() : a.a(getContext(), i12);
    }

    @Override // com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView
    public boolean needCustomizeInflateLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965519214")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("965519214", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
