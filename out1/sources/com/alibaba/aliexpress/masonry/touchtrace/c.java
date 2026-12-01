package com.alibaba.aliexpress.masonry.touchtrace;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import android.view.CompatWindowCallbackProxy;
import android.view.MotionEvent;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.aliexpress.app.AEApp;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import ke.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile c f7874h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AEApp f7875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f7876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.alibaba.aliexpress.masonry.touchtrace.a f7877c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f7880f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f7881g = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7878d = 10;

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
            try {
                c cVar = c.this;
                int i10 = cVar.f7879e + 1;
                cVar.f7879e = i10;
                int i11 = cVar.f7878d;
                if (i11 <= 0 || i10 <= i11) {
                    if (cVar.f7876b.contains(activity.getClass().getName())) {
                        c.a(c.this, activity);
                        if (activity instanceof FragmentActivity) {
                            ((FragmentActivity) activity).getSupportFragmentManager().U(c.this.f7881g, true);
                            k.a.b("TouchTraceWindowHook", "watch fragments of ".concat(activity.getClass().getName()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                k.a.b("TouchTraceWindowHook", "activityCreatedCount=" + c.this.f7879e + " exceeded stopAfterActivityCount=" + c.this.f7878d + ", uninstall");
                com.alibaba.aliexpress.masonry.touchtrace.a.f7852i = false;
                c cVar2 = c.f7874h;
                if (cVar2 != null) {
                    cVar2.f7875a.unregisterActivityLifecycleCallbacks(cVar2.f7880f);
                    c.f7874h = null;
                }
                k.a.b("TouchTrace", "uninstall completed");
            } catch (Throwable th2) {
                k.a.c("TouchTraceWindowHook", "onActivityCreated failed", th2);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NonNull Activity activity) {
        }
    }

    public class b extends FragmentManager.FragmentLifecycleCallbacks {
        public b() {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            boolean zA;
            if (fragment instanceof n) {
                final n nVar = (n) fragment;
                final c cVar = c.this;
                cVar.getClass();
                try {
                    final Dialog dialog = nVar.getDialog();
                    if (dialog != null && dialog.getWindow() != null) {
                        final Window.Callback callback = dialog.getWindow().getCallback();
                        if (callback != null && !Proxy.isProxyClass(callback.getClass())) {
                            try {
                                zA = w.a.a(dialog.getContext(), dialog.getWindow(), new CompatWindowCallbackProxy(callback) { // from class: com.alibaba.aliexpress.masonry.touchtrace.TouchTraceWindowHook$4
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // android.view.CompatWindowCallbackProxy, java.lang.reflect.InvocationHandler
                                    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                                        if (objArr != null && objArr.length == 1 && (objArr[0] instanceof MotionEvent) && "dispatchTouchEvent".equals(method.getName())) {
                                            n nVar2 = nVar;
                                            Dialog dialog2 = dialog;
                                            MotionEvent motionEvent = (MotionEvent) objArr[0];
                                            c cVar2 = cVar;
                                            cVar2.getClass();
                                            try {
                                                Window window = dialog2.getWindow();
                                                FragmentActivity activity = nVar2.getActivity();
                                                if (window != null && activity != null) {
                                                    cVar2.f7877c.a(dialog2.getContext(), window.getDecorView(), nVar2.getChildFragmentManager(), nVar2 instanceof f ? (f) nVar2 : null, activity.getClass().getName(), motionEvent);
                                                }
                                            } catch (Throwable th2) {
                                                k.a.c("TouchTraceWindowHook", "dispatch dialog failed", th2);
                                            }
                                        }
                                        return method.invoke(this.f611a, objArr);
                                    }
                                });
                            } catch (Throwable unused) {
                                zA = false;
                            }
                            StringBuilder sb2 = new StringBuilder("attachDialog ");
                            sb2.append(nVar.getClass().getName());
                            sb2.append(" origin=");
                            sb2.append(callback.getClass().getName());
                            sb2.append(" ");
                            sb2.append(zA ? "ok" : AHERecyclerLayout.LOAD_MORE_FAIL_STRING);
                            k.a.b("TouchTraceWindowHook", sb2.toString());
                            return;
                        }
                        k.a.b("TouchTraceWindowHook", "attachDialog SKIP callback=".concat(callback == null ? "null" : "alreadyProxy"));
                        return;
                    }
                    k.a.b("TouchTraceWindowHook", "attachDialog SKIP no dialog/window ".concat(nVar.getClass().getName()));
                } catch (Throwable th2) {
                    k.a.c("TouchTraceWindowHook", "attachDialog failed ".concat(nVar.getClass().getName()), th2);
                }
            }
        }
    }

    public c(AEApp aEApp, HashSet hashSet, com.alibaba.aliexpress.masonry.touchtrace.a aVar) {
        this.f7875a = aEApp;
        this.f7876b = hashSet;
        this.f7877c = aVar;
    }

    public static void a(final c cVar, final Activity activity) {
        boolean zA;
        cVar.getClass();
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        final Window.Callback callback = window.getCallback();
        if (callback == null || Proxy.isProxyClass(callback.getClass())) {
            StringBuilder sb2 = new StringBuilder("attachActivity SKIP ");
            sb2.append(activity.getClass().getName());
            sb2.append(" callback=");
            sb2.append(callback == null ? "null" : "alreadyProxy");
            k.a.b("TouchTraceWindowHook", sb2.toString());
            return;
        }
        try {
            zA = w.a.a(activity, activity.getWindow(), new CompatWindowCallbackProxy(callback) { // from class: com.alibaba.aliexpress.masonry.touchtrace.TouchTraceWindowHook$3
                /* JADX WARN: Multi-variable type inference failed */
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
                @Override // android.view.CompatWindowCallbackProxy, java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    if (objArr != null && objArr.length == 1 && (objArr[0] instanceof MotionEvent) && "dispatchTouchEvent".equals(method.getName())) {
                        Activity activity2 = activity;
                        MotionEvent motionEvent = (MotionEvent) objArr[0];
                        c cVar2 = this.f7848c;
                        cVar2.getClass();
                        try {
                            a aVar = cVar2.f7877c;
                            aVar.getClass();
                            aVar.a(activity2, activity2.getWindow().getDecorView(), activity2 instanceof FragmentActivity ? ((FragmentActivity) activity2).getSupportFragmentManager() : null, activity2 instanceof f ? (f) activity2 : null, activity2.getClass().getName(), motionEvent);
                        } catch (Throwable th2) {
                            k.a.c("TouchTraceWindowHook", "dispatch activity failed", th2);
                        }
                    }
                    return method.invoke(this.f611a, objArr);
                }
            });
        } catch (Throwable unused) {
            zA = false;
        }
        StringBuilder sb3 = new StringBuilder("attachActivity ");
        sb3.append(activity.getClass().getName());
        sb3.append(" origin=");
        sb3.append(callback.getClass().getName());
        sb3.append(" ");
        sb3.append(zA ? "ok" : AHERecyclerLayout.LOAD_MORE_FAIL_STRING);
        k.a.b("TouchTraceWindowHook", sb3.toString());
    }
}
