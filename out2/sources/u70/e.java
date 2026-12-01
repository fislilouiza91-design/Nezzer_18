package u70;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.b3;
import com.aliexpress.android.moduleaisku.viewmodel.f2;
import com.aliexpress.android.moduleaisku.viewmodel.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends q0 implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final IGalaxyComponent d;

        @NotNull
        public final e0<com.alibaba.arch.lifecycle.b<f2>> e;

        /* JADX INFO: renamed from: u70.e$a$a, reason: collision with other inner class name */
        public static final class C0213a implements f2 {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0213a() {
            }

            @Override // com.aliexpress.android.moduleaisku.viewmodel.f2
            @NotNull
            public final List<jt.b> a(@NotNull List<? extends jt.b> list) {
                int i = 0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1558413670")) {
                    return (List) iSurgeon.surgeon$dispatch("-1558413670", new Object[]{this, list});
                }
                ArrayList arrayList = new ArrayList();
                Iterator<? extends jt.b> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (it.next() instanceof a) {
                        break;
                    }
                    i++;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!(((jt.b) obj) instanceof a)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
                List<jt.b> listO0 = a.this.O0();
                if (listO0 != null) {
                    arrayList.addAll(i, listO0);
                }
                return arrayList;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
            super(iGalaxyComponent, aISkuPanelViewModel);
            kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
            this.d = iGalaxyComponent;
            this.e = new e0<>();
        }

        @Nullable
        public final List<jt.b> O0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-219696452")) {
                return (List) iSurgeon.surgeon$dispatch("-219696452", new Object[]{this});
            }
            return null;
        }

        @Nullable
        public final String P0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1656091375")) {
                return (String) iSurgeon.surgeon$dispatch("-1656091375", new Object[]{this});
            }
            return null;
        }

        public final void S0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1118231218")) {
                iSurgeon.surgeon$dispatch("1118231218", new Object[]{this});
                return;
            }
            JSONObject dataRoot = getDataRoot();
            boolean zA = dataRoot != null ? kotlin.jvm.internal.i.a(dataRoot.get("descFolded"), Boolean.FALSE) : false;
            JSONObject dataRoot2 = getDataRoot();
            if (dataRoot2 != null) {
                dataRoot2.put("descFolded", Boolean.FALSE);
            }
            if (!zA) {
                N0().y3();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "1367205845") ? (e0) iSurgeon2.surgeon$dispatch("1367205845", new Object[]{this}) : this.e).j(new com.alibaba.arch.lifecycle.b(new C0213a()));
        }

        @Override // u70.c
        public final LiveData a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1367205845") ? (e0) iSurgeon.surgeon$dispatch("1367205845", new Object[]{this}) : this.e;
        }
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2074273886") ? (List) iSurgeon.surgeon$dispatch("-2074273886", new Object[]{this}) : q.b("descViewMore");
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "855415576")) {
            return (q0) iSurgeon.surgeon$dispatch("855415576", new Object[]{this, iGalaxyComponent, aISkuPanelViewModel, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        return new a(iGalaxyComponent, aISkuPanelViewModel);
    }
}
