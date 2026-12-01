package n80;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.usecase.floors.c;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public c d;

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073221315")) {
            iSurgeon.surgeon$dispatch("2073221315", new Object[]{this, gVar});
            return;
        }
        this.d = new c(getData(), gVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1204415593")) {
            iSurgeon2.surgeon$dispatch("1204415593", new Object[]{this});
        } else {
            d.c().a(this);
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1722988267") ? (d80.c) iSurgeon.surgeon$dispatch("-1722988267", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116941567")) {
            return (d80.c) iSurgeon.surgeon$dispatch("-116941567", new Object[]{this, Boolean.valueOf(z)});
        }
        c cVar = this.d;
        if (cVar == null || !cVar.b()) {
            return d80.c.b.a;
        }
        if (z) {
            JSONObject fields = getData().getFields();
            String string = fields != null ? fields.getString(DialogData.ActionBtn.ACTION_URL) : null;
            if (string == null) {
                return d80.c.b.a;
            }
            g gVarT0 = T0();
            Nav.d(gVarT0 != null ? gVarT0.getActivity() : null).z(string);
        }
        return new d80.c.a("INVOICE_IS_EMPTY_CLIENT");
    }

    @Override // com.aliexpress.anc.core.container.vm.n
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855428845")) {
            iSurgeon.surgeon$dispatch("-1855428845", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2005619266")) {
            iSurgeon2.surgeon$dispatch("2005619266", new Object[]{this});
        } else {
            d.c().f(this);
        }
    }

    @NotNull
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288014413")) {
            return (z0.c) iSurgeon.surgeon$dispatch("288014413", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i != 3005) {
            return new z0.c(false);
        }
        try {
            if (objArr.length != 0) {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.String");
                    JSONObject object = JSON.parseObject((String) obj);
                    if (kotlin.jvm.internal.i.a(object.getString("event"), "PLInvoiceSheetCommitFinish")) {
                        JSONObject jSONObject = object.getJSONObject("param");
                        String string = jSONObject != null ? jSONObject.getString("invoiceAddressId") : null;
                        String str = InitSecurityBridge.BLANK_STRING;
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        String string2 = jSONObject != null ? jSONObject.getString("invoiceType") : null;
                        if (string2 != null) {
                            str = string2;
                        }
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1773632168")) {
                            iSurgeon2.surgeon$dispatch("-1773632168", new Object[]{this, string, str});
                        } else {
                            c cVar = this.d;
                            if (cVar != null) {
                                cVar.a(string, str);
                            }
                        }
                        return new z0.c(true);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return new z0.c(false);
    }
}
