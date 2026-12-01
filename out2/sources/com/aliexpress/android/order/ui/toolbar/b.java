package com.aliexpress.android.order.ui.toolbar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import dh0.f;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final void a(@NotNull AppCompatActivity appCompatActivity, @NotNull Toolbar toolbar) {
        Drawable drawableMutate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737746520")) {
            iSurgeon.surgeon$dispatch("1737746520", new Object[]{this, appCompatActivity, toolbar});
            return;
        }
        i.f(appCompatActivity, "activity");
        if (f.d()) {
            int iB = ContextCompat.b(appCompatActivity, 2131099836);
            int iB2 = ContextCompat.b(appCompatActivity, 2131099835);
            int iB3 = ContextCompat.b(appCompatActivity, 2131099832);
            toolbar.setBackgroundColor(iB2);
            Drawable navigationIcon = toolbar.getNavigationIcon();
            if (navigationIcon != null && (drawableMutate = navigationIcon.mutate()) != null) {
                drawableMutate.setTint(iB);
            }
            TextView textView = (TextView) appCompatActivity.findViewById(2131361988);
            if (textView != null) {
                textView.setTextColor(iB);
            }
            TextView textView2 = (TextView) appCompatActivity.findViewById(2131361982);
            if (textView2 != null) {
                textView2.setTextColor(iB);
            }
            TextView textView3 = (TextView) appCompatActivity.findViewById(2131361983);
            if (textView3 != null) {
                textView3.setTextColor(iB);
            }
            TextView textView4 = (TextView) appCompatActivity.findViewById(2131361989);
            if (textView4 != null) {
                textView4.setTextColor(iB);
            }
            TextView textView5 = (TextView) appCompatActivity.findViewById(2131361984);
            if (textView5 != null) {
                textView5.setTextColor(iB3);
            }
            View viewFindViewById = appCompatActivity.findViewById(2131361987);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundTintList(ColorStateList.valueOf(iB));
            }
        }
    }

    public final void b(@NotNull AppCompatActivity appCompatActivity) {
        Drawable drawable;
        Drawable drawableMutate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1639191327")) {
            iSurgeon.surgeon$dispatch("1639191327", new Object[]{this, appCompatActivity});
            return;
        }
        i.f(appCompatActivity, "activity");
        if (f.d()) {
            int iB = ContextCompat.b(appCompatActivity, 2131099836);
            int iB2 = ContextCompat.b(appCompatActivity, 2131099832);
            ImageView imageView = (ImageView) appCompatActivity.findViewById(2131362038);
            if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setTint(iB);
            }
            TextView textView = (TextView) appCompatActivity.findViewById(2131362040);
            if (textView != null) {
                textView.setHintTextColor(iB2);
            }
        }
    }

    @NotNull
    public final BroadcastReceiver c(@NotNull AEBasicActivity aEBasicActivity, @NotNull final kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315675936")) {
            return (BroadcastReceiver) iSurgeon.surgeon$dispatch("1315675936", new Object[]{this, aEBasicActivity, aVar});
        }
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.aliexpress.android.order.ui.toolbar.OrderToolbarDarkMode$registerThemeChangeReceiver$receiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context c, @Nullable Intent intent) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "514655465")) {
                    iSurgeon2.surgeon$dispatch("514655465", new Object[]{this, c, intent});
                } else {
                    aVar.invoke();
                }
            }
        };
        l2.a.b(aEBasicActivity.getApplicationContext()).c(broadcastReceiver, new IntentFilter("dark_mode_change_broadcast"));
        return broadcastReceiver;
    }

    public final void d(@NotNull AEBasicActivity aEBasicActivity, @NotNull BroadcastReceiver broadcastReceiver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778201634")) {
            iSurgeon.surgeon$dispatch("-778201634", new Object[]{this, aEBasicActivity, broadcastReceiver});
            return;
        }
        i.f(broadcastReceiver, "receiver");
        try {
            l2.a.b(aEBasicActivity.getApplicationContext()).e(broadcastReceiver);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
