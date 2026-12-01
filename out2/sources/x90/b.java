package x90;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qr0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static StartupContext b;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @Nullable
    public final StartupContext a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1031268837") ? (StartupContext) iSurgeon.surgeon$dispatch("1031268837", new Object[]{this}) : b;
    }

    @NotNull
    public final String b() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163964254")) {
            return (String) iSurgeon.surgeon$dispatch("163964254", new Object[]{this});
        }
        StartupContext startupContext = b;
        return (startupContext == null || (str = startupContext.referrer) == null) ? InitSecurityBridge.BLANK_STRING : str;
    }

    @NotNull
    public final String c() {
        Intent intent;
        String dataString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032721009")) {
            return (String) iSurgeon.surgeon$dispatch("1032721009", new Object[]{this});
        }
        StartupContext startupContext = b;
        return (startupContext == null || (intent = startupContext.intent) == null || (dataString = intent.getDataString()) == null) ? InitSecurityBridge.BLANK_STRING : dataString;
    }

    public final boolean d(@Nullable String str) {
        boolean zJ = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572510751")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1572510751", new Object[]{this, str})).booleanValue();
        }
        System.out.println((Object) android.taobao.windvane.embed.a.c("StartupHelper, isDeviceMatched, config: ", str));
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (w.u(str, ";", false)) {
                        List listM = w.M(str, new String[]{";"}, 0, 6);
                        if (listM.isEmpty()) {
                            zJ = false;
                        } else {
                            int size = listM.size();
                            for (int i = 0; i < size; i++) {
                                if (!j((String) listM.get(i))) {
                                }
                            }
                            zJ = false;
                        }
                    } else {
                        zJ = j(str);
                    }
                    System.out.println((Object) ("StartupHelper, isDeviceMatched, brand: " + Build.BRAND + ", model: " + Build.MODEL + ", api: " + Build.VERSION.SDK_INT + ", r: " + zJ));
                    return zJ;
                }
            } catch (Throwable th) {
                System.err.println("StartupHelper, isDeviceMatched, occur error: " + th);
                System.out.println((Object) "StartupHelper, isDeviceMatched, should not be here, return false");
                return false;
            }
        }
        System.out.println((Object) "StartupHelper, isDeviceMatched, config null or empty, return false");
        return false;
    }

    public final boolean e() {
        Intent intent;
        ComponentName component;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025769708")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1025769708", new Object[]{this})).booleanValue();
        }
        StartupContext startupContext = b;
        return (startupContext == null || (intent = startupContext.intent) == null || (component = intent.getComponent()) == null || (!i.a(component.getClassName(), "com.aliexpress.module.navigation.HttpDispatcherActivity") && !i.a(component.getClassName(), "com.aliexpress.module.navigation.DispatcherActivity"))) ? false : true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150735169")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("150735169", new Object[]{this})).booleanValue();
        }
        StartupContext startupContext = b;
        return startupContext != null && startupContext.isLaunchFromActivity();
    }

    public final boolean g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011275801")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2011275801", new Object[]{this, str})).booleanValue();
        }
        return "com.alibaba.aliexpress.live.view.LiveScrollListActivity".equals(str) || "com.alibaba.aliexpress.live.view.LiveScrollListActivityV2".equals(str);
    }

    public final boolean h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635976971")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-635976971", new Object[]{this, str})).booleanValue();
        }
        return "com.aliexpress.module.notification.ImNotificationDispatcherActivity".equals(str) || "com.aliexpress.module.view.im.ImConversationListActivity".equals(str) || "com.aliexpress.module.view.im.ImConversationDetailActivity".equals(str) || "com.aliexpress.module.view.im.ImOfficialMessageListActivity".equals(str) || "com.alibaba.aliexpress.live.view.LiveScrollListActivity".equals(str) || "com.alibaba.aliexpress.live.view.LiveScrollListActivityV2".equals(str);
    }

    public final boolean i(@Nullable StartupContext startupContext) {
        Intent intent;
        boolean zA;
        Intent intent2;
        ComponentName component;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129952670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("129952670", new Object[]{this, startupContext})).booleanValue();
        }
        if (startupContext != null && (intent = startupContext.intent) != null && intent.getCategories() != null && intent.getCategories().contains("android.intent.category.LAUNCHER")) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1542184780")) {
                zA = ((Boolean) iSurgeon2.surgeon$dispatch("1542184780", new Object[]{a})).booleanValue();
            } else {
                StartupContext startupContext2 = b;
                zA = (startupContext2 == null || (intent2 = startupContext2.intent) == null || (component = intent2.getComponent()) == null) ? false : i.a(component.getClassName(), "com.aliexpress.app.FirstActivity");
            }
            if (zA) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011e  */
    public final boolean j(String str) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1400625481")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1400625481", new Object[]{this, str})).booleanValue();
        }
        System.out.println((Object) android.taobao.windvane.embed.a.c("StartupHelper, isSingleDeviceMatched, config: ", str));
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    List listM = w.M(str, new String[]{","}, 0, 6);
                    if (listM.size() == 3 && !TextUtils.isEmpty((CharSequence) listM.get(0)) && !TextUtils.isEmpty((CharSequence) listM.get(1)) && !TextUtils.isEmpty((CharSequence) listM.get(2))) {
                        String str2 = Build.BRAND;
                        if (!str2.equals(listM.get(0))) {
                            if (!"*".equals(listM.get(0))) {
                                System.out.println((Object) ("StartupHelper, isSingleDeviceMatched, brand is " + str2 + " not match, return false"));
                                return false;
                            }
                            System.out.println((Object) ("StartupHelper, isSingleDeviceMatched, brand is " + str2 + " match *, continue compare"));
                        }
                        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                        if (!"*".equals(listM.get(1)) && !Build.MODEL.equals(listM.get(1))) {
                            z = false;
                        } else if (!"*".equals(listM.get(2))) {
                            if (w.u((CharSequence) listM.get(2), "_", false)) {
                                try {
                                    List listM2 = w.M((CharSequence) listM.get(2), new String[]{"_"}, 0, 6);
                                    int size = listM2.size();
                                    for (int i = 0; i < size; i++) {
                                        if (!strValueOf.equals(listM2.get(i))) {
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                                z = false;
                            } else if (!strValueOf.equals(listM.get(2))) {
                                z = false;
                            }
                        }
                        System.out.println((Object) ("StartupHelper, isSingleDeviceMatched, brand: " + Build.BRAND + ", model: " + Build.MODEL + ", api: " + Build.VERSION.SDK_INT + ", r: " + z));
                        return z;
                    }
                    System.out.println((Object) "StartupHelper, isSingleDeviceMatched, config invalid, return false");
                    return false;
                }
            } catch (Throwable th) {
                System.err.println("StartupHelper, isSingleDeviceMatched, occur error: " + th);
                System.out.println((Object) "StartupHelper, isSingleDeviceMatched, should not be here, return false");
                return false;
            }
        }
        System.out.println((Object) "StartupHelper, isSingleDeviceMatched, config null, return false");
        return false;
    }

    public final void k(@Nullable StartupContext startupContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-279391167")) {
            iSurgeon.surgeon$dispatch("-279391167", new Object[]{this, startupContext});
        } else {
            if (startupContext == null || !c.compareAndSet(false, true)) {
                return;
            }
            b = startupContext;
        }
    }
}
