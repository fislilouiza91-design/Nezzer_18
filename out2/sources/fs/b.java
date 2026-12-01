package fs;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import as.j;
import as.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nScrollEnhancedHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollEnhancedHandler.kt\ncom/aliexpress/adc/webview/impl/uc/ScrollEnhancedHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1855#2,2:118\n*S KotlinDebug\n*F\n+ 1 ScrollEnhancedHandler.kt\ncom/aliexpress/adc/webview/impl/uc/ScrollEnhancedHandler\n*L\n28#1:118,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final View b;

    @NotNull
    public final ViewGroup c;

    @Nullable
    public com.aliexpress.adc.dev.devtools.pannel.e d;

    @Nullable
    public l e;
    public boolean f;

    @NotNull
    public final ArrayList<j> g;

    public b(@NotNull Context context, @NotNull View view, @NotNull ViewGroup viewGroup) {
        i.f(context, "context");
        i.f(view, "coreView");
        this.a = context;
        this.b = view;
        this.c = viewGroup;
        this.g = new ArrayList<>();
    }

    public final void a(@Nullable j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545729416")) {
            iSurgeon.surgeon$dispatch("1545729416", new Object[]{this, jVar});
        } else {
            if (jVar == null) {
                return;
            }
            ArrayList<j> arrayList = this.g;
            if (arrayList.contains(jVar)) {
                return;
            }
            arrayList.add(jVar);
        }
    }

    public final void b(@NotNull MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2111241538")) {
            iSurgeon.surgeon$dispatch("2111241538", new Object[]{this, motionEvent});
            return;
        }
        i.f(motionEvent, "event");
        if (!this.f) {
            Iterator<j> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f = true;
        }
        com.aliexpress.adc.dev.devtools.pannel.e eVar = null;
        try {
            if (motionEvent.getAction() == 0) {
                ViewPager viewPagerD = d(this.c);
                ViewPager viewPager = viewPagerD instanceof ViewPager ? viewPagerD : null;
                if (viewPager != null) {
                    viewPager.requestDisallowInterceptTouchEvent(true);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1840591638")) {
            iSurgeon2.surgeon$dispatch("-1840591638", new Object[]{this, motionEvent});
        } else if (motionEvent.getAction() == 0 && motionEvent.getAction() == 0) {
            try {
                View view = this.b;
                if (view.getScrollY() <= 0) {
                    view.scrollTo(0, 1);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1959194237")) {
            eVar = (com.aliexpress.adc.dev.devtools.pannel.e) iSurgeon3.surgeon$dispatch("1959194237", new Object[]{this});
        } else if (com.aliexpress.adc.utils.j.a.f()) {
            if (this.d == null) {
                this.d = new com.aliexpress.adc.dev.devtools.pannel.e(this.a);
            }
            eVar = this.d;
        }
        if (eVar != null) {
            eVar.b(motionEvent);
        }
    }

    public final void c(int i, int i2, int i3) {
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052708953")) {
            iSurgeon.surgeon$dispatch("1052708953", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        try {
            ViewPager viewPagerD = d(this.c);
            ViewPager viewPager = viewPagerD instanceof ViewPager ? viewPagerD : null;
            if (viewPager != null) {
                viewPager.requestDisallowInterceptTouchEvent(false);
            }
            l lVar = this.e;
            if (lVar != null) {
                if (i < 0) {
                    z = false;
                    z2 = true;
                }
                lVar.a(i2, i3, z, z2);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ViewParent d(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001123335")) {
            return (ViewParent) iSurgeon.surgeon$dispatch("-1001123335", new Object[]{this, view});
        }
        ViewParent parent = view.getParent();
        return (!(parent instanceof ViewPager) && (parent instanceof View)) ? d((View) parent) : parent;
    }

    public final void e(@Nullable l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626501419")) {
            iSurgeon.surgeon$dispatch("1626501419", new Object[]{this, lVar});
        } else {
            this.e = lVar;
        }
    }
}
