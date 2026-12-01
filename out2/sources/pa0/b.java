package pa0;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabUltronModel;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabs;
import com.aliexpress.channel.hybrid.multitab.model.HybridTabUrlBean;
import com.aliexpress.module.base.BaseChannelGopPresenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends BaseChannelGopPresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<Integer> m;

    @NotNull
    public final e0<HybridMultiTabs> n;
    public boolean o;
    public final HybridTabUrlBean p;

    @NotNull
    public final String q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@Nullable HybridTabUrlBean hybridTabUrlBean, @NotNull String str, @NotNull com.aliexpress.component.ahe.ext.a aVar) {
        super(aVar);
        i.f(str, "page");
        i.f(aVar, "extEngine");
        this.p = hybridTabUrlBean;
        this.q = str;
        this.m = new e0<>();
        this.n = new e0<>();
    }

    @NotNull
    public final qj0.d a() {
        String moduleId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964919435")) {
            return (qj0.d) iSurgeon.surgeon$dispatch("1964919435", new Object[]{this});
        }
        HybridTabUrlBean hybridTabUrlBean = this.p;
        if (hybridTabUrlBean == null || (moduleId = hybridTabUrlBean.getModuleId()) == null) {
            moduleId = InitSecurityBridge.BLANK_STRING;
        }
        return new d(moduleId);
    }

    @NotNull
    public final List<lt.e.c> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2030756243") ? (List) iSurgeon.surgeon$dispatch("2030756243", new Object[]{this}) : r.i(new e[]{new e()});
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "598963092") ? (String) iSurgeon.surgeon$dispatch("598963092", new Object[]{this}) : this.q;
    }

    @Nullable
    public final sb0.d f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-596767121") ? (sb0.d) iSurgeon.surgeon$dispatch("-596767121", new Object[]{this}) : new e();
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-401811008") ? ((Boolean) iSurgeon.surgeon$dispatch("-401811008", new Object[]{this})).booleanValue() : this.o;
    }

    @Nullable
    public final JSONObject k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702203859") ? (JSONObject) iSurgeon.surgeon$dispatch("-1702203859", new Object[]{this}) : super.k();
    }

    public final void q(@NotNull lt.c cVar, boolean z) {
        Object obj;
        String str;
        Object next;
        String code;
        String selectTabUrl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325093646")) {
            iSurgeon.surgeon$dispatch("1325093646", new Object[]{this, cVar, Boolean.valueOf(z)});
            return;
        }
        try {
            Iterator<T> it = cVar.c().iterator();
            do {
                str = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((lt.d) next) instanceof HybridMultiTabUltronModel));
            lt.d dVar = (lt.d) next;
            if (!this.o && dVar != null) {
                this.o = true;
            }
            if (!(dVar instanceof HybridMultiTabUltronModel)) {
                dVar = null;
            }
            HybridMultiTabUltronModel hybridMultiTabUltronModel = (HybridMultiTabUltronModel) dVar;
            if (hybridMultiTabUltronModel != null) {
                HybridMultiTabs hybridMultiTabs = (HybridMultiTabs) JSON.parseObject(hybridMultiTabUltronModel.getData().getFields().toJSONString(), HybridMultiTabs.class);
                HybridMultiTabs.Companion companion = HybridMultiTabs.INSTANCE;
                HybridTabUrlBean hybridTabUrlBean = this.p;
                String code2 = hybridTabUrlBean != null ? hybridTabUrlBean.getCode() : null;
                i.e(hybridMultiTabs, "originData");
                boolean zMatch = companion.match(code2, hybridMultiTabs);
                hybridMultiTabs.setFromCache(z);
                if (zMatch) {
                    hybridMultiTabs.reSortedItems(hybridTabUrlBean != null ? hybridTabUrlBean.getCode() : null, hybridTabUrlBean != null ? hybridTabUrlBean.getSelectTabUrl() : null);
                } else if (z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str2 = InitSecurityBridge.BLANK_STRING;
                    if (hybridTabUrlBean == null || (code = hybridTabUrlBean.getCode()) == null) {
                        code = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMap.put("selectedCode", code);
                    if (hybridTabUrlBean != null && (selectTabUrl = hybridTabUrlBean.getSelectTabUrl()) != null) {
                        str2 = selectTabUrl;
                    }
                    linkedHashMap.put("selectedUrl", str2);
                    String jSONString = JSON.toJSONString(hybridMultiTabs.getItems());
                    i.e(jSONString, "JSONObject.toJSONString(originData.items)");
                    linkedHashMap.put("items", jSONString);
                    fs0.a.a.b(Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED), "AEBrandDealTabIndexMatchFailed", "AEBrandDealTabIndexMatchFailed", linkedHashMap);
                }
                this.n.j(hybridMultiTabs);
                str = l.a;
            }
            obj = Result.constructor-impl(str);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.service.utils.l.d("HybridChannelGopPresenter", th2, new Object[0]);
        }
    }

    @NotNull
    public final e0<HybridMultiTabs> v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-719404272") ? (e0) iSurgeon.surgeon$dispatch("-719404272", new Object[]{this}) : this.n;
    }

    @NotNull
    public final e0<Integer> w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1307731578") ? (e0) iSurgeon.surgeon$dispatch("-1307731578", new Object[]{this}) : this.m;
    }
}
