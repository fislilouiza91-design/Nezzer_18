package k90;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.floors.rcmd.RcmdProvider;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ParseResponseHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final DMContext a;

    @NotNull
    public final ParseResponseHelper b;

    @NotNull
    public final d c = new d();

    public b(@NotNull DMContext dMContext) {
        this.a = dMContext;
        this.b = new ParseResponseHelper(dMContext);
    }

    @NotNull
    public final l90.a a(@Nullable JSONObject jSONObject) {
        char c;
        lt.c cVar;
        lt.d dVarA;
        List list;
        char c2 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-411654196")) {
            return (l90.a) iSurgeon.surgeon$dispatch("-411654196", new Object[]{this, jSONObject});
        }
        this.b.parseResponse(jSONObject);
        ISurgeon iSurgeon2 = $surgeonFlag;
        JSONObject jSONObject2 = null;
        if (InstrumentAPI.support(iSurgeon2, "378031982")) {
            cVar = (lt.c) iSurgeon2.surgeon$dispatch("378031982", new Object[]{this});
            c = 1;
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            DMContext dMContext = this.a;
            List<IDMComponent> components = dMContext.getComponents();
            if (components != null) {
                for (IDMComponent iDMComponent : components) {
                    if (iDMComponent != null) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1306238703")) {
                            Object[] objArr = new Object[2];
                            objArr[0] = this;
                            objArr[c2] = iDMComponent;
                            dVarA = (lt.d) iSurgeon3.surgeon$dispatch("-1306238703", objArr);
                        } else {
                            dVarA = i.a(iDMComponent.getContainerType(), "native") ? this.c.a(iDMComponent, iDMComponent.getType()) : new c(iDMComponent, null, null, null, 14, null);
                        }
                    } else {
                        dVarA = null;
                    }
                    if (dVarA != null) {
                        String position = iDMComponent.getPosition();
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-323216574")) {
                            list = (List) iSurgeon4.surgeon$dispatch("-323216574", new Object[]{this, position, arrayList, arrayList2, arrayList3});
                        } else if (i.a(position, "header")) {
                            list = arrayList;
                        } else {
                            list = i.a(position, "footer") ? arrayList3 : arrayList2;
                        }
                        list.add(dVarA);
                    }
                    c2 = 1;
                }
            }
            c = 1;
            cVar = new lt.c(arrayList, arrayList2, arrayList3, dMContext.getDynamicTemplateList());
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1263151392")) {
            Object[] objArr2 = new Object[2];
            objArr2[0] = this;
            objArr2[c] = jSONObject;
            jSONObject2 = (JSONObject) iSurgeon5.surgeon$dispatch("1263151392", objArr2);
        } else {
            Object obj = jSONObject != null ? jSONObject.get("global") : null;
            if (obj instanceof JSONObject) {
                jSONObject2 = (JSONObject) obj;
            }
        }
        return new l90.a(jSONObject2, cVar);
    }

    public final void b(@NotNull RcmdProvider.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618496380")) {
            iSurgeon.surgeon$dispatch("1618496380", new Object[]{this, aVar});
        } else {
            this.c.b(aVar);
        }
    }
}
