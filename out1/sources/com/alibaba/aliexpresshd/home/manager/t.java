package com.alibaba.aliexpresshd.home.manager;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.module.gop.channel.service.IGopChannelService;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f8303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f8304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f8305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public String f8306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public String f8308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8310h;

    public static void a(t tVar, com.aliexpress.android.home.base.vm.b bVar) {
        JSONObject fields;
        Object obj;
        String string;
        JSONObject fields2;
        String string2;
        JSONObject fields3;
        JSONObject fields4;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159544807")) {
            iSurgeon.surgeon$dispatch("1159544807", new Object[]{tVar, bVar});
            return;
        }
        if (bVar == null || !dq0.g.a.u()) {
            return;
        }
        IDMComponent data = bVar.getData();
        boolean zEquals = (data == null || (fields = data.getFields()) == null || (obj = fields.get("isNeedLogin")) == null || (string = obj.toString()) == null) ? false : string.equals("true");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1056870087")) {
            iSurgeon2.surgeon$dispatch("-1056870087", new Object[]{tVar, Boolean.valueOf(zEquals)});
        } else {
            tVar.f8307e = zEquals;
        }
        IDMComponent data2 = bVar.getData();
        String str = CodeInputView.EMPTY_TEXT;
        if (data2 == null || (fields2 = data2.getFields()) == null || (string2 = fields2.getString("adcUrl")) == null) {
            string2 = CodeInputView.EMPTY_TEXT;
        }
        tVar.f8305c = string2;
        IDMComponent data3 = bVar.getData();
        String string4 = (data3 == null || (fields3 = data3.getFields()) == null) ? null : fields3.getString("tabName");
        if (string4 == null) {
            string4 = tVar.f8308f;
        }
        tVar.f8308f = string4;
        IDMComponent data4 = bVar.getData();
        if (data4 != null && (fields4 = data4.getFields()) != null && (string3 = fields4.getString("bUserAdcUrl")) != null) {
            str = string3;
        }
        tVar.f8306d = str;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1680781005")) {
            iSurgeon3.surgeon$dispatch("1680781005", new Object[]{tVar, bVar});
        } else {
            JSONObject fields5 = bVar.getData().getFields();
            String string5 = fields5 == null ? null : fields5.getString("tabType");
            if (string5 == null || TextUtils.isEmpty(string5)) {
                tVar.f8304b = TextUtils.isEmpty(tVar.f8305c) ? "choiceTab" : "adc";
            } else {
                tVar.f8304b = string5;
            }
        }
        if (kotlin.jvm.internal.i.a(tVar.d(), "adc")) {
            tVar.f8309g = false;
            tVar.g(tVar.f8305c, null, false);
            com.aliexpress.service.utils.l.a("ChoiceTab", kotlin.jvm.internal.i.l(Boolean.valueOf(tVar.f8309g), "choiceTab， isFromCache = "), new Object[0]);
            ke.i.f("Home", "ChoiceTab_Exposure", tVar.e());
            return;
        }
        if (kotlin.jvm.internal.i.a(tVar.d(), "hybrid")) {
            tVar.f8309g = false;
            tVar.g(tVar.f8305c, "embed", false);
            com.aliexpress.service.utils.l.a("ChoiceTab", kotlin.jvm.internal.i.l(Boolean.valueOf(tVar.f8309g), "hybrid, isFromCache = "), new Object[0]);
            ke.i.f("Home", "ChoiceTab_Exposure", tVar.e());
        }
    }

    @Nullable
    public final Fragment b(@NotNull View view) {
        Fragment fragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145819662")) {
            return (Fragment) iSurgeon.surgeon$dispatch("-1145819662", new Object[]{this, view});
        }
        if (!this.f8303a.equals("adc") && !this.f8303a.equals("BUser")) {
            if (!this.f8303a.equals("hybrid")) {
                return c(view);
            }
            IGopChannelService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IGopChannelService.class);
            Bundle bundle = new Bundle();
            bundle.putString("tabName", this.f8308f);
            bundle.putString("adcUrl", this.f8305c);
            bundle.putString("isFromCache", String.valueOf(this.f8309g));
            kotlin.l lVar = kotlin.l.a;
            return serviceInstance.createHybridFragment(bundle);
        }
        if (com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class) == null || TextUtils.isEmpty(this.f8305c)) {
            return c(view);
        }
        IAdcService serviceInstance2 = com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
        if (serviceInstance2 == null) {
            fragment = null;
        } else {
            String str = this.f8305c;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tabName", (Object) this.f8308f);
            jSONObject.put("sceneType", (Object) "tabBar");
            kotlin.l lVar2 = kotlin.l.a;
            fragment = serviceInstance2.getFragment(str, jSONObject);
        }
        if (fragment != null) {
            return (tf0.b) fragment;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.framework.AlgBaseFragment");
    }

    public final Fragment c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2110632142") ? (Fragment) iSurgeon.surgeon$dispatch("-2110632142", new Object[]{this, view}) : com.alibaba.droid.ripper.c.getServiceInstance(IGopChannelService.class).createChoiceTabFragment(kotlin.collections.i0.k(new Pair[]{new Pair("view", view), new Pair("height", Integer.valueOf((int) com.aidc.immortal.a.f6247a.getResources().getDimension(2131165983)))}));
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1321868646") ? (String) iSurgeon.surgeon$dispatch("1321868646", new Object[]{this}) : this.f8304b;
    }

    @NotNull
    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1798412219") ? (Map) iSurgeon.surgeon$dispatch("1798412219", new Object[]{this}) : kotlin.collections.i0.k(new Pair[]{new Pair("adcUrl", this.f8305c), new Pair("isFromCache", String.valueOf(this.f8309g)), new Pair("tabName", this.f8308f), new Pair("bizCode", this.f8308f)});
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "88183865") ? ((Boolean) iSurgeon.surgeon$dispatch("88183865", new Object[]{this})).booleanValue() : this.f8307e;
    }

    public final void g(String str, String str2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293078113")) {
            iSurgeon.surgeon$dispatch("-1293078113", new Object[]{this, str, Boolean.valueOf(z10), str2});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("sceneType", str2);
        linkedHashMap.put("isCache", String.valueOf(z10));
        com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class).setPreloadForHomeTab(str, linkedHashMap);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111393013")) {
            iSurgeon.surgeon$dispatch("1111393013", new Object[]{this});
        } else {
            this.f8310h = true;
        }
    }

    @Nullable
    public final Fragment i(@Nullable Fragment fragment, int i10) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "374011305")) {
            return (Fragment) iSurgeon.surgeon$dispatch("374011305", new Object[]{this, fragment, Integer.valueOf(i10)});
        }
        if (i10 == 2131365183) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1092974597")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1092974597", new Object[]{this})).booleanValue();
            } else if (!this.f8310h || TextUtils.isEmpty(this.f8306d)) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                if (!this.f8303a.equals("BUser")) {
                    this.f8303a = "BUser";
                    this.f8305c = this.f8306d;
                    return null;
                }
            } else if (!this.f8303a.equals(this.f8304b)) {
                this.f8303a = this.f8304b;
                return null;
            }
        }
        return fragment;
    }
}
