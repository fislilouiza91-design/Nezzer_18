package com.alibaba.aliexpress.android.search.core.tab;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class RcmdTabData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String header;
    public List<TabItems> items;
    public JSONObject styleInfo;
    public String tItemType;
    public int tabCount;
    public String textColor;
    public String trace;
    public JSONObject traceJson;

    @Keep
    public static final class TabItems {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String itemPic;
        public String itemTitle;
        public JSONObject param;
        public TabType tabType;
        public String trace;
        public JSONObject traceJson;

        public JSONObject getUtlogMap() {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1509360593")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("-1509360593", new Object[]{this});
            }
            if (this.traceJson == null && (str = this.trace) != null) {
                try {
                    this.traceJson = (JSONObject) JSON.parse(str);
                } catch (Throwable th2) {
                    e.i("RcmdTabData", d8.b.a(CodeInputView.EMPTY_TEXT, th2));
                }
            }
            JSONObject jSONObject = this.traceJson;
            if (jSONObject != null) {
                return jSONObject.getJSONObject("utlogmap");
            }
            return null;
        }
    }

    @Keep
    public static final class TabType {
        public String materialType = ProductTag.TAG_IMAGE;
        public ProductTag selected;
        public ProductTag unSelected;
    }

    public JSONObject getUtlogMap() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2106026606")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2106026606", new Object[]{this});
        }
        if (this.traceJson == null && (str = this.trace) != null) {
            try {
                this.traceJson = (JSONObject) JSON.parse(str);
            } catch (Throwable th2) {
                e.i("RcmdTabData", d8.b.a(CodeInputView.EMPTY_TEXT, th2));
            }
        }
        JSONObject jSONObject = this.traceJson;
        if (jSONObject != null) {
            return jSONObject.getJSONObject("utlogmap");
        }
        return null;
    }
}
