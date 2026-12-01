package com.alibaba.aliexpresshd.home.manager;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.widget.IconToolTip;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s0 implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TabBarDecoratorDelegate f8300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NavigationBarItemView f8301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef<String> f8302c;

    public s0(TabBarDecoratorDelegate tabBarDecoratorDelegate, NavigationBarItemView navigationBarItemView, Ref.ObjectRef<String> objectRef) {
        this.f8300a = tabBarDecoratorDelegate;
        this.f8301b = navigationBarItemView;
        this.f8302c = objectRef;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002098087")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2002098087", new Object[]{this, imageView, obj})).booleanValue();
        }
        TabBarDecoratorDelegate tabBarDecoratorDelegate = this.f8300a;
        if (!tabBarDecoratorDelegate.f8197h) {
            NavigationBarItemView navigationBarItemView = this.f8301b;
            navigationBarItemView.setLargeLabelTextSize(0, 0.0f);
            navigationBarItemView.setSmallLabelTextSize(0, 0.0f);
            navigationBarItemView.setIconVisibility(4);
            View view = tabBarDecoratorDelegate.f8193d;
            if (view != null) {
                view.setVisibility(0);
            }
            Ref.ObjectRef<String> objectRef = this.f8302c;
            if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
                String str = (String) objectRef.element;
                String string = str == null ? null : kotlin.text.w.X(str).toString();
                objectRef.element = string;
                Pattern pattern = com.aliexpress.service.utils.x.a;
                StringBuffer stringBuffer = new StringBuffer();
                int i10 = 0;
                for (int i11 = 0; i11 < string.length(); i11++) {
                    char cCharAt = string.charAt(i11);
                    stringBuffer.append(cCharAt);
                    i10 = cCharAt < 255 ? i10 + 1 : i10 + 2;
                    if (i10 > 9) {
                        if (i11 >= string.length() - 1) {
                            break;
                        }
                        stringBuffer.delete(stringBuffer.length() - 1, stringBuffer.length());
                        break;
                    }
                    if (i10 == 9) {
                        break;
                    }
                }
                objectRef.element = stringBuffer.toString();
                ImageView icon = navigationBarItemView.getIcon();
                IconToolTip iconToolTip = new IconToolTip(icon);
                int color = Color.parseColor("#E5FF4747");
                IconToolTip.TooltipView tooltipView = iconToolTip.b;
                tooltipView.setColor(color);
                tooltipView.setPosition(IconToolTip.Position.TOP);
                tooltipView.setTopOfOffset(com.aliexpress.service.utils.a.a(tabBarDecoratorDelegate.f8191b, 8.0f));
                tooltipView.setText((String) objectRef.element);
                tooltipView.setCorner(com.aliexpress.service.utils.a.a(tabBarDecoratorDelegate.f8191b, 16.0f));
                IconToolTip.TooltipView.access$602(tooltipView, 0);
                IconToolTip.TooltipView.access$702(tooltipView, 0);
                tooltipView.setTextColor(-1);
                tooltipView.setTextSize(2, 10.0f);
                tooltipView.setClickToHide(false);
                tooltipView.setAutoHide(false);
                tooltipView.setDuration(0L);
                tabBarDecoratorDelegate.f8196g = iconToolTip;
                Context context = tooltipView.getContext();
                if (context != null && (context instanceof Activity)) {
                    icon.postDelayed(new com.alibaba.widget.a(iconToolTip, (ViewGroup) ((Activity) context).getWindow().getDecorView()), 100L);
                }
            }
            tabBarDecoratorDelegate.f8197h = true;
        }
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861146499")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("861146499", new Object[]{this, imageView})).booleanValue();
        }
        return false;
    }
}
