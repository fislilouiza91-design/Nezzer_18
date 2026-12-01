package com.aliexpress.module.traffic;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p implements t, Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile p f38677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Handler f38678f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f38681c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38682d = false;

    public p(Context context) {
        this.f38680b = false;
        this.f38679a = context.getApplicationContext();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541726891")) {
            iSurgeon.surgeon$dispatch("-1541726891", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "startLoadGoogleAdid callThread: " + Thread.currentThread().getName(), new Object[0]);
        synchronized (this) {
            this.f38680b = false;
        }
        new n(this).start();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void c(p pVar) {
        xh1.a.C1062a c1062aA;
        String strF;
        pVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1887443683")) {
            iSurgeon.surgeon$dispatch("1887443683", new Object[]{pVar});
            return;
        }
        if (pVar.f38680b) {
            return;
        }
        com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "loadFromGoogleLocked", new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1053436214");
        Context context = pVar.f38679a;
        if (zSupport) {
            c1062aA = (xh1.a.C1062a) iSurgeon2.surgeon$dispatch("-1053436214", new Object[]{pVar, context});
        } else {
            try {
                c1062aA = xh1.a.a(context);
            } catch (Throwable th2) {
                HashMap map = new HashMap();
                com.alibaba.sky.auth.user.pojo.a.d(th2, map, "errorMsg", "GoogleAdInfoImpl_getAdidInfo", map);
                com.aliexpress.service.utils.l.b("Traffic.GoogleAdInfoImpl", "getAdidInfo error", th2, new Object[0]);
                c1062aA = null;
            }
        }
        Handler handler = f38678f;
        if (c1062aA != null) {
            pVar.f38682d = c1062aA.f73050b;
            StringBuilder sb2 = new StringBuilder("read advertId from google, advertId: ");
            strF = c1062aA.f73049a;
            sb2.append(strF);
            sb2.append(", mIsLimitAdTrackingEnabled: ");
            sb2.append(pVar.f38682d);
            com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", sb2.toString(), new Object[0]);
            if (!TextUtils.isEmpty(strF)) {
                if (com.aliexpress.service.utils.t.f39302a) {
                    handler.postDelayed(new o(pVar, strF), 5000L);
                } else {
                    pVar.f(strF);
                }
                com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", android.taobao.windvane.embed.a.c("write advertId to db, advertId: ", strF), new Object[0]);
                jb0.a.t().p("advertId", strF);
            }
        } else {
            strF = jb0.a.t().f("advertId");
            com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", android.taobao.windvane.embed.a.c("downgrade read advertId from db, advertId: ", strF), new Object[0]);
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("loadFromGoogleLocked final advertId: ", strF, ", mIsLimitAdTrackingEnabled: ");
        sbA.append(pVar.f38682d);
        com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", sbA.toString(), new Object[0]);
        pVar.f38680b = true;
        if (TextUtils.isEmpty(strF)) {
            pVar.f38681c = "";
        } else {
            pVar.f38681c = strF;
        }
        ke.i.f57705i = pVar.f38681c;
        if (com.aliexpress.service.utils.t.f39302a) {
            handler.postDelayed(pVar, 5000L);
        } else {
            handler.post(pVar);
        }
        pVar.notifyAll();
    }

    public static p e(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1077772694")) {
            return (p) iSurgeon.surgeon$dispatch("1077772694", new Object[]{context});
        }
        if (f38677e == null) {
            synchronized (p.class) {
                try {
                    if (f38677e == null) {
                        if (context == null && (context = com.aidc.immortal.a.f8351a) == null) {
                            throw new Error("context can not be null");
                        }
                        f38677e = new p(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38677e;
    }

    @Override // com.aliexpress.module.traffic.t
    public final String a() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702695680")) {
            return (String) iSurgeon.surgeon$dispatch("-1702695680", new Object[]{this});
        }
        com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "getAdid thread: " + Thread.currentThread().getName(), new Object[0]);
        if (this.f38680b) {
            com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "getAdid no lock mAdvertId: " + this.f38681c, new Object[0]);
            return this.f38681c;
        }
        synchronized (this) {
            d();
            com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "getAdid locked mAdvertId: " + this.f38681c, new Object[0]);
            str = this.f38681c;
        }
        return str;
    }

    @Override // com.aliexpress.module.traffic.t
    public final boolean b() {
        boolean z12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184883516")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-184883516", new Object[]{this})).booleanValue();
        }
        if (this.f38680b) {
            com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "isLimitAdTrackingEnabled no lock mIsLimitAdTrackingEnabled: " + this.f38682d, new Object[0]);
            return this.f38682d;
        }
        synchronized (this) {
            d();
            com.aliexpress.service.utils.l.e("Traffic.GoogleAdInfoImpl", "isLimitAdTrackingEnabled locked mIsLimitAdTrackingEnabled: " + this.f38682d, new Object[0]);
            z12 = this.f38682d;
        }
        return z12;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772707919")) {
            iSurgeon.surgeon$dispatch("1772707919", new Object[]{this});
            return;
        }
        while (!this.f38680b) {
            try {
                wait();
            } catch (InterruptedException e12) {
                HashMap map = new HashMap();
                map.put("errorMsg", e12.getMessage());
                aj1.j.g("GoogleAdInfoImpl_awaitLoadedLocked", map);
            }
        }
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
    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127822929")) {
            iSurgeon.surgeon$dispatch("-127822929", new Object[]{this, str});
            return;
        }
        try {
            if (new Random().nextInt(2) == 0 || TextUtils.isEmpty(str)) {
                return;
            }
            String strF = jb0.a.t().f("advertId");
            if (TextUtils.isEmpty(strF)) {
                return;
            }
            boolean zEquals = str.equals(strF);
            Context context = this.f38679a;
            if (zEquals) {
                HashMap map = new HashMap();
                map.put("utdid", ne.a.c(context));
                map.put("adid", str);
                map.put(WidgetConstant.CHANNEL, wa0.a.a());
                aj1.j.e(TrafficTrackEventId.TRAFFIC_ADID_NOT_CHANGED, map);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("utdid", ne.a.c(context));
            map2.put("adid", str);
            map2.put("oldAdid", strF);
            map2.put(WidgetConstant.CHANNEL, wa0.a.a());
            aj1.j.e(TrafficTrackEventId.TRAFFIC_ADID_CHANGED, map2);
        } catch (Exception e12) {
            HashMap map3 = new HashMap();
            com.facebook.m.d(e12, map3, "errorMsg", "GoogleAdInfoImpl_trackAdidChangedEvent", map3);
            com.aliexpress.service.utils.l.d("Traffic.GoogleAdInfoImpl", e12, new Object[0]);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180880343")) {
            iSurgeon.surgeon$dispatch("-1180880343", new Object[]{this});
            return;
        }
        if (new Random().nextInt(2) == 0) {
            return;
        }
        HashMap map = new HashMap();
        Context context = this.f38679a;
        map.put("utdid", ne.a.c(context));
        map.put("adid", this.f38681c);
        map.put(WidgetConstant.CHANNEL, wa0.a.a());
        aj1.j.e(TrafficTrackEventId.TRAFFIC_GET_ADID, map);
        if (TextUtils.isEmpty(this.f38681c)) {
            HashMap map2 = new HashMap();
            map2.put("utdid", ne.a.c(context));
            map2.put("adid", this.f38681c);
            map2.put(WidgetConstant.CHANNEL, wa0.a.a());
            aj1.j.e(TrafficTrackEventId.TRAFFIC_GET_ADID_FAILED, map2);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("utdid", ne.a.c(context));
        map3.put("adid", this.f38681c);
        map3.put(WidgetConstant.CHANNEL, wa0.a.a());
        aj1.j.e(TrafficTrackEventId.TRAFFIC_GET_ADID_SUCCESS, map3);
    }
}
