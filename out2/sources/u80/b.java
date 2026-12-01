package u80;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.summary.SummaryData;
import com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import d80.c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.f;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public List<? extends SummaryData> d;

    @Nullable
    public SummaryUseCase e;

    public b() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        SummaryUseCase summaryUseCase;
        SummaryUseCase summaryUseCase2;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764222856")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-764222856", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.C0106a) {
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-527518741")) {
                jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-527518741", new Object[]{this, c0106a});
            } else if (c0106a.c() != -1) {
                jSONObject = null;
            } else {
                Object objA = c0106a.a();
                Intent intent = objA instanceof Intent ? (Intent) objA : null;
                if (intent == null) {
                    jSONObject = null;
                } else {
                    JSONObject serializableExtra = intent.getSerializableExtra("floatFragJson");
                    if (serializableExtra instanceof JSONObject) {
                        jSONObject = serializableExtra;
                    } else {
                        jSONObject = null;
                    }
                }
            }
            if (jSONObject != null) {
                SummaryUseCase summaryUseCase3 = this.e;
                if (summaryUseCase3 != null ? summaryUseCase3.e(c0106a.b(), jSONObject) : false) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "585189672")) {
                        iSurgeon3.surgeon$dispatch("585189672", new Object[]{this});
                        return false;
                    }
                    g gVarT0 = T0();
                    f fVarE = gVarT0 != null ? gVarT0.e() : null;
                    if (!(fVarE != null)) {
                        fVarE = null;
                    }
                    if (fVarE != null) {
                        ke.i.E(fVarE.getPage(), "CountryCodeErrorEvent", (String) null, (Map) null);
                        return false;
                    }
                }
            }
        } else if (aVar instanceof e80.a.f) {
            e80.a.f fVar = (e80.a.f) aVar;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1473844764")) {
                iSurgeon4.surgeon$dispatch("1473844764", new Object[]{this, fVar});
                return false;
            }
            if (fVar.b() == 10085 && (summaryUseCase2 = this.e) != null) {
                summaryUseCase2.j();
                return false;
            }
        } else if (aVar instanceof e80.a.j) {
            SummaryUseCase summaryUseCase4 = this.e;
            if (summaryUseCase4 != null) {
                return summaryUseCase4.f((e80.a.j) aVar);
            }
        } else if ((aVar instanceof e80.a.o) && (summaryUseCase = this.e) != null) {
            e80.a.o oVar = (e80.a.o) aVar;
            summaryUseCase.k(oVar.a(), oVar.b());
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        Object obj;
        SummaryData.ErrorMsg errorMsg;
        String str;
        g gVarT0;
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213707887")) {
            iSurgeon.surgeon$dispatch("-213707887", new Object[]{this, gVar});
            return;
        }
        IGalaxyComponent data = getData();
        List<? extends SummaryData> list = this.d;
        SummaryUseCase summaryUseCase = new SummaryUseCase(data, gVar, list);
        summaryUseCase.h();
        summaryUseCase.g();
        this.e = summaryUseCase;
        if (V0()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-279187875")) {
            iSurgeon2.surgeon$dispatch("-279187875", new Object[]{this});
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            SummaryData.ErrorMsg errorMsg2 = ((SummaryData) next).errorMsg;
            String str2 = errorMsg2 != null ? errorMsg2.msgText : null;
            if (str2 != null && !w.E(str2)) {
                obj = next;
                break;
            }
        }
        SummaryData summaryData = (SummaryData) obj;
        if (summaryData == null || (errorMsg = summaryData.errorMsg) == null || (str = errorMsg.msgText) == null || (gVarT0 = T0()) == null || (gVarB = gVarT0.b()) == null) {
            return;
        }
        gVarB.a(new e80.a.m(str));
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1309405853") ? (c) iSurgeon.surgeon$dispatch("-1309405853", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-180788621")) {
            return (c) iSurgeon.surgeon$dispatch("-180788621", new Object[]{this, Boolean.valueOf(z)});
        }
        SummaryUseCase summaryUseCase = this.e;
        if (summaryUseCase == null) {
            return c.b.a;
        }
        if (!summaryUseCase.i()) {
            return c.b.a;
        }
        if (z) {
            Integer numB = summaryUseCase.b();
            if (numB == null) {
                return c.b.a;
            }
            a1(numB.intValue(), summaryUseCase.c(), null, null, null);
        }
        return new c.a("TAX_NOT_AGREE");
    }

    public final void a1(int i, @Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable Integer num) {
        String str3;
        Boolean boolD;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832956219")) {
            iSurgeon.surgeon$dispatch("1832956219", new Object[]{this, Integer.valueOf(i), str, str2, jSONObject, num});
            return;
        }
        if (str == null) {
            return;
        }
        g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        SummaryData summaryData = (SummaryData) y.J(i, this.d);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "929170490")) {
            iSurgeon2.surgeon$dispatch("929170490", new Object[]{this, summaryData});
        } else {
            g gVarT1 = T0();
            f fVarE = gVarT1 != null ? gVarT1.e() : null;
            if (fVarE == null) {
                fVarE = null;
            }
            if (fVarE != null) {
                String page = fVarE.getPage();
                String strJ = ke.i.j(fVarE, "placeorder", "summary_line", (String) null);
                if (summaryData == null || (str3 = summaryData.type) == null) {
                    str3 = InitSecurityBridge.BLANK_STRING;
                }
                ke.i.E(page, "SummaryLineClick", strJ, i0.k(new Pair[]{new Pair("type", str3)}));
            }
        }
        int i2 = i + 120000;
        SummaryUseCase summaryUseCase = this.e;
        if (summaryUseCase != null) {
            summaryUseCase.l();
        }
        Bundle bundle = new Bundle();
        SummaryUseCase summaryUseCase2 = this.e;
        if (summaryUseCase2 != null && (boolD = summaryUseCase2.d()) != null) {
            zBooleanValue = boolD.booleanValue();
        }
        bundle.putBoolean("tax_user_agree", zBooleanValue);
        bundle.putString("schema", str);
        bundle.putString("floatFragType", summaryData != null ? summaryData.type : null);
        bundle.putString("floatFragDataKey", str2);
        bundle.putSerializable("floatFragJson", jSONObject);
        if (num != null) {
            bundle.putInt("SUB_INDEX_KEY", num.intValue());
        }
        bundle.putInt("poRequestCodeKey", i2);
        Nav.d(fragmentActivity).c(i2).C(bundle).z(str);
    }
}
