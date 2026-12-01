package com.aliexpress.sky.user.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class SkyBaseActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323486477")) {
            iSurgeon.surgeon$dispatch("1323486477", new Object[]{this, context});
            return;
        }
        Configuration configuration = new Configuration();
        try {
            q61.b bVarA = c0.g().a();
            if (bVarA != null) {
                Locale localeM = bVarA.m();
                if (Build.VERSION.SDK_INT >= 24) {
                    configuration.setLocale(localeM);
                    com.alibaba.sky.auth.snsuser.ui.c.b();
                    LocaleList localeListB = com.alibaba.sky.auth.snsuser.ui.b.b(new Locale[]{localeM});
                    androidx.appcompat.app.f.a(localeListB);
                    androidx.appcompat.app.d.b(configuration, localeListB);
                    applyOverrideConfiguration(configuration);
                } else {
                    configuration.locale = localeM;
                    context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("SkyBaseActivity_attachBaseContext_error", e);
        }
        try {
            super.attachBaseContext(context.createConfigurationContext(configuration));
            wj1.a.a(this);
        } catch (Throwable th) {
            super.attachBaseContext(context);
            dm.j.a("SkyBaseActivity_createConfigurationContext_error", th);
        }
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397186568")) {
            iSurgeon.surgeon$dispatch("-1397186568", new Object[]{this});
            return;
        }
        try {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        } catch (Exception e) {
            dm.j.a("SkyBaseActivity_onBackPressed_error", e);
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862829777")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-862829777", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (shouldInterceptSystemVolume() && ((i == 25 || i == 24) && com.aliexpress.service.utils.a.t())) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347510442")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-347510442", new Object[]{this, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (shouldInterceptSystemVolume() && ((i == 25 || i == 24) && com.aliexpress.service.utils.a.t())) {
            return true;
        }
        return super/*android.app.Activity*/.onKeyUp(i, keyEvent);
    }

    public boolean shouldInterceptSystemVolume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420095488")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-420095488", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
