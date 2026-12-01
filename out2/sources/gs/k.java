package gs;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.LinkedHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @Override // gs.f, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107392204")) {
            iSurgeon.surgeon$dispatch("107392204", new Object[]{this, activity, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        super.onActivityCreated(activity, bundle);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (l.a(activity)) {
                com.aliexpress.adc.utils.d dVar = com.aliexpress.adc.utils.d.a;
                dVar.g("onActivityCreatedDuration 1 = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                this.a.put(Integer.valueOf(activity.hashCode()), new j());
                dVar.g("onActivityCreatedDuration = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            if (l.b(activity)) {
                com.aliexpress.adc.utils.d.a.g("onActivityCreatedDuration 2 = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (activity instanceof FragmentActivity) {
                    ((FragmentActivity) activity).getSupportFragmentManager().U(new g(), true);
                }
            }
            com.aliexpress.adc.utils.d.a.g("onActivityCreatedDuration = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // gs.f, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782507191")) {
            iSurgeon.surgeon$dispatch("1782507191", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        super.onActivityDestroyed(activity);
        LinkedHashMap linkedHashMap = this.a;
        try {
            j jVar = (j) linkedHashMap.get(Integer.valueOf(activity.hashCode()));
            if (jVar != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                jVar.e();
                linkedHashMap.remove(Integer.valueOf(activity.hashCode()));
                com.aliexpress.adc.utils.d.a.g("onActivityDestroyedDuration = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // gs.f, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2072717049")) {
            iSurgeon.surgeon$dispatch("2072717049", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        super.onActivityResumed(activity);
        if (activity instanceof AEBasicActivity) {
            try {
                j jVar = (j) this.a.get(Integer.valueOf(activity.hashCode()));
                if (jVar != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    jVar.f((AEBasicActivity) activity);
                    com.aliexpress.adc.utils.d.a.g("onActivityResumedDuration = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
