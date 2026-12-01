package com.alibaba.aliexpresshd.home.ui.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.aliexpresshd.home.manager.AEBottomNavigationView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ActivityTabMainNew extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a implements w40.a<ActivityTabMainNew> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final View a(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-348974774") ? (ActivityTabMainNew) iSurgeon.surgeon$dispatch("-348974774", new Object[]{this, context}) : new ActivityTabMainNew(context);
        }
    }

    public ActivityTabMainNew(Context context) {
        super(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089228324")) {
            iSurgeon.surgeon$dispatch("-2089228324", new Object[]{this, context});
            return;
        }
        setId(2131363884);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(2131364635);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        View frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(2131363641);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setId(2131362368);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        frameLayout3.setLayoutParams(layoutParams);
        BottomNavigationView aEBottomNavigationView = new AEBottomNavigationView(context);
        aEBottomNavigationView.setId(2131365176);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a(54));
        layoutParams2.gravity = 80;
        aEBottomNavigationView.setLayoutParams(layoutParams2);
        aEBottomNavigationView.setBackgroundColor(-1);
        aEBottomNavigationView.setElevation(0.0f);
        aEBottomNavigationView.setItemBackgroundResource(2131101097);
        aEBottomNavigationView.setItemHorizontalTranslationEnabled(false);
        aEBottomNavigationView.setItemIconSize(a(32));
        aEBottomNavigationView.setItemTextAppearanceActive(2131951624);
        aEBottomNavigationView.setItemTextAppearanceInactive(2131951625);
        aEBottomNavigationView.setLabelVisibilityMode(1);
        aEBottomNavigationView.setCustomIconOrContainerMargin(true);
        aEBottomNavigationView.setCustomIconOrContainerMarginTop(a(1));
        aEBottomNavigationView.setCustomIconOrContainerMarginBottom(a(1));
        aEBottomNavigationView.setItemPaddingBottom(a(12));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setId(2131363800);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 80;
        layoutParams3.bottomMargin = a(54);
        frameLayout4.setLayoutParams(layoutParams3);
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setId(2131366683);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, a(54));
        layoutParams4.gravity = 81;
        frameLayout5.setLayoutParams(layoutParams4);
        frameLayout3.addView(aEBottomNavigationView);
        frameLayout3.addView(frameLayout4);
        frameLayout3.addView(frameLayout5);
        frameLayout.addView(frameLayout2);
        frameLayout.addView(frameLayout3);
        addView(frameLayout);
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(2131368510);
        viewStub.setLayoutResource(2131559677);
        viewStub.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewStub viewStub2 = new ViewStub(context);
        viewStub2.setId(2131368513);
        viewStub2.setLayoutResource(2131559680);
        viewStub2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewStub viewStub3 = new ViewStub(context);
        viewStub3.setId(2131368512);
        viewStub3.setLayoutResource(2131559679);
        viewStub3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewStub viewStub4 = new ViewStub(context);
        viewStub4.setId(2131368511);
        viewStub4.setLayoutResource(2131559678);
        viewStub4.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(viewStub);
        addView(viewStub2);
        addView(viewStub3);
        addView(viewStub4);
    }

    public final int a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-337754049") ? ((Integer) iSurgeon.surgeon$dispatch("-337754049", new Object[]{this, Integer.valueOf(i10)})).intValue() : com.aliexpress.service.utils.a.a(getContext(), i10);
    }
}
