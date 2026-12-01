package da0;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEventSource;
import androidx.core.view.a0;
import androidx.core.view.e0;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreloadClassInfoCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreloadClassInfoCache.kt\ncom/aliexpress/app/preloadclass/PreloadClassInfoCache\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,48:1\n13472#2,2:49\n*S KotlinDebug\n*F\n+ 1 PreloadClassInfoCache.kt\ncom/aliexpress/app/preloadclass/PreloadClassInfoCache\n*L\n39#1:49,2\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull BaseInitApplication baseInitApplication) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023971785")) {
            iSurgeon.surgeon$dispatch("1023971785", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "context");
        try {
            Class<?> cls = Class.forName("androidx.lifecycle.ClassesInfoCache");
            Field declaredField = cls.getDeclaredField("sInstance");
            declaredField.setAccessible(true);
            Method declaredMethod = cls.getDeclaredMethod("hasLifecycleMethods", Class.class);
            declaredMethod.setAccessible(true);
            Object obj2 = declaredField.get(null);
            Class[] clsArr = {w.class, x.class, ViewParent.class, ViewManager.class, ViewGroup.class, View.class, a0.class, e0.class, SwipeRefreshLayout.class, Drawable.Callback.class, AccessibilityEventSource.class};
            for (int i = 0; i < 11; i++) {
                Class cls2 = clsArr[i];
                System.out.println((Object) ("PreloadClassInfoCache name: " + cls2.getName()));
                declaredMethod.invoke(obj2, cls2);
                System.out.println((Object) ("PreloadClassInfoCache success name: " + cls2.getName()));
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
