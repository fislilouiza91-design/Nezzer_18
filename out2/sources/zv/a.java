package zv;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.l;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lzv/a;", "Landroidx/lifecycle/v0;", "Lcom/aliexpress/anc/core/container/vm/o;", "<init>", "()V", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends v0 implements o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<List<IAncItemModel>> a;

    @NotNull
    public final e0 b;

    @NotNull
    public final e0<List<IAncItemModel>> c;

    @NotNull
    public final e0 d;

    @NotNull
    public final e0 e;

    @NotNull
    public final e0 f;

    @NotNull
    public final e0<h> g;

    @NotNull
    public final e0 h;

    @NotNull
    public final e0 i;

    @NotNull
    public final e0 j;

    @NotNull
    public final e0 k;

    @NotNull
    public final e0 l;

    @NotNull
    public final e0<List<AHETemplateItem>> m;

    public a() {
        EmptyList emptyList = EmptyList.INSTANCE;
        e0<List<IAncItemModel>> e0Var = new e0<>(emptyList);
        this.a = e0Var;
        this.b = e0Var;
        e0<List<IAncItemModel>> e0Var2 = new e0<>(emptyList);
        this.c = e0Var2;
        this.d = e0Var2;
        this.e = new e0(emptyList);
        new e0(emptyList);
        this.f = new e0(emptyList);
        e0<h> e0Var3 = new e0<>(h.e);
        this.g = e0Var3;
        this.h = e0Var3;
        this.i = new e0(h.d);
        this.j = new e0(Boolean.FALSE);
        this.k = new e0(Boolean.TRUE);
        this.l = new e0();
        this.m = new e0<>(emptyList);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940869008")) {
            iSurgeon.surgeon$dispatch("-940869008", new Object[]{this, aVar});
        } else {
            aVar.a(false);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-121153992") ? (LiveData) iSurgeon.surgeon$dispatch("-121153992", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-812335180") ? (LiveData) iSurgeon.surgeon$dispatch("-812335180", new Object[]{this}) : this.b;
    }

    public final void N0(@NotNull xv.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500404455")) {
            iSurgeon.surgeon$dispatch("500404455", new Object[]{this, aVar});
            return;
        }
        this.a.m(aVar.b());
        this.c.m(aVar.c());
        this.m.m(aVar.a());
        this.g.m(h.d);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-890573041") ? (LiveData) iSurgeon.surgeon$dispatch("-890573041", new Object[]{this}) : this.j;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<h> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1350587528") ? (LiveData) iSurgeon.surgeon$dispatch("1350587528", new Object[]{this}) : this.i;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<List<IAncItemModel>>> g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1357034279") ? (LiveData) iSurgeon.surgeon$dispatch("1357034279", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1170806387") ? (LiveData) iSurgeon.surgeon$dispatch("-1170806387", new Object[]{this}) : this.h;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1743716385") ? (LiveData) iSurgeon.surgeon$dispatch("1743716385", new Object[]{this}) : this.k;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-679900425") ? (LiveData) iSurgeon.surgeon$dispatch("-679900425", new Object[]{this}) : this.l;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1368446954")) {
            iSurgeon.surgeon$dispatch("-1368446954", new Object[]{this, iVar});
        } else if (iVar != null) {
            iVar.a(false);
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62078048") ? (LiveData) iSurgeon.surgeon$dispatch("62078048", new Object[]{this}) : this.d;
    }
}
