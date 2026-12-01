package com.aliexpress.adc.ui.model.observer;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.g2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.base.BaseAdcActivity;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.utils.y;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.navigation.ahe.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import xr.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/adc/ui/model/observer/AppStatusBarObserver;", "Lxr/a;", "Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;", "fragment", "<init>", "(Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;)V", "Lcom/aliexpress/adc/ui/model/bean/AdcStatusBarBean;", "adcStatusBarBean", "Lkotlin/l;", "updateStatusBar", "(Lcom/aliexpress/adc/ui/model/bean/AdcStatusBarBean;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "makeActivityImmersive", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "scheme", "doSetStyle", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "onCreate", "()V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AppStatusBarObserver extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppStatusBarObserver(@NotNull BaseAdcAppFragment baseAdcAppFragment) {
        super(baseAdcAppFragment);
        i.f(baseAdcAppFragment, "fragment");
    }

    private final String doSetStyle(Context context, String scheme) {
        g2.d bVar;
        g2.d dVar;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175306668")) {
            return (String) iSurgeon.surgeon$dispatch("1175306668", new Object[]{this, context, scheme});
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            return "<= Android 6.0 not supported";
        }
        if (!(context instanceof Activity)) {
            return "can not get activity";
        }
        Window window = ((Activity) context).getWindow();
        if (window == null) {
            return "cannot get window";
        }
        if (i < 35) {
            View decorView = window.getDecorView();
            if (decorView == null) {
                return "can not get decroView";
            }
            if (TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_DARK, scheme)) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return null;
            }
            if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT, scheme)) {
                return "scheme invalid";
            }
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            return null;
        }
        View decorView2 = window.getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            dVar = new g2.d(window);
        } else {
            if (i2 >= 26) {
                bVar = new g2.c(window, decorView2);
            } else {
                bVar = i2 >= 23 ? new g2.b(window, decorView2) : new g2.a(window, decorView2);
            }
            dVar = bVar;
        }
        if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_DARK, scheme)) {
            if (!TextUtils.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT, scheme)) {
                return "scheme invalid";
            }
            z = false;
        }
        dVar.b(z);
        return null;
    }

    private final void makeActivityImmersive(AppCompatActivity activity) {
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014397487")) {
            iSurgeon.surgeon$dispatch("-1014397487", new Object[]{this, activity});
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (activity.getWindow() != null) {
            Window window = activity.getWindow();
            if (i >= 35) {
                View decorView = window.getDecorView();
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    dVar = new g2.d(window);
                } else {
                    if (i2 >= 26) {
                        bVar = new g2.c(window, decorView);
                    } else {
                        bVar = i2 >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                    }
                    dVar = bVar;
                }
                dVar.b(true);
            } else {
                window.getDecorView().setSystemUiVisibility(i >= 23 ? 9472 : 1280);
            }
            if (activity instanceof BaseAdcActivity) {
                window.setStatusBarColor(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(AppStatusBarObserver appStatusBarObserver, AdcStatusBarBean adcStatusBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921733324")) {
            iSurgeon.surgeon$dispatch("-921733324", new Object[]{appStatusBarObserver, adcStatusBarBean});
            return;
        }
        i.f(appStatusBarObserver, "this$0");
        if (adcStatusBarBean != null) {
            try {
                appStatusBarObserver.updateStatusBar(adcStatusBarBean);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    private final void updateStatusBar(AdcStatusBarBean adcStatusBarBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935785754")) {
            iSurgeon.surgeon$dispatch("935785754", new Object[]{this, adcStatusBarBean});
            return;
        }
        AppCompatActivity appCompatActivityRequireActivity = getFragment().requireActivity();
        AppCompatActivity appCompatActivity = appCompatActivityRequireActivity instanceof AppCompatActivity ? appCompatActivityRequireActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        if (adcStatusBarBean.getMImmersiveStatus()) {
            makeActivityImmersive(appCompatActivity);
        }
        doSetStyle(appCompatActivity, adcStatusBarBean.getMStatusBarStyle());
        boolean mNavigationHide = adcStatusBarBean.getMNavigationHide();
        ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
        if (supportActionBar != null) {
            if (mNavigationHide) {
                supportActionBar.hide();
            } else {
                supportActionBar.show();
            }
        }
    }

    @Override // xr.a
    public void onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681161437")) {
            iSurgeon.surgeon$dispatch("1681161437", new Object[]{this});
            return;
        }
        AdcAppViewModel adcAppViewModel = (AdcAppViewModel) y.a(getFragment(), AdcAppViewModel.class);
        if (adcAppViewModel == null) {
            return;
        }
        adcAppViewModel.getMStatusBarLiveData().f(getFragment(), new c(this, 2));
    }
}
