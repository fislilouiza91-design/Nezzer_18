package u70;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.e0;
import com.alibaba.fastjson.JSONArray;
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
import kotlin.Result;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends q0 implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final IGalaxyComponent f70460d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final e0<com.alibaba.arch.lifecycle.b<f2>> f70461e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public String f70462f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public List<? extends jt.b> f70463g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final JSONArray f70464h;

        /* JADX INFO: renamed from: u70.i$a$a, reason: collision with other inner class name */
        public static final class C0986a implements f2 {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0986a() {
            }

            @Override // com.aliexpress.android.moduleaisku.viewmodel.f2
            @NotNull
            public final List<jt.b> a(@NotNull List<? extends jt.b> list) {
                int i12 = 0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-689626924")) {
                    return (List) iSurgeon.surgeon$dispatch("-689626924", new Object[]{this, list});
                }
                ArrayList arrayList = new ArrayList();
                a aVar = a.this;
                try {
                    Iterator<? extends jt.b> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i12 = -1;
                            break;
                        }
                        if (it.next() instanceof e.a) {
                            break;
                        }
                        i12++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (!(((jt.b) obj) instanceof e.a)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList2);
                    List<jt.b> listO0 = aVar.O0();
                    Result.m197constructorimpl(listO0 != null ? Boolean.valueOf(arrayList.addAll(i12, listO0)) : null);
                    return arrayList;
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                    return arrayList;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel skuVM) {
            super(iGalaxyComponent, skuVM);
            kotlin.jvm.internal.i.f(skuVM, "skuVM");
            this.f70460d = iGalaxyComponent;
            this.f70461e = new e0<>();
            JSONObject fields = iGalaxyComponent.getFields();
            this.f70464h = fields != null ? fields.getJSONArray("urlMatchList") : null;
        }

        @Nullable
        public final List<jt.b> O0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "709812982") ? (List) iSurgeon.surgeon$dispatch("709812982", new Object[]{this}) : this.f70463g;
        }

        @Nullable
        public final String P0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1750722869") ? (String) iSurgeon.surgeon$dispatch("-1750722869", new Object[]{this}) : this.f70462f;
        }

        @Nullable
        public final JSONArray S0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-391933886") ? (JSONArray) iSurgeon.surgeon$dispatch("-391933886", new Object[]{this}) : this.f70464h;
        }

        public final boolean T0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1519424226")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1519424226", new Object[]{this})).booleanValue();
            }
            JSONObject dataRoot = getDataRoot();
            return !(dataRoot != null ? Boolean.FALSE.equals(dataRoot.get("descFolded")) : false);
        }

        public final void U0(@Nullable List<? extends jt.b> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "39820694")) {
                iSurgeon.surgeon$dispatch("39820694", new Object[]{this, list});
            } else {
                this.f70463g = list;
            }
        }

        public final void V0(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1679838067")) {
                iSurgeon.surgeon$dispatch("1679838067", new Object[]{this, str});
            } else {
                this.f70462f = str;
            }
        }

        public final void W0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1915109652")) {
                iSurgeon.surgeon$dispatch("-1915109652", new Object[]{this});
                return;
            }
            boolean zT0 = T0();
            JSONObject dataRoot = getDataRoot();
            if (dataRoot != null) {
                dataRoot.put("descFolded", (Object) Boolean.FALSE);
            }
            if (zT0) {
                N0().y3();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "425399899") ? (e0) iSurgeon2.surgeon$dispatch("425399899", new Object[]{this}) : this.f70461e).j(new com.alibaba.arch.lifecycle.b<>(new C0986a()));
        }

        @Override // u70.c
        public final LiveData a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "425399899") ? (e0) iSurgeon.surgeon$dispatch("425399899", new Object[]{this}) : this.f70461e;
        }

        @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
        @NotNull
        public final String getUiTokenId() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1768495834")) {
                return (String) iSurgeon.surgeon$dispatch("-1768495834", new Object[]{this});
            }
            String key = this.f70460d.getKey();
            return key == null ? "" : key;
        }
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "399439433") ? (List) iSurgeon.surgeon$dispatch("399439433", new Object[]{this}) : q.b("descImage");
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel skuVm, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170057297")) {
            return (q0) iSurgeon.surgeon$dispatch("170057297", new Object[]{this, iGalaxyComponent, skuVm, jSONObject});
        }
        kotlin.jvm.internal.i.f(skuVm, "skuVm");
        return new a(iGalaxyComponent, skuVm);
    }
}
