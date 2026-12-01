package com.aliexpress.android.aeflash.monitor.page;

import android.app.Activity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.update.service.IUpdateService;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.sequences.v;
import kotlin.sequences.x;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ActivitySizeController {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final ActivitySizeController a;
    public static boolean b = true;

    @NotNull
    public static final LinkedList<WeakReference<Activity>> c;

    @NotNull
    public static final LinkedList<WeakReference<Activity>> d;

    @NotNull
    public static final LinkedList<WeakReference<Activity>> e;

    @NotNull
    public static a f;
    public static final int g;

    @NotNull
    public static b h;

    @NotNull
    public static final HashSet<String> i;

    @NotNull
    public static final HashSet<String> j;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "all")
        @NotNull
        public c a = new c();

        @JSONField(name = IGlobalHouyiService.Constant.TYPE_WEBVIEW)
        @NotNull
        public c b = new c();

        @JSONField(name = "weex")
        @NotNull
        public c c = new c();

        @NotNull
        public final c a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-614924584") ? (c) iSurgeon.surgeon$dispatch("-614924584", new Object[]{this}) : this.a;
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2008979200") ? (c) iSurgeon.surgeon$dispatch("2008979200", new Object[]{this}) : this.b;
        }

        @NotNull
        public final c c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1434699150") ? (c) iSurgeon.surgeon$dispatch("1434699150", new Object[]{this}) : this.c;
        }

        public final void d(@NotNull c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2116188426")) {
                iSurgeon.surgeon$dispatch("2116188426", new Object[]{this, cVar});
            } else {
                this.a = cVar;
            }
        }

        public final void e(@NotNull c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-903148574")) {
                iSurgeon.surgeon$dispatch("-903148574", new Object[]{this, cVar});
            } else {
                this.b = cVar;
            }
        }

        public final void f(@NotNull c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "873871532")) {
                iSurgeon.surgeon$dispatch("873871532", new Object[]{this, cVar});
            } else {
                this.c = cVar;
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final int b;
        public final int c;

        public b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1951314054") ? ((Integer) iSurgeon.surgeon$dispatch("1951314054", new Object[]{this})).intValue() : this.a;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1013356626") ? ((Integer) iSurgeon.surgeon$dispatch("-1013356626", new Object[]{this})).intValue() : this.c;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1793049272") ? ((Integer) iSurgeon.surgeon$dispatch("-1793049272", new Object[]{this})).intValue() : this.b;
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "high")
        public int a;

        @JSONField(name = "low")
        public int b;

        @JSONField(name = "medium")
        public int c;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1445219473") ? ((Integer) iSurgeon.surgeon$dispatch("1445219473", new Object[]{this})).intValue() : this.a;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-525643735") ? ((Integer) iSurgeon.surgeon$dispatch("-525643735", new Object[]{this})).intValue() : this.b;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "192057118") ? ((Integer) iSurgeon.surgeon$dispatch("192057118", new Object[]{this})).intValue() : this.c;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1573302152")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1573302152", new Object[]{this})).booleanValue();
            }
            return (this.a == 0 || this.b == 0 || this.c == 0) ? false : true;
        }

        public final void e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1763580721")) {
                iSurgeon.surgeon$dispatch("1763580721", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.a = i;
            }
        }

        public final void f(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1473218815")) {
                iSurgeon.surgeon$dispatch("-1473218815", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.b = i;
            }
        }

        public final void g(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1862002876")) {
                iSurgeon.surgeon$dispatch("-1862002876", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.c = i;
            }
        }
    }

    static {
        ActivitySizeController activitySizeController = new ActivitySizeController();
        a = activitySizeController;
        c = new LinkedList<>();
        d = new LinkedList<>();
        e = new LinkedList<>();
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("AEWeexActivity");
        hashSet.add("AIProductDetailActivity");
        hashSet.add("SimpleWebViewActivity");
        i = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("MainActivity");
        hashSet2.add("PlaceOrderActivity");
        hashSet2.add("OrderListActivity");
        hashSet2.add("AENewTrackingActivity");
        j = hashSet2;
        f = activitySizeController.a();
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        int deviceLevel = serviceInstance == null ? -1 : serviceInstance.getDeviceLevel();
        int i2 = 0;
        if (deviceLevel != -1) {
            if (deviceLevel == 1) {
                i2 = 1;
            } else if (deviceLevel == 2) {
                i2 = 2;
            }
        }
        g = i2;
        h = activitySizeController.c();
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke() {
                m178invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m178invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-744089512")) {
                    iSurgeon.surgeon$dispatch("-744089512", new Object[]{this});
                } else {
                    e eVar = e.a;
                    eVar.a(eVar.d(), i.l(Integer.valueOf(ActivitySizeController.g), "deviceLevel is "));
                }
            }
        });
        com.aliexpress.android.aeflash.ability.switcher.a aVar = com.aliexpress.android.aeflash.ability.switcher.a.a;
        activitySizeController.j(aVar.a("acControlStrategy", InitSecurityBridge.BLANK_STRING));
        activitySizeController.k(aVar.a("acUnderControlActivities", InitSecurityBridge.BLANK_STRING));
        activitySizeController.i(aVar.a("acIgnoreActivities", InitSecurityBridge.BLANK_STRING));
    }

    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521582431")) {
            return (a) iSurgeon.surgeon$dispatch("521582431", new Object[]{this});
        }
        a aVar = new a();
        c cVar = new c();
        cVar.e(20);
        cVar.g(15);
        cVar.f(10);
        l lVar = l.a;
        aVar.d(cVar);
        c cVar2 = new c();
        cVar2.e(5);
        cVar2.g(4);
        cVar2.f(3);
        aVar.e(cVar2);
        c cVar3 = new c();
        cVar3.e(5);
        cVar3.g(4);
        cVar3.f(3);
        aVar.f(cVar3);
        return aVar;
    }

    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430726074")) {
            iSurgeon.surgeon$dispatch("1430726074", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (b != z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1152105122")) {
                iSurgeon2.surgeon$dispatch("1152105122", new Object[]{this});
            } else {
                c.clear();
                d.clear();
                e.clear();
            }
        }
        b = z;
    }

    public final b c() {
        Object obj;
        Object obj2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708992569")) {
            return (b) iSurgeon.surgeon$dispatch("708992569", new Object[]{this});
        }
        a aVarA = a();
        try {
            obj = Result.constructor-impl(f.b().d() ? f.b() : aVarA.b());
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        c cVarB = aVarA.b();
        if (Result.isFailure-impl(obj)) {
            obj = cVarB;
        }
        c cVar = (c) obj;
        try {
            obj2 = Result.constructor-impl(f.c().d() ? f.c() : aVarA.c());
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(g.a(th2));
        }
        c cVarC = aVarA.c();
        if (Result.isFailure-impl(obj2)) {
            obj2 = cVarC;
        }
        c cVar2 = (c) obj2;
        try {
            obj3 = Result.constructor-impl(f.a().d() ? f.a() : aVarA.a());
        } catch (Throwable th3) {
            obj3 = Result.constructor-impl(g.a(th3));
        }
        c cVarA = aVarA.a();
        if (Result.isFailure-impl(obj3)) {
            obj3 = cVarA;
        }
        c cVar3 = (c) obj3;
        int i2 = g;
        if (i2 != 1) {
            return i2 != 2 ? new b(cVar3.a(), cVar2.a(), cVar.a()) : new b(cVar3.b(), cVar2.b(), cVar.b());
        }
        return new b(cVar3.c(), cVar2.c(), cVar.c());
    }

    public final void d(@NotNull Activity activity) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "361039299")) {
            iSurgeon.surgeon$dispatch("361039299", new Object[]{this, activity});
            return;
        }
        LinkedList<WeakReference<Activity>> linkedList = c;
        Iterator<T> it = linkedList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!i.a(((WeakReference) next).get(), activity));
        WeakReference weakReference = (WeakReference) next;
        if (weakReference == null) {
            return;
        }
        linkedList.remove(weakReference);
    }

    public final void e(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "116383143")) {
            iSurgeon.surgeon$dispatch("116383143", new Object[]{this, activity});
            return;
        }
        try {
            a.g();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void f(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1378972068")) {
            iSurgeon.surgeon$dispatch("-1378972068", new Object[]{this, activity});
            return;
        }
        if (b) {
            WeakReference<Activity> weakReference = new WeakReference<>(activity);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "427865044") ? ((Boolean) iSurgeon2.surgeon$dispatch("427865044", new Object[]{this, activity})).booleanValue() : j.contains(activity.getClass().getSimpleName())) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "318047073") ? ((Boolean) iSurgeon3.surgeon$dispatch("318047073", new Object[]{this, activity})).booleanValue() : i.contains(activity.getClass().getSimpleName())) {
                c.add(weakReference);
            }
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859798087")) {
            iSurgeon.surgeon$dispatch("-1859798087", new Object[]{this});
            return;
        }
        if (!b) {
            return;
        }
        LinkedList<WeakReference<Activity>> linkedList = c;
        int iA = h.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1044210386")) {
            iSurgeon2.surgeon$dispatch("1044210386", new Object[]{this, linkedList, Integer.valueOf(iA)});
            return;
        }
        try {
            int size = linkedList.size() - iA;
            while (true) {
                int i2 = size - 1;
                if (size <= 0) {
                    Result.constructor-impl(l.a);
                    return;
                }
                WeakReference<Activity> weakReferencePop = linkedList.pop();
                if (weakReferencePop != null) {
                    if (!linkedList.equals(linkedList)) {
                        linkedList.remove(weakReferencePop);
                    }
                    Activity activity = weakReferencePop.get();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                size = i2;
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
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
    public final void h(HashSet<String> hashSet, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2255022")) {
            iSurgeon.surgeon$dispatch("-2255022", new Object[]{this, hashSet, str});
            return;
        }
        if (str.length() == 0) {
            return;
        }
        HashSet hashSet2 = new HashSet();
        x xVarJ = v.j(v.f(y.y(w.M(str, new String[]{","}, 0, 6)), new kv1.l<String, Boolean>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController$updateActivitiesConfig$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final Boolean invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "989169841")) {
                    return (Boolean) iSurgeon2.surgeon$dispatch("989169841", new Object[]{this, str2});
                }
                i.f(str2, "str");
                return Boolean.valueOf((w.E(str2) || w.E(str2)) ? false : true);
            }
        }), new kv1.l<String, String>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController$updateActivitiesConfig$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke(@NotNull String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-636359379")) {
                    return (String) iSurgeon2.surgeon$dispatch("-636359379", new Object[]{this, str2});
                }
                i.f(str2, "str");
                String string = w.X(str2).toString();
                if (string != null) {
                    return t.p(w.Y(string).toString(), ",", InitSecurityBridge.BLANK_STRING);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        });
        Iterator it = xVarJ.a.iterator();
        while (it.hasNext()) {
            hashSet2.add((String) xVarJ.b.invoke(it.next()));
        }
        if (hashSet2.isEmpty()) {
            return;
        }
        hashSet.clear();
        hashSet.addAll(hashSet2);
    }

    public final void i(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836748799")) {
            iSurgeon.surgeon$dispatch("1836748799", new Object[]{this, str});
            return;
        }
        i.f(str, ManifestProperty.FetchType.CONFIG);
        HashSet<String> hashSet = j;
        h(hashSet, str);
        hashSet.add("MainActivity");
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController$updateIgnoreActivities$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m179invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1811896602")) {
                    iSurgeon2.surgeon$dispatch("1811896602", new Object[]{this});
                    return;
                }
                for (String str2 : ActivitySizeController.j) {
                    e eVar = e.a;
                    eVar.a(eVar.d(), i.l(str2, "ignoreActivities "));
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m179invoke();
                return l.a;
            }
        });
    }

    public final void j(@NotNull final String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-662444181")) {
            iSurgeon.surgeon$dispatch("-662444181", new Object[]{this, str});
            return;
        }
        i.f(str, ManifestProperty.FetchType.CONFIG);
        if (str.length() == 0) {
            return;
        }
        try {
            com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController$updateStrategy$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m180invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m180invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1197352359")) {
                        iSurgeon2.surgeon$dispatch("-1197352359", new Object[]{this});
                    } else {
                        e eVar = e.a;
                        eVar.a(eVar.d(), i.l(str, "config is arrived and it is "));
                    }
                }
            });
            obj = Result.constructor-impl((a) JSON.parseObject(str, a.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        a aVar = (a) obj;
        if (aVar == null) {
            return;
        }
        f = aVar;
        h = a.c();
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController$updateStrategy$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke() {
                m181invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m181invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1702910984")) {
                    iSurgeon2.surgeon$dispatch("-1702910984", new Object[]{this});
                    return;
                }
                e eVar = e.a;
                eVar.a(eVar.d(), "Parse config ok " + ActivitySizeController.h.a() + ' ' + ActivitySizeController.h.c() + ' ' + ActivitySizeController.h.b());
            }
        });
    }

    public final void k(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298350388")) {
            iSurgeon.surgeon$dispatch("-298350388", new Object[]{this, str});
            return;
        }
        i.f(str, ManifestProperty.FetchType.CONFIG);
        h(i, str);
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.ActivitySizeController$updateUnderControlActivities$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m182invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1419017895")) {
                    iSurgeon2.surgeon$dispatch("1419017895", new Object[]{this});
                    return;
                }
                for (String str2 : ActivitySizeController.i) {
                    e eVar = e.a;
                    eVar.a(eVar.d(), i.l(str2, "underControlActivities "));
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m182invoke();
                return l.a;
            }
        });
    }
}
