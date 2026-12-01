package com.alibaba.aliexpress.android.search.core.tab;

import androidx.annotation.Keep;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ua.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/tab/RcmdTabBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "getTabJSONData", "()Lcom/alibaba/fastjson/JSONObject;", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "object", "Lcom/alibaba/fastjson/JSONObject;", "getObject", "setObject", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/alibaba/aliexpress/android/search/core/tab/RcmdTabData;", "Lcom/alibaba/aliexpress/android/search/core/tab/RcmdTabData;", "getData", "()Lcom/alibaba/aliexpress/android/search/core/tab/RcmdTabData;", "setData", "(Lcom/alibaba/aliexpress/android/search/core/tab/RcmdTabData;)V", CodeInputView.EMPTY_TEXT, "isExposured", "Z", "()Z", "setExposured", "(Z)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RcmdTabBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static boolean CAN_CEILING = false;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static boolean DEBUG_CEILING_STATUS = false;

    @NotNull
    public static final String TYPE_NAME = "nt_rcmd_tab";

    @Nullable
    private RcmdTabData data;
    private boolean isExposured;

    @Nullable
    private JSONObject object;

    /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.tab.RcmdTabBean$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1949382764")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1949382764", new Object[]{this})).booleanValue();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "1673083017") ? ((Boolean) iSurgeon2.surgeon$dispatch("1673083017", new Object[]{this})).booleanValue() : RcmdTabBean.CAN_CEILING)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (!(InstrumentAPI.support(iSurgeon3, "140006651") ? ((Boolean) iSurgeon3.surgeon$dispatch("140006651", new Object[]{this})).booleanValue() : RcmdTabBean.DEBUG_CEILING_STATUS)) {
                    return false;
                }
            }
            return true;
        }

        public final void b(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1246045283")) {
                iSurgeon.surgeon$dispatch("1246045283", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                RcmdTabBean.CAN_CEILING = z10;
            }
        }
    }

    @Nullable
    public final RcmdTabData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "305500200") ? (RcmdTabData) iSurgeon.surgeon$dispatch("305500200", new Object[]{this}) : this.data;
    }

    @Nullable
    public final JSONObject getObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "153095856") ? (JSONObject) iSurgeon.surgeon$dispatch("153095856", new Object[]{this}) : this.object;
    }

    @Nullable
    public final JSONObject getTabJSONData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1913337228") ? (JSONObject) iSurgeon.surgeon$dispatch("-1913337228", new Object[]{this}) : this.object;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-506431434") ? (String) iSurgeon.surgeon$dispatch("-506431434", new Object[]{this}) : TYPE_NAME;
    }

    public final boolean isExposured() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1984511702") ? ((Boolean) iSurgeon.surgeon$dispatch("1984511702", new Object[]{this})).booleanValue() : this.isExposured;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends w9.b> w9.a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766451938")) {
            return (w9.a) iSurgeon.surgeon$dispatch("-766451938", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        d dVar = new d();
        dVar.setStickyInfo(new dt.d(INSTANCE.a(), 14));
        this.object = data;
        this.data = (RcmdTabData) data.toJavaObject(RcmdTabData.class);
        dVar.setOriginData(originData);
        dVar.setSearchResult(result);
        dVar.P0(this);
        return dVar;
    }

    public final void setData(@Nullable RcmdTabData rcmdTabData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223094384")) {
            iSurgeon.surgeon$dispatch("223094384", new Object[]{this, rcmdTabData});
        } else {
            this.data = rcmdTabData;
        }
    }

    public final void setExposured(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486936854")) {
            iSurgeon.surgeon$dispatch("-1486936854", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isExposured = z10;
        }
    }

    public final void setObject(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182636180")) {
            iSurgeon.surgeon$dispatch("-1182636180", new Object[]{this, jSONObject});
        } else {
            this.object = jSONObject;
        }
    }
}
