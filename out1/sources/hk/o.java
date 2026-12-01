package hk;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.TrackItem;
import com.alibaba.global.payment.sdk.pojo.VMValidateResult;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class o extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f13819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IDMComponent f13820d;

    public o(@NotNull IDMComponent iDMComponent, @NotNull String str) {
        super(iDMComponent, str);
        this.f13819c = new Handler(Looper.getMainLooper());
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " Constructor dmComponent: " + iDMComponent + ", floorName: " + str);
        this.f13820d = iDMComponent;
    }

    @Override // hk.c
    public final TrackItem P0(String str) {
        HashMap map;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199002218")) {
            return (TrackItem) iSurgeon.surgeon$dispatch("1199002218", new Object[]{this, str});
        }
        if (!TextUtils.isEmpty(str)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "236041947")) {
                map = (HashMap) iSurgeon2.surgeon$dispatch("236041947", new Object[]{this});
            } else {
                HashMap map2 = new HashMap();
                try {
                    JSONObject jSONObjectA1 = a1();
                    if (jSONObjectA1 != null && (jSONArray = jSONObjectA1.getJSONArray("collectRuleList")) != null) {
                        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                            JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
                            if (jSONObject != null) {
                                String str2 = (String) jSONObject.get("type");
                                if (TextUtils.isEmpty(str2)) {
                                    continue;
                                } else {
                                    map2.put(str2, new TrackItem(jSONObject));
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                map = map2;
            }
            if (map != null) {
                return (TrackItem) map.get(str);
            }
        }
        return null;
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ValidateResult validateResult;
        JSONObject jSONObject;
        int size;
        Pattern patternCompile;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933667678")) {
            iSurgeon.surgeon$dispatch("-1933667678", new Object[]{this, pVar});
            return;
        }
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " new validate");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "790459718")) {
            validateResult = (ValidateResult) iSurgeon2.surgeon$dispatch("790459718", new Object[]{this});
        } else {
            com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " componentValidate");
            ValidateResult validateResult2 = new ValidateResult();
            JSONObject jSONObjectZ0 = Z0();
            if (jSONObjectZ0 != null && (jSONObject = jSONObjectZ0.getJSONObject("validate")) != null) {
                JSONArray jSONArray = jSONObject.getJSONArray("fields");
                JSONArray jSONArray2 = jSONObject.getJSONArray("regex");
                JSONArray jSONArray3 = jSONObject.getJSONArray("msg");
                if (jSONArray != null && jSONArray2 != null && jSONArray3 != null && !jSONArray.isEmpty() && (size = jSONArray.size()) == jSONArray2.size() && size == jSONArray3.size()) {
                    for (int i10 = 0; i10 < size; i10++) {
                        String string = jSONArray.getString(i10);
                        JSONObject jSONObjectA1 = a1();
                        String str = CodeInputView.EMPTY_TEXT;
                        String string2 = jSONObjectA1 != null ? jSONObjectA1.getString(string) : CodeInputView.EMPTY_TEXT;
                        if (string2 != null) {
                            str = string2;
                        }
                        String string3 = jSONArray2.getString(i10);
                        String string4 = jSONArray3.getString(i10);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this);
                        sb2.append(" componentValidate validateKeyArray[");
                        sb2.append(i10);
                        sb2.append("], validateKey:");
                        sb2.append(string);
                        com.lazada.msg.ui.component.translationpanel.i.b(sb2, ", validateValue:", str, ", regex:", string3);
                        sb2.append(", msg:");
                        sb2.append(string4);
                        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", sb2.toString());
                        try {
                            patternCompile = Pattern.compile(string3);
                        } catch (Exception unused) {
                            patternCompile = null;
                        }
                        if (patternCompile != null && !patternCompile.matcher(str).find()) {
                            com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " componentValidate validateKeyArray[" + i10 + "] validate failed");
                            validateResult2.setValidateState(false);
                            validateResult2.setValidateFailedMsg(string4);
                            validateResult2.setValidateFailedComponent(Y0());
                            break;
                        }
                    }
                }
            }
            validateResult = validateResult2;
        }
        VMValidateResult vMValidateResult = new VMValidateResult(this, validateResult);
        vMValidateResult.setValidateState(validateResult.getValidateState());
        vMValidateResult.setValidateFailedMsg(validateResult.getValidateFailedMsg());
        if (vMValidateResult.isValidateSuccess()) {
            pVar.invoke(Boolean.TRUE, vMValidateResult);
        } else {
            pVar.invoke(Boolean.FALSE, vMValidateResult);
        }
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1154393736")) {
            iSurgeon.surgeon$dispatch("1154393736", new Object[]{this, pVar});
            return;
        }
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " new collectData");
        pVar.invoke(Boolean.TRUE, (Object) null);
    }

    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000707918")) {
            return (String) iSurgeon.surgeon$dispatch("2000707918", new Object[]{this});
        }
        JSONObject jSONObjectZ0 = Z0();
        return jSONObjectZ0 != null ? jSONObjectZ0.getString("type") : AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
    }

    @Nullable
    public final IDMComponent Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1384118329") ? (IDMComponent) iSurgeon.surgeon$dispatch("1384118329", new Object[]{this}) : this.f13820d;
    }

    public final JSONObject Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531857867")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1531857867", new Object[]{this});
        }
        JSONObject data = Y0().getData();
        return data == null ? new JSONObject() : data;
    }

    @NonNull
    public final JSONObject a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315769448")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1315769448", new Object[]{this});
        }
        JSONObject jSONObjectZ0 = Z0();
        JSONObject jSONObject = jSONObjectZ0 != null ? jSONObjectZ0.getJSONObject("fields") : null;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public final void b1(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352452613")) {
            iSurgeon.surgeon$dispatch("1352452613", new Object[]{this, str, str2});
            return;
        }
        com.alibaba.global.payment.sdk.util.k.c("PaymentFloorViewModel", this + " writeFields key: " + str + ", value: " + ((Object) str2));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Y0().writeFields(str, str2);
    }

    @Nullable
    public final Object getChangePayload(@NonNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "560609545") ? iSurgeon.surgeon$dispatch("560609545", new Object[]{this, aVar}) : dt.a.b.a(this, aVar);
    }

    public final boolean isSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1039112388") ? ((Boolean) iSurgeon.surgeon$dispatch("1039112388", new Object[]{this})).booleanValue() : dt.a.b.b(this);
    }

    public final boolean sameFloor(@NonNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584081680") ? ((Boolean) iSurgeon.surgeon$dispatch("-1584081680", new Object[]{this, iAncItemModel})).booleanValue() : IAncItemModel.DefaultImpls.sameFloor(this, iAncItemModel);
    }

    public final int stickyOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "30675178") ? ((Integer) iSurgeon.surgeon$dispatch("30675178", new Object[]{this})).intValue() : dt.a.b.e(this);
    }

    public final int stickyPriority() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1544508167") ? ((Integer) iSurgeon.surgeon$dispatch("-1544508167", new Object[]{this})).intValue() : dt.a.b.f(this);
    }

    @NonNull
    public final String stickyType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-761671568") ? (String) iSurgeon.surgeon$dispatch("-761671568", new Object[]{this}) : dt.a.b.g(this);
    }

    @Override // hk.c
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869247463")) {
            return (String) iSurgeon.surgeon$dispatch("-1869247463", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder(getClass().getSimpleName() + "{" + Integer.toHexString(hashCode()) + " floorType=" + getFloorType() + ", floorName=" + getFloorName() + ", floorVersion=" + getFloorVersion());
        sb2.append((Object) null);
        StringBuilder sb3 = new StringBuilder(", mDmComponent=");
        String str = this.f13820d;
        sb3.append((Object) str);
        if (sb3.toString() == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        sb2.append((Object) str);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // hk.a
    @Nullable
    public final IDMComponent getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1441122245") ? (IDMComponent) iSurgeon.surgeon$dispatch("-1441122245", new Object[]{this}) : O0();
    }
}
