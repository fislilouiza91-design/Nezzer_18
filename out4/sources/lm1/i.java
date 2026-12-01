package lm1;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i extends ContextWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static ContextWrapper a(Context context, Locale locale) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436503695")) {
            return (ContextWrapper) iSurgeon.surgeon$dispatch("-1436503695", new Object[]{context, locale});
        }
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (a.b()) {
            configuration.setLocale(locale);
            com.alibaba.sky.auth.snsuser.ui.c.b();
            LocaleList localeListB = com.alibaba.sky.auth.snsuser.ui.b.b(new Locale[]{locale});
            androidx.appcompat.app.f.a(localeListB);
            androidx.appcompat.app.d.b(configuration, localeListB);
            context = context.createConfigurationContext(configuration);
        } else if (a.a()) {
            configuration.setLocale(locale);
            context = context.createConfigurationContext(configuration);
        } else {
            configuration.locale = locale;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        return new ContextWrapper(context);
    }
}
