package gs;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.LinkedHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends FragmentManager.FragmentLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public final boolean a(Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547083969")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-547083969", new Object[]{this, fragment})).booleanValue();
        }
        if (!(fragment instanceof AEBasicFragment)) {
            return false;
        }
        FragmentActivity activity = ((AEBasicFragment) fragment).getActivity();
        String simpleName = activity != null ? activity.getClass().getSimpleName() : null;
        String simpleName2 = fragment.getClass().getSimpleName();
        if (simpleName == null || simpleName.length() == 0 || simpleName2.length() == 0) {
            return false;
        }
        boolean zF = WhiteDetectConfig.d.F(simpleName, simpleName2);
        com.aliexpress.adc.utils.d.a.g("enableDetectFragment = " + zF + ", pageName = " + simpleName + '.' + simpleName2);
        return zF;
    }

    public final void onFragmentCreated(@NotNull FragmentManager fragmentManager, @NotNull Fragment fragment, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1084168905")) {
            iSurgeon.surgeon$dispatch("1084168905", new Object[]{this, fragmentManager, fragment, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentManager, "fm");
        kotlin.jvm.internal.i.f(fragment, "fragment");
        super.onFragmentCreated(fragmentManager, fragment, bundle);
        try {
            if (fragment instanceof AEBasicFragment) {
                if (a(fragment)) {
                    this.a.put(Integer.valueOf(fragment.hashCode()), new j());
                }
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onFragmentDestroyed(@NotNull FragmentManager fragmentManager, @NotNull Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739409628")) {
            iSurgeon.surgeon$dispatch("1739409628", new Object[]{this, fragmentManager, fragment});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentManager, "fm");
        kotlin.jvm.internal.i.f(fragment, "f");
        super.onFragmentDestroyed(fragmentManager, fragment);
        LinkedHashMap linkedHashMap = this.a;
        try {
            j jVar = (j) linkedHashMap.get(Integer.valueOf(fragment.hashCode()));
            if (jVar != null) {
                jVar.e();
            }
            Result.constructor-impl((j) linkedHashMap.remove(Integer.valueOf(fragment.hashCode())));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void onFragmentResumed(@NotNull FragmentManager fragmentManager, @NotNull Fragment fragment) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147603878")) {
            iSurgeon.surgeon$dispatch("-1147603878", new Object[]{this, fragmentManager, fragment});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentManager, "fm");
        kotlin.jvm.internal.i.f(fragment, "fragment");
        super.onFragmentResumed(fragmentManager, fragment);
        try {
            if (fragment instanceof AEBasicFragment) {
                j jVar = (j) this.a.get(Integer.valueOf(fragment.hashCode()));
                if (jVar != null) {
                    jVar.g((AEBasicFragment) fragment);
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
