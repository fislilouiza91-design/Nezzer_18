package com.alibaba.aliexpress.android.search.core.header.category;

import androidx.annotation.Keep;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u00100¨\u0006<"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/category/SrpCategoryBean;", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "getTypeName", "()Ljava/lang/String;", "Lw9/b;", "T", "Lcom/alibaba/fastjson/JSONObject;", "originData", AHEScrollableLayout.MSG_PROPERTY_data, "result", "Lw9/a;", "onParse", "(Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lw9/b;)Lw9/a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "contentV2", "Ljava/util/ArrayList;", "getContentV2", "()Ljava/util/ArrayList;", "setContentV2", "(Ljava/util/ArrayList;)V", CodeInputView.EMPTY_TEXT, "isNewVersion", "Z", "()Z", "setNewVersion", "(Z)V", CodeInputView.EMPTY_TEXT, "versionCode", "I", "getVersionCode", "()I", "setVersionCode", "(I)V", CodeInputView.EMPTY_TEXT, "stickyHeaderScale", "F", "getStickyHeaderScale", "()F", "setStickyHeaderScale", "(F)V", "attributeId", "Ljava/lang/String;", "getAttributeId", "setAttributeId", "(Ljava/lang/String;)V", "utLogMap", "Lcom/alibaba/fastjson/JSONObject;", "getUtLogMap", "()Lcom/alibaba/fastjson/JSONObject;", "setUtLogMap", "(Lcom/alibaba/fastjson/JSONObject;)V", "modName", "getModName", "setModName", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SrpCategoryBean extends BaseSearchBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NAME = "nt_fast_category_header";

    @Nullable
    private String attributeId;

    @Nullable
    private ArrayList<JSONObject> contentV2;

    @Nullable
    private String modName;
    private float stickyHeaderScale;

    @Nullable
    private JSONObject utLogMap;
    private boolean isNewVersion = true;
    private int versionCode = 1;

    @Nullable
    public final String getAttributeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "629994408") ? (String) iSurgeon.surgeon$dispatch("629994408", new Object[]{this}) : this.attributeId;
    }

    @Nullable
    public final ArrayList<JSONObject> getContentV2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1295263892") ? (ArrayList) iSurgeon.surgeon$dispatch("1295263892", new Object[]{this}) : this.contentV2;
    }

    @Nullable
    public final String getModName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1011656574") ? (String) iSurgeon.surgeon$dispatch("1011656574", new Object[]{this}) : this.modName;
    }

    public final float getStickyHeaderScale() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564237067") ? ((Float) iSurgeon.surgeon$dispatch("564237067", new Object[]{this})).floatValue() : this.stickyHeaderScale;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public String getTypeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2105358998") ? (String) iSurgeon.surgeon$dispatch("-2105358998", new Object[]{this}) : TYPE_NAME;
    }

    @Nullable
    public final JSONObject getUtLogMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29301188") ? (JSONObject) iSurgeon.surgeon$dispatch("29301188", new Object[]{this}) : this.utLogMap;
    }

    public final int getVersionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "508491549") ? ((Integer) iSurgeon.surgeon$dispatch("508491549", new Object[]{this})).intValue() : this.versionCode;
    }

    public final boolean isNewVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "749563163") ? ((Boolean) iSurgeon.surgeon$dispatch("749563163", new Object[]{this})).booleanValue() : this.isNewVersion;
    }

    @Override // com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean
    @NotNull
    public <T extends w9.b> w9.a onParse(@NotNull JSONObject originData, @NotNull JSONObject data, @NotNull T result) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-578549910")) {
            return (w9.a) iSurgeon.surgeon$dispatch("-578549910", new Object[]{this, originData, data, result});
        }
        i.f(originData, "originData");
        i.f(data, AHEScrollableLayout.MSG_PROPERTY_data);
        i.f(result, "result");
        JSONArray jSONArray = data.getJSONArray("content");
        boolean booleanValue = data.getBooleanValue("isNewVersion");
        int intValue = data.getIntValue("versionCode");
        float floatValue = data.getFloatValue("stickyHeaderScale");
        this.attributeId = data.getString("attributeId");
        JSONObject jSONObject = data.getJSONObject("trace");
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("utLogMap") : null;
        this.utLogMap = jSONObject2;
        this.modName = jSONObject2 != null ? jSONObject2.getString("mod_name") : null;
        if (jSONArray != null && jSONArray.size() > 0) {
            this.contentV2 = new ArrayList<>();
            int size = jSONArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    ArrayList<JSONObject> arrayList = this.contentV2;
                    Result.constructor-impl(arrayList != null ? Boolean.valueOf(arrayList.add(jSONObject3)) : null);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
            this.isNewVersion = booleanValue;
            this.versionCode = intValue;
            this.stickyHeaderScale = floatValue;
        }
        b bVar = new b();
        bVar.setOriginData(originData);
        bVar.N0(this);
        return bVar;
    }

    public final void setAttributeId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50006222")) {
            iSurgeon.surgeon$dispatch("50006222", new Object[]{this, str});
        } else {
            this.attributeId = str;
        }
    }

    public final void setContentV2(@Nullable ArrayList<JSONObject> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178089820")) {
            iSurgeon.surgeon$dispatch("-178089820", new Object[]{this, arrayList});
        } else {
            this.contentV2 = arrayList;
        }
    }

    public final void setModName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319670856")) {
            iSurgeon.surgeon$dispatch("-319670856", new Object[]{this, str});
        } else {
            this.modName = str;
        }
    }

    public final void setNewVersion(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309121571")) {
            iSurgeon.surgeon$dispatch("-309121571", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isNewVersion = z10;
        }
    }

    public final void setStickyHeaderScale(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492574087")) {
            iSurgeon.surgeon$dispatch("-492574087", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.stickyHeaderScale = f10;
        }
    }

    public final void setUtLogMap(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385182680")) {
            iSurgeon.surgeon$dispatch("385182680", new Object[]{this, jSONObject});
        } else {
            this.utLogMap = jSONObject;
        }
    }

    public final void setVersionCode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496567667")) {
            iSurgeon.surgeon$dispatch("-496567667", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.versionCode = i10;
        }
    }
}
