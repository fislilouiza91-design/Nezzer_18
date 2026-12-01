package uv;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0221a b = new C0221a();

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    /* JADX INFO: renamed from: uv.a$a, reason: collision with other inner class name */
    public static final class C0221a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-496210433")) {
                return (String) iSurgeon.surgeon$dispatch("-496210433", new Object[]{this, iAncItemModel});
            }
            i.f(iAncItemModel, "viewModel");
            return iAncItemModel.getFloorType() + '_' + iAncItemModel.getFloorName();
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1094489114")) {
            iSurgeon.surgeon$dispatch("-1094489114", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
        linkedHashMap.clear();
    }

    @Nullable
    public final l<Boolean, kotlin.l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737601053")) {
            return (l) iSurgeon.surgeon$dispatch("-737601053", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final b c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057470707")) {
            return (b) iSurgeon.surgeon$dispatch("-2057470707", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return new b();
        }
        b bVar = (b) this.a.get(str);
        return bVar == null ? new b() : bVar;
    }
}
