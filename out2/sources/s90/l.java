package s90;

import android.app.Application;
import android.content.ComponentName;
import android.content.SharedPreferences;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.service.OrangeApiService;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nWakeUpServiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WakeUpServiceManager.kt\ncom/aliexpress/app/init/WakeUpServiceManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1869#2,2:114\n1869#2,2:117\n1#3:116\n*S KotlinDebug\n*F\n+ 1 WakeUpServiceManager.kt\ncom/aliexpress/app/init/WakeUpServiceManager\n*L\n70#1:114,2\n90#1:117,2\n*E\n"})
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();
    public static final SharedPreferences b = com.aidc.immortal.a.a.getSharedPreferences("WakeUpServiceManager", 0);

    public final void a(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477391484")) {
            iSurgeon.surgeon$dispatch("-1477391484", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                String string = InstrumentAPI.support(iSurgeon2, "1769576305") ? (String) iSurgeon2.surgeon$dispatch("1769576305", new Object[]{this}) : b.getString("wake_up_services_disabled", InitSecurityBridge.BLANK_STRING);
                if (string != null) {
                    for (String str : w.M(string, new String[]{"|"}, 0, 6)) {
                        boolean zA = kotlin.jvm.internal.i.a(str, "OrangeApiService");
                        l lVar = a;
                        if (zA) {
                            ComponentName componentName = new ComponentName(application, (Class<?>) OrangeApiService.class);
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1791000908")) {
                                iSurgeon3.surgeon$dispatch("-1791000908", new Object[]{lVar, application, componentName});
                            } else {
                                application.getPackageManager().setComponentEnabledSetting(componentName, 0, 1);
                            }
                        } else if (!w.E(str)) {
                            ComponentName componentName2 = new ComponentName(application, str);
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-1791000908")) {
                                iSurgeon4.surgeon$dispatch("-1791000908", new Object[]{lVar, application, componentName2});
                            } else {
                                application.getPackageManager().setComponentEnabledSetting(componentName2, 0, 1);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                com.aliexpress.service.utils.l.d("WakeUpServiceManager", th, new Object[0]);
            }
        }
    }

    public final void b(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1916372963")) {
            iSurgeon.surgeon$dispatch("-1916372963", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon2, "569286026");
                SharedPreferences sharedPreferences = b;
                String string = zSupport ? (String) iSurgeon2.surgeon$dispatch("569286026", new Object[]{this}) : sharedPreferences.getString("wake_up_services", "OrangeApiService");
                l lVar = a;
                if (string != null) {
                    for (String str : w.M(string, new String[]{"|"}, 0, 6)) {
                        if (kotlin.jvm.internal.i.a(str, "OrangeApiService")) {
                            ComponentName componentName = new ComponentName(application, (Class<?>) OrangeApiService.class);
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2033682693")) {
                                iSurgeon3.surgeon$dispatch("2033682693", new Object[]{lVar, application, componentName});
                            } else {
                                application.getPackageManager().setComponentEnabledSetting(componentName, 2, 1);
                            }
                        } else if (!w.E(str)) {
                            ComponentName componentName2 = new ComponentName(application, str);
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "2033682693")) {
                                iSurgeon4.surgeon$dispatch("2033682693", new Object[]{lVar, application, componentName2});
                            } else {
                                application.getPackageManager().setComponentEnabledSetting(componentName2, 2, 1);
                            }
                        }
                    }
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                String string2 = InstrumentAPI.support(iSurgeon5, "569286026") ? (String) iSurgeon5.surgeon$dispatch("569286026", new Object[]{this}) : sharedPreferences.getString("wake_up_services", "OrangeApiService");
                if (string2 != null) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "1431500158")) {
                        iSurgeon6.surgeon$dispatch("1431500158", new Object[]{lVar, string2});
                    } else {
                        sharedPreferences.edit().putString("wake_up_services_disabled", string2).commit();
                    }
                }
            } catch (Throwable th) {
                com.aliexpress.service.utils.l.d("WakeUpServiceManager", th, new Object[0]);
            }
        }
    }
}
