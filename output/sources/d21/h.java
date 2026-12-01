package d21;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.e0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.module.smart.sku.anc.galaxy.GalaxySkuViewModel;
import com.aliexpress.module.smart.sku.anc.galaxy.m2;
import com.aliexpress.module.smart.sku.anc.galaxy.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h extends m2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a extends v implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final e0<com.alibaba.arch.lifecycle.b<l>> f50722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f50723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public List<? extends jt.b> f50724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final JSONArray f50725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final IGalaxyComponent f50726e;

        /* JADX INFO: renamed from: d21.h$a$a, reason: collision with other inner class name */
        public static final class C0481a implements l {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0481a() {
            }

            @Override // d21.l
            @NotNull
            public final List<jt.b> a(@NotNull List<? extends jt.b> list) {
                int i12 = 0;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-745497084")) {
                    return (List) iSurgeon.surgeon$dispatch("-745497084", new Object[]{this, list});
                }
                ArrayList arrayList = new ArrayList();
                try {
                    Iterator<? extends jt.b> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i12 = -1;
                            break;
                        }
                        if (it.next() instanceof c.a) {
                            break;
                        }
                        i12++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (!(((jt.b) obj) instanceof c.a)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList2);
                    List<jt.b> listN0 = a.this.N0();
                    Result.m197constructorimpl(listN0 != null ? Boolean.valueOf(arrayList.addAll(i12, listN0)) : null);
                    return arrayList;
                } catch (Throwable th2) {
                    Result.m197constructorimpl(kotlin.g.a(th2));
                    return arrayList;
                }
            }
        }

        public a(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull GalaxySkuViewModel galaxySkuViewModel) {
            super(galaxySkuViewModel, iGalaxyComponent);
            this.f50726e = iGalaxyComponent;
            this.f50722a = new e0<>();
            JSONObject fields = iGalaxyComponent.getFields();
            this.f50725d = fields != null ? fields.getJSONArray("urlMatchList") : null;
        }

        @Nullable
        public final List<jt.b> N0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-972885978") ? (List) iSurgeon.surgeon$dispatch("-972885978", new Object[]{this}) : this.f50724c;
        }

        @Nullable
        public final String O0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "378247163") ? (String) iSurgeon.surgeon$dispatch("378247163", new Object[]{this}) : this.f50723b;
        }

        @Nullable
        public final JSONArray P0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1015208590") ? (JSONArray) iSurgeon.surgeon$dispatch("-1015208590", new Object[]{this}) : this.f50725d;
        }

        public final boolean S0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "962422350")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("962422350", new Object[]{this})).booleanValue();
            }
            Boolean bool = Boolean.FALSE;
            JSONObject dataRoot = getDataRoot();
            return true ^ bool.equals(dataRoot != null ? dataRoot.get("descFolded") : null);
        }

        public final void T0(@Nullable List<? extends jt.b> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-584239514")) {
                iSurgeon.surgeon$dispatch("-584239514", new Object[]{this, list});
            } else {
                this.f50724c = list;
            }
        }

        public final void U0(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1041567677")) {
                iSurgeon.surgeon$dispatch("-1041567677", new Object[]{this, str});
            } else {
                this.f50723b = str;
            }
        }

        public final void V0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-567399396")) {
                iSurgeon.surgeon$dispatch("-567399396", new Object[]{this});
                return;
            }
            boolean zS0 = S0();
            JSONObject dataRoot = getDataRoot();
            if (dataRoot != null) {
                dataRoot.put("descFolded", (Object) Boolean.FALSE);
            }
            if (zS0) {
                getSkuVM().v3();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-407686357") ? (e0) iSurgeon2.surgeon$dispatch("-407686357", new Object[]{this}) : this.f50722a).j(new com.alibaba.arch.lifecycle.b<>(new C0481a()));
        }

        @Override // d21.b
        public final LiveData a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-407686357") ? (e0) iSurgeon.surgeon$dispatch("-407686357", new Object[]{this}) : this.f50722a;
        }

        @Override // jt.b, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
        @NotNull
        public final String getUiTokenId() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-194934282")) {
                return (String) iSurgeon.surgeon$dispatch("-194934282", new Object[]{this});
            }
            String key = this.f50726e.getKey();
            return key != null ? key : "";
        }
    }

    @Override // com.aliexpress.module.smart.sku.anc.galaxy.m2
    @NotNull
    public final List<String> getDataTypes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "293058354") ? (List) iSurgeon.surgeon$dispatch("293058354", new Object[]{this}) : q.b("descImage");
    }

    @Override // com.aliexpress.module.smart.sku.anc.galaxy.m2
    @NotNull
    public final v makeViewModel(@NotNull IGalaxyComponent component, @NotNull GalaxySkuViewModel skuVm, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136574490")) {
            return (v) iSurgeon.surgeon$dispatch("-2136574490", new Object[]{this, component, skuVm, jSONObject});
        }
        kotlin.jvm.internal.i.f(component, "component");
        kotlin.jvm.internal.i.f(skuVm, "skuVm");
        return new a(component, skuVm);
    }
}
