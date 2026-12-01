package ou;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: ou.a$a, reason: collision with other inner class name */
    public static final class ViewOnAttachStateChangeListenerC0176a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-604198701")) {
                iSurgeon.surgeon$dispatch("-604198701", new Object[]{this, view});
                return;
            }
            i.f(view, "v");
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.h.c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-690862960")) {
                iSurgeon.surgeon$dispatch("-690862960", new Object[]{this, view});
            } else {
                i.f(view, "v");
            }
        }
    }

    public static WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316547888")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-316547888", new Object[]{view, windowInsetsCompat});
        }
        i.f(view, "v");
        WindowInsetsCompat.k kVar = windowInsetsCompat.a;
        int iMax = Math.max(kVar.f(8).d, kVar.f(2).d);
        if (view.getPaddingBottom() != iMax) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), iMax);
        }
        return windowInsetsCompat;
    }

    public static final void b(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947315030")) {
            iSurgeon.surgeon$dispatch("947315030", new Object[]{view});
            return;
        }
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        a8.a aVar = new a8.a(2);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(view, aVar);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0176a());
        if (view.isAttachedToWindow()) {
            ViewCompat.h.c(view);
        }
    }

    public static final void c(@Nullable Window window) {
        g2.d bVar;
        g2.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651371444")) {
            iSurgeon.surgeon$dispatch("651371444", new Object[]{window});
            return;
        }
        if (Build.VERSION.SDK_INT >= 35 && window != null) {
            View decorView = window.getDecorView();
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                dVar = new g2.d(window);
            } else {
                if (i >= 26) {
                    bVar = new g2.c(window, decorView);
                } else {
                    bVar = i >= 23 ? new g2.b(window, decorView) : new g2.a(window, decorView);
                }
                dVar = bVar;
            }
            dVar.a(true);
        }
    }
}
