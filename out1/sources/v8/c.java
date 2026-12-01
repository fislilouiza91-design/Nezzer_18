package v8;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f16657a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f16658b = new ArrayList();

    public final void a(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740556350")) {
            iSurgeon.surgeon$dispatch("-1740556350", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView != null) {
            ArrayList arrayList = f16658b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (aHERootView == ((WeakReference) arrayList.get(i10)).get()) {
                    return;
                }
            }
            arrayList.add(new WeakReference(aHERootView));
        }
    }

    public final void b(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605107479")) {
            iSurgeon.surgeon$dispatch("-1605107479", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView == null) {
            return;
        }
        ArrayList arrayList = f16658b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (aHERootView == ((WeakReference) arrayList.get(i10)).get()) {
                arrayList.remove(i10);
                return;
            }
        }
    }

    @NotNull
    public final List<WeakReference<AHERootView>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "401233727") ? (List) iSurgeon.surgeon$dispatch("401233727", new Object[]{this}) : f16658b;
    }
}
