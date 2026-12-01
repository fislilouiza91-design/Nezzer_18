package hk;

import android.text.TextUtils;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.TrackItem;
import com.alibaba.global.payment.sdk.pojo.VMValidateResult;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nGBPaymentFloorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GBPaymentFloorViewModel.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/floor/GBPaymentFloorViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1#2:170\n1855#3,2:171\n*S KotlinDebug\n*F\n+ 1 GBPaymentFloorViewModel.kt\ncom/alibaba/global/payment/sdk/viewmodel/base/floor/GBPaymentFloorViewModel\n*L\n143#1:171,2\n*E\n"})
public class c extends a implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final IDMComponent f13815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public com.alibaba.global.payment.sdk.model.b f13816b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull IDMComponent iDMComponent, @NotNull String str) {
        super(iDMComponent, AHEJSConstants.MODULE_NATIVE, str, CodeInputView.EMPTY_TEXT);
        kotlin.jvm.internal.i.f(iDMComponent, "dmComponent");
        kotlin.jvm.internal.i.f(str, "floorName");
        this.f13815a = iDMComponent;
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " Constructor dmComponent: " + iDMComponent + ", floorName: " + str);
    }

    @Nullable
    public final com.alibaba.global.payment.sdk.model.b N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-989441115") ? (com.alibaba.global.payment.sdk.model.b) iSurgeon.surgeon$dispatch("-989441115", new Object[]{this}) : this.f13816b;
    }

    @NotNull
    public final IDMComponent O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-503778444") ? (IDMComponent) iSurgeon.surgeon$dispatch("-503778444", new Object[]{this}) : this.f13815a;
    }

    @Nullable
    public TrackItem P0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-148740155")) {
            return (TrackItem) iSurgeon.surgeon$dispatch("-148740155", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return S0(null).get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final HashMap<String, TrackItem> S0(@Nullable JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809969824")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-809969824", new Object[]{this, jSONObject});
        }
        HashMap<String, TrackItem> map = new HashMap<>();
        if (jSONObject == null) {
            jSONObject = this.f13815a.getFields();
        }
        kotlin.l lVar = null;
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("collectRuleList");
                if (jSONArray != null) {
                    for (Object obj2 : jSONArray) {
                        JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        if (jSONObject2 != null && (obj = jSONObject2.get("type")) != null && (obj instanceof String)) {
                            map.put(obj, new TrackItem((JSONObject) obj2));
                        }
                    }
                    lVar = kotlin.l.a;
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return map;
            }
        }
        Result.constructor-impl(lVar);
        return map;
    }

    public boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163491853")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("163491853", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean U0() {
        IDMContext iDMContextC;
        IDMComponent rootComponent;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "304247190")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("304247190", new Object[]{this})).booleanValue();
        }
        com.alibaba.global.payment.sdk.model.b bVar = this.f13816b;
        if (bVar == null || (iDMContextC = bVar.c()) == null || (rootComponent = iDMContextC.getRootComponent()) == null || (fields = rootComponent.getFields()) == null) {
            return false;
        }
        return fields.getBooleanValue("newInteraction");
    }

    public void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ValidateResult validateResultValidate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282587005")) {
            iSurgeon.surgeon$dispatch("1282587005", new Object[]{this, pVar});
            return;
        }
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " new validate");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1725289781")) {
            validateResultValidate = (ValidateResult) iSurgeon2.surgeon$dispatch("-1725289781", new Object[]{this});
        } else {
            com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " componentValidate");
            validateResultValidate = this.f13815a.validate();
            if (validateResultValidate == null) {
                validateResultValidate = new ValidateResult();
            }
        }
        VMValidateResult vMValidateResult = new VMValidateResult(this, validateResultValidate);
        vMValidateResult.setValidateState(validateResultValidate.getValidateState());
        vMValidateResult.setValidateFailedMsg(validateResultValidate.getValidateFailedMsg());
        if (vMValidateResult.isValidateSuccess()) {
            pVar.invoke(Boolean.TRUE, vMValidateResult);
        } else {
            pVar.invoke(Boolean.FALSE, vMValidateResult);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void V0(@Nullable String str, @Nullable Map<String, String> map) {
        String spmC;
        HashMap<String, String> trackParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352984567")) {
            iSurgeon.surgeon$dispatch("1352984567", new Object[]{this, str, map});
            return;
        }
        String str2 = sj.f.f15911c;
        if (str2 == null) {
            str2 = CodeInputView.EMPTY_TEXT;
        }
        TrackItem trackItemP0 = P0(str);
        String eventName = trackItemP0 != null ? trackItemP0.getEventName() : null;
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        TrackItem trackItemP1 = P0(str);
        if (trackItemP1 != null && (trackParams = trackItemP1.getTrackParams()) != null) {
            map2.putAll(trackParams);
        }
        String str3 = sj.f.f15912d;
        if (str3 == null) {
            str3 = "payment";
        }
        TrackItem trackItemP2 = P0(str);
        if (trackItemP2 == null || (spmC = trackItemP2.getSpmC()) == null) {
            spmC = eventName;
        }
        JSONObject jSONObject = this.f13815a.getFields().getJSONObject("ut");
        switch (str.hashCode()) {
            case -1926005497:
                if (str.equals("exposure")) {
                    q.f(jSONObject, null, map);
                    if (eventName == null || w.E(eventName)) {
                        return;
                    }
                    kotlin.jvm.internal.i.c(spmC);
                    com.alibaba.global.payment.sdk.util.p.f(str2, eventName, str3, spmC, map2);
                    return;
                }
                return;
            case -1349088399:
                if (str.equals("custom")) {
                    q.d(jSONObject, map);
                    if (eventName == null || w.E(eventName)) {
                        return;
                    }
                    com.alibaba.global.payment.sdk.util.p.d(str2, eventName, map2);
                    return;
                }
                return;
            case 3108362:
                if (!str.equals("edit")) {
                    return;
                }
                break;
            case 94750088:
                if (!str.equals("click")) {
                    return;
                }
                break;
            default:
                return;
        }
        q.c(jSONObject, null, map);
        if (eventName == null || w.E(eventName)) {
            return;
        }
        kotlin.jvm.internal.i.c(spmC);
        com.alibaba.global.payment.sdk.util.p.a(str2, eventName, str3, spmC, map2);
    }

    public final void W0(@NotNull com.alibaba.global.payment.sdk.model.b bVar) {
        IDMContext iDMContextC;
        IDMComponent rootComponent;
        JSONObject fields;
        boolean booleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577324766")) {
            iSurgeon.surgeon$dispatch("-1577324766", new Object[]{this, bVar});
            return;
        }
        this.f13816b = bVar;
        if (this instanceof i) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2004902239")) {
                booleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-2004902239", new Object[]{this})).booleanValue();
            } else {
                com.alibaba.global.payment.sdk.model.b bVar2 = this.f13816b;
                if (bVar2 != null && (iDMContextC = bVar2.c()) != null && (rootComponent = iDMContextC.getRootComponent()) != null && (fields = rootComponent.getFields()) != null) {
                    booleanValue = fields.getBooleanValue("disableLocalCache");
                }
            }
            if (booleanValue) {
                return;
            }
            ((i) this).o();
        }
    }

    public void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172248525")) {
            iSurgeon.surgeon$dispatch("172248525", new Object[]{this, pVar});
            return;
        }
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " new collectData");
        pVar.invoke(Boolean.TRUE, (Object) null);
    }

    @Override // hk.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988931595")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1988931595", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "other");
        return false;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396487326")) {
            return (String) iSurgeon.surgeon$dispatch("396487326", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder(getClass().getSimpleName() + '{' + Integer.toHexString(hashCode()) + " floorType=" + getFloorType() + ", floorName=" + getFloorName() + ", floorVersion=" + getFloorVersion());
        StringBuilder sb3 = new StringBuilder(", mDmComponent=");
        sb3.append(this.f13815a);
        sb2.append(sb3.toString());
        sb2.append("}");
        String string = sb2.toString();
        kotlin.jvm.internal.i.e(string, "sb.toString()");
        return string;
    }
}
