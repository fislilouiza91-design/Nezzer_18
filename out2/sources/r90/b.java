package r90;

import aa0.t0;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpresshd.home.ui.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.FirstActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.navigation.l;
import com.aliexpress.module.navigation.newtraffic.TrafficLandingActivity;
import com.aliexpress.service.nav.Nav;
import dh0.m;
import dh0.o;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import x40.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements Handler.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] e = {"com.aliexpress", "com.alibaba.aliexpress", "com.alibaba.ae", "com.alibaba.aliexpresshd", "com.alibaba.ugc"};
    public static boolean f = false;
    public static boolean g = false;

    @Nullable
    public final Handler.Callback a;
    public final AEApp b;
    public final PackageManager c;
    public final HashMap d = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable Handler.Callback callback, AEApp aEApp) {
        this.a = callback;
        this.b = aEApp;
        this.c = aEApp.getPackageManager();
    }

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    public static void a(@NonNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978641785")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1978641785", new Object[]{aEApp})).getClass();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1347844836") ? ((Boolean) iSurgeon2.surgeon$dispatch("1347844836", new Object[]{aEApp})).booleanValue() : true) {
            try {
                ISurgeon iSurgeon3 = $surgeonFlag;
                Object objSurgeon$dispatch = InstrumentAPI.support(iSurgeon3, "785229359") ? iSurgeon3.surgeon$dispatch("785229359", new Object[0]) : Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("mH");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(objSurgeon$dispatch);
                Field declaredField2 = Handler.class.getDeclaredField("mCallback");
                declaredField2.setAccessible(true);
                Handler.Callback callback = (Handler.Callback) declaredField2.get(handler);
                declaredField2.set(handler, new b(callback, aEApp));
                declaredField2.setAccessible(false);
                declaredField.setAccessible(false);
                g20.b.a("ActivityThreadHDelegate, delegate successfully, callback: " + callback, new Object[0]);
            } catch (Throwable th) {
                g20.b.b("linkx", "ActivityThreadHDelegate, error occurred when delegating", th);
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577502092")) {
            iSurgeon.surgeon$dispatch("577502092", new Object[]{this});
        } else {
            o.b.b(new p(this, 3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context, com.aliexpress.app.AEApp] */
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
    public final void c(Message message) {
        Intent intent;
        boolean zBooleanValue;
        boolean zEquals;
        boolean zBooleanValue2;
        Intent intent2;
        ComponentName component;
        String strS;
        boolean zBooleanValue3 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258988852")) {
            iSurgeon.surgeon$dispatch("-1258988852", new Object[]{this, message});
            return;
        }
        t0 t0Var = t0.a;
        boolean zB = t0Var.b();
        ?? r5 = this.b;
        if (zB) {
            if (r5 != 0) {
                t0Var.c(r5);
            }
        } else if (g && StartupAB.G().S()) {
            new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.module.placeorder.biz.ui.a(this, 1), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        } else {
            b();
        }
        StartupContext startupContextD = ov.a.d(message);
        if (startupContextD == null || (intent = startupContextD.intent) == null) {
            return;
        }
        Set<String> categories = intent.getCategories();
        if (categories != null && categories.contains("android.intent.category.LAUNCHER")) {
            ComponentName component2 = startupContextD.intent.getComponent();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1169705043")) {
                zBooleanValue3 = ((Boolean) iSurgeon2.surgeon$dispatch("1169705043", new Object[]{this, component2})).booleanValue();
            } else if (component2 != null && !m.a.a() && "com.aliexpress.app.FirstActivity".equals(component2.getClassName()) && yu0.c.a()) {
                zBooleanValue3 = true;
            }
            if (zBooleanValue3) {
                return;
            }
            if (startupContextD.isLaunchFromActivity()) {
                e.a.p0();
                strS = l.q().s();
            } else {
                strS = InitSecurityBridge.BLANK_STRING;
            }
            if (TextUtils.isEmpty(strS)) {
                startupContextD.intent.setComponent(new ComponentName((Context) com.aidc.immortal.a.a, "com.alibaba.aliexpresshd.home.ui.MainActivity"));
                return;
            }
            startupContextD.intent.setComponent(new ComponentName((Context) com.aidc.immortal.a.a, "com.aliexpress.module.navigation.HttpDispatcherActivity"));
            startupContextD.intent.setData(Uri.parse(strS));
            startupContextD.intent.putExtra("fromNewDDL", true);
            return;
        }
        ComponentName component3 = startupContextD.intent.getComponent();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "623268290")) {
            if (component3 != null) {
                String className = component3.getClassName();
                String[] strArr = e;
                int i = 0;
                while (true) {
                    if (i >= 5) {
                        zBooleanValue = false;
                        break;
                    } else {
                        if (className.startsWith(strArr[i])) {
                            zBooleanValue = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                zBooleanValue = false;
                break;
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("623268290", new Object[]{this, component3})).booleanValue();
        }
        if (zBooleanValue) {
            startupContextD.intent.setExtrasClassLoader(r5.getClassLoader());
            if (startupContextD.intent.getBooleanExtra("is_internal_nav", false)) {
                return;
            }
            ComponentName component4 = startupContextD.intent.getComponent();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1950303566")) {
                zEquals = ((Boolean) iSurgeon4.surgeon$dispatch("1950303566", new Object[]{this, component4})).booleanValue();
            } else if (component4 == null) {
                zEquals = false;
            } else {
                HashMap map = this.d;
                if (map.containsKey(component4.getClassName())) {
                    zEquals = Boolean.TRUE.equals(map.get(component4.getClassName()));
                } else {
                    try {
                        boolean z = this.c.getActivityInfo(component4, 128).exported;
                        map.put(component4.getClassName(), Boolean.valueOf(z));
                        zEquals = z;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        zEquals = false;
                    }
                }
            }
            if (zEquals) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-813971224")) {
                    zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("-813971224", new Object[]{this, startupContextD})).booleanValue();
                } else if (f || (intent2 = startupContextD.intent) == null || intent2.getData() == null || !yu0.c.a()) {
                    f = true;
                    zBooleanValue2 = false;
                } else {
                    Intent intent3 = startupContextD.intent;
                    intent3.putExtra(FirstActivity.REDIRECT_URL, intent3.getData().toString());
                    if (startupContextD.intent.getComponent() != null) {
                        Intent intent4 = startupContextD.intent;
                        intent4.putExtra(FirstActivity.FROM_COMPONENT, intent4.getComponent().getClassName());
                    }
                    startupContextD.intent.setComponent(new ComponentName((Context) r5, (Class<?>) FirstActivity.class));
                    f = true;
                    zBooleanValue2 = true;
                }
                if (zBooleanValue2) {
                    return;
                }
                Uri data = startupContextD.intent.getData();
                ComponentName componentNameF = Nav.f(com.aidc.immortal.a.a, data, com.aliexpress.android.countryregion.sdk.a.a().b().a);
                if (componentNameF != null) {
                    startupContextD.intent.setComponent(componentNameF);
                }
                Intent intentJ = l.q().j(startupContextD, (AEApp) r5, x90.b.a.a());
                if (intentJ != null) {
                    startupContextD.intent.setComponent(intentJ.getComponent());
                    startupContextD.intent.setData(intentJ.getData());
                    startupContextD.intent.putExtras(intentJ);
                    if (intentJ.getCategories() == null || intentJ.getCategories().isEmpty()) {
                        return;
                    }
                    Iterator<String> it = intentJ.getCategories().iterator();
                    while (it.hasNext()) {
                        startupContextD.intent.addCategory(it.next());
                    }
                    return;
                }
                if (data != null) {
                    startupContextD.intent.putExtra("fromTraffic", true);
                    if (a.a.b(startupContextD.intent)) {
                        return;
                    }
                    Intent intent5 = startupContextD.intent;
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "337165024")) {
                        zBooleanValue3 = ((Boolean) iSurgeon6.surgeon$dispatch("337165024", new Object[]{this, intent5})).booleanValue();
                    } else if (intent5 != null && (component = intent5.getComponent()) != null) {
                        String className2 = component.getClassName();
                        if ("com.aliexpress.module.navigation.HttpDispatcherActivity".equals(className2) || "com.aliexpress.module.navigation.DispatcherActivity".equals(className2)) {
                            zBooleanValue3 = true;
                        }
                    }
                    if (zBooleanValue3) {
                        Uri data2 = startupContextD.intent.getData();
                        if (data2 != null) {
                            au0.e eVar = new au0.e();
                            String string = data2.toString();
                            if (eVar.g(string)) {
                                eVar.e(string, startupContextD.referrer);
                            }
                            au0.d.a.c(data2.toString(), eVar);
                        }
                        startupContextD.intent.setComponent(new ComponentName((Context) com.aidc.immortal.a.a, (Class<?>) TrafficLandingActivity.class));
                    }
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443654045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-443654045", new Object[]{this, message})).booleanValue();
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 34) {
            com.aliexpress.app.launch.a aVar = com.aliexpress.app.launch.a.a;
            AEApp aEApp = this.b;
            aVar.d(aEApp, message);
            aVar.e(aEApp);
        }
        try {
            if (i < 28) {
                if (message.what == 100) {
                    c(message);
                }
            } else if (message.what == 159) {
                c(message);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Handler.Callback callback = this.a;
        return callback != null && callback.handleMessage(message);
    }
}
