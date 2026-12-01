package h70;

import androidx.fragment.app.FragmentActivity;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vm.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final FragmentActivity a;

    @NotNull
    public final ArrayList b = new ArrayList();

    public b(@Nullable FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367873367")) {
            iSurgeon.surgeon$dispatch("367873367", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-979130423")) {
            iSurgeon2.surgeon$dispatch("-979130423", new Object[]{this, arrayList});
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e.a().g((vm.b) it.next());
        }
        arrayList.clear();
    }

    public final void b(@NotNull String str, @NotNull me0.a aVar) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946401466")) {
            iSurgeon.surgeon$dispatch("1946401466", new Object[]{this, str, aVar});
            return;
        }
        StringBuilder sb = new StringBuilder();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1567028189")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-1567028189", new Object[]{this});
        } else {
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity == null) {
                str2 = null;
            } else {
                str2 = fragmentActivity.getClass().getSimpleName() + fragmentActivity.hashCode();
            }
        }
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        vm.b bVar = new vm.b(a0.b(sb, str2, str), aVar);
        this.b.add(bVar);
        e.a().b(bVar);
    }
}
