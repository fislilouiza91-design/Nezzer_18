package h8;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0129a f13713a = new C0129a();

    /* JADX INFO: renamed from: h8.a$a, reason: collision with other inner class name */
    public static final class C0129a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-512530593") ? ((Boolean) iSurgeon.surgeon$dispatch("-512530593", new Object[]{this})).booleanValue() : za.a.f17434a.d("enable_switch_to_new_search_box_v2", true);
        }
    }
}
