package rh;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.internal.o;
import com.alibaba.android.bindingx.core.internal.s;
import com.alibaba.android.bindingx.core.internal.w;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements rh.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f15668d = new HashMap(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f15669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f15670b = new HashMap(8);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f15671c;

    /* JADX INFO: renamed from: rh.a$a, reason: collision with other inner class name */
    public class C0184a implements g<rh.e, Context, h> {
        @Override // rh.a.g
        public final Object a(@NonNull Context context, @NonNull Object obj, Object[] objArr) {
            com.alibaba.android.bindingx.core.internal.i iVar = new com.alibaba.android.bindingx.core.internal.i(context, (h) obj, objArr);
            iVar.f9078r = new GestureDetector(context, iVar, new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper()));
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            iVar.f9080t = viewConfiguration.getScaledMaximumFlingVelocity();
            viewConfiguration.getScaledMinimumFlingVelocity();
            return iVar;
        }
    }

    public class b implements g<rh.e, Context, h> {
        @Override // rh.a.g
        public final Object a(@NonNull Context context, @NonNull Object obj, Object[] objArr) {
            com.alibaba.android.bindingx.core.internal.e eVar = new com.alibaba.android.bindingx.core.internal.e(context, (h) obj, objArr);
            eVar.f9066p = new int[2];
            eVar.f9067q = 1.0d;
            eVar.f9064n = new ScaleGestureDetector(context, eVar, new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper()));
            return eVar;
        }
    }

    public class c implements g<rh.e, Context, h> {
        @Override // rh.a.g
        public final Object a(@NonNull Context context, @NonNull Object obj, Object[] objArr) {
            com.alibaba.android.bindingx.core.internal.f fVar = new com.alibaba.android.bindingx.core.internal.f(context, (h) obj, objArr);
            s sVar = new s();
            sVar.f9137d = new int[2];
            sVar.f9138e = fVar;
            fVar.f9068n = sVar;
            return fVar;
        }
    }

    public class d implements g<rh.e, Context, h> {
        @Override // rh.a.g
        public final Object a(@NonNull Context context, @NonNull Object obj, Object[] objArr) {
            o oVar;
            com.alibaba.android.bindingx.core.internal.d dVar = new com.alibaba.android.bindingx.core.internal.d(context, (h) obj, objArr);
            dVar.f9048n = false;
            dVar.f9060z = new LinkedList<>();
            dVar.A = new w(0.0d);
            dVar.B = new w(1.0d);
            com.alibaba.android.bindingx.core.internal.d.a aVar = new com.alibaba.android.bindingx.core.internal.d.a();
            aVar.f9061a = 0.0d;
            aVar.f9062b = 0.0d;
            aVar.f9063c = 0.0d;
            dVar.C = aVar;
            synchronized (o.f9097q) {
                try {
                    if (o.f9096p == null) {
                        o.f9096p = new o(context);
                    }
                    oVar = o.f9096p;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            dVar.f9055u = oVar;
            return dVar;
        }
    }

    public class e implements g<rh.e, Context, h> {
        @Override // rh.a.g
        public final Object a(@NonNull Context context, @NonNull Object obj, Object[] objArr) {
            com.alibaba.android.bindingx.core.internal.h hVar = new com.alibaba.android.bindingx.core.internal.h(context, (h) obj, objArr);
            hVar.f9071n = 0L;
            hVar.f9073p = false;
            com.alibaba.android.bindingx.core.internal.b.ChoreographerFrameCallbackC0080b choreographerFrameCallbackC0080b = hVar.f9072o;
            if (choreographerFrameCallbackC0080b == null) {
                hVar.f9072o = com.alibaba.android.bindingx.core.internal.b.a();
                return hVar;
            }
            choreographerFrameCallbackC0080b.b();
            return hVar;
        }
    }

    public class f implements g<rh.e, Context, h> {
        @Override // rh.a.g
        public final Object a(@NonNull Context context, @NonNull Object obj, Object[] objArr) {
            return new com.alibaba.android.bindingx.core.internal.g(context, (h) obj, objArr);
        }
    }

    public interface g<Type, ParamA, ParamB> {
        Object a(@NonNull Context context, @NonNull Object obj, Object... objArr);
    }

    public a(@NonNull h hVar) {
        this.f15671c = hVar;
        a("pan", new C0184a());
        a("pinch", new b());
        a("rotation", new c());
        a("orientation", new d());
        a("timing", new e());
        a("spring", new f());
    }

    public final void a(String str, g<rh.e, Context, h> gVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f15670b.put(str, gVar);
    }
}
