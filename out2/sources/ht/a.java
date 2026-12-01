package ht;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ParseResponseHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a a;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.d b;

    @NotNull
    public final DMContext c;

    @NotNull
    public final ParseResponseHelper d;
    public int e;

    public a(@NotNull Context context) {
        i.f(context, "context");
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = new com.aliexpress.android.galaxy.datamodel.imp.a();
        this.a = aVar;
        this.b = new com.aliexpress.android.galaxy.datamodel.imp.d(aVar);
        DMContext dMContext = new DMContext(true, context);
        this.c = dMContext;
        this.d = new ParseResponseHelper(dMContext);
    }

    @NotNull
    public final String a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001454316")) {
            return (String) iSurgeon.surgeon$dispatch("-2001454316", new Object[]{this, iDMComponent});
        }
        i.f(iDMComponent, "trigger");
        int i = this.e;
        if (i == 1 && (iDMComponent instanceof IGalaxyComponent)) {
            String strA = this.a.a((IGalaxyComponent) iDMComponent);
            i.e(strA, "{\n            galaxyCont…stData(trigger)\n        }");
            return strA;
        }
        if (i == 2) {
            return n20.b.a(iDMComponent, this.c);
        }
        iDMComponent.toString();
        return InitSecurityBridge.BLANK_STRING;
    }

    public final JSONObject b(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1071837484")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1071837484", new Object[]{this, jSONObject});
        }
        return jSONObject.containsKey("global") ? jSONObject : jSONObject.getJSONObject(AHEWrapperView.DATA);
    }

    @NotNull
    public final List<IDMComponent> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540435438")) {
            return (List) iSurgeon.surgeon$dispatch("540435438", new Object[]{this});
        }
        int i = this.e;
        if (i == 1) {
            List<IDMComponent> components = this.a.getComponents();
            return components == null ? new ArrayList() : components;
        }
        if (i != 2) {
            i.l(Integer.valueOf(i), "Can not invoke real getComponents method, currentProtocol is ");
            return new ArrayList();
        }
        List<IDMComponent> components2 = this.c.getComponents();
        return components2 == null ? new ArrayList() : components2;
    }

    @Nullable
    public final IDMContext d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833150388")) {
            return (IDMContext) iSurgeon.surgeon$dispatch("-833150388", new Object[]{this});
        }
        int i = this.e;
        if (i == 1) {
            return this.a;
        }
        if (i != 2) {
            return null;
        }
        return this.c;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720212509")) {
            return (String) iSurgeon.surgeon$dispatch("-1720212509", new Object[]{this});
        }
        int i = this.e;
        if (i != 1) {
            return i != 2 ? "unknown" : "ultron";
        }
        return "galaxy";
    }

    @NotNull
    public final List<DynamicTemplate> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880914672")) {
            return (List) iSurgeon.surgeon$dispatch("-880914672", new Object[]{this});
        }
        int i = this.e;
        if (i == 1) {
            List<GalaxyTemplate> listB = this.a.b();
            return listB == null ? new ArrayList() : listB;
        }
        if (i != 2) {
            i.l(Integer.valueOf(i), "Can not invoke real getDynamicTemplateList method, currentProtocol is ");
            return new ArrayList();
        }
        List<DynamicTemplate> dynamicTemplateList = this.c.getDynamicTemplateList();
        return dynamicTemplateList == null ? new ArrayList() : dynamicTemplateList;
    }

    public final int g(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293079821")) {
            return ((Integer) iSurgeon.surgeon$dispatch("293079821", new Object[]{this, jSONObject})).intValue();
        }
        JSONObject jSONObjectB = b(jSONObject);
        if (jSONObjectB != null && jSONObjectB.containsKey(ManifestProperty.FetchType.CONFIG)) {
            return 1;
        }
        return (jSONObjectB != null && jSONObjectB.containsKey("endpoint")) ? 2 : 0;
    }

    public final void h(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890383168")) {
            iSurgeon.surgeon$dispatch("-1890383168", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "response");
        int iG = g(jSONObject);
        this.e = iG;
        if (iG != 1) {
            i(jSONObject, false);
            return;
        }
        JSONObject jSONObjectB = b(jSONObject);
        JSONObject jSONObject2 = jSONObjectB == null ? null : jSONObjectB.getJSONObject("global");
        if (jSONObject2 != null ? jSONObject2.getBooleanValue("needReload") : true) {
            i(jSONObject, false);
        } else {
            this.b.a(jSONObject);
        }
    }

    public final void i(@NotNull JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068745429")) {
            iSurgeon.surgeon$dispatch("2068745429", new Object[]{this, jSONObject, Boolean.valueOf(z)});
            return;
        }
        i.f(jSONObject, "response");
        if (this.e == 0 || z) {
            this.e = g(jSONObject);
        }
        int i = this.e;
        if (i == 1) {
            this.b.b(jSONObject);
        } else if (i != 2) {
            i.l(Integer.valueOf(i), "Can not invoke real parseResponse method, currentProtocol is ");
        } else {
            this.d.parseResponse(jSONObject);
        }
    }
}
