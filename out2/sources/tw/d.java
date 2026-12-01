package tw;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.facebook.m;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    public final void a(@NotNull View view, @Nullable zv.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547768014")) {
            iSurgeon.surgeon$dispatch("-1547768014", new Object[]{this, view, bVar});
            return;
        }
        i.f(view, "itemView");
        if (this.a) {
            return;
        }
        zv.b bVar2 = g0.b(bVar) ? bVar : null;
        boolean z = bVar2 != null && bVar2.isSnapShot();
        String str = z ? "AHE-SnapShot" : "AHE";
        String floorName = bVar2 != null ? bVar2.getFloorName() : null;
        if (floorName == null) {
            floorName = InitSecurityBridge.BLANK_STRING;
        }
        String str2 = floorName;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String strC = m.c("bind register change listener: ", str2, ", ", str);
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("bind register change listener: " + str2 + ", " + str);
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(strC);
            }
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new c(this, view, bVar2, str2, z, str));
        }
    }
}
