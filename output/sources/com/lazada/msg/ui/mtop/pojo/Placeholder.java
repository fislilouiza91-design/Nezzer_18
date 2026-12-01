package com.lazada.msg.ui.mtop.pojo;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class Placeholder extends Action {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TYPE_ACTION = "action";
    public static final String TYPE_TEXT = "text";
    public static final String VALUE_TYPE_DATE = "date";
    public static final String VALUE_TYPE_TEXT = "text";
    public boolean isBold;

    @JSONField(deserialize = false, serialize = false)
    private transient Integer mTextColor;

    @JSONField(deserialize = false, serialize = false)
    private transient boolean mTextColorParsed;
    public String placeholder;

    @JSONField(name = "textColor")
    public String textColorStr;
    public String type;
    public String valueType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ValueType {
    }

    @JSONField(deserialize = false, serialize = false)
    public Integer getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406002113")) {
            return (Integer) iSurgeon.surgeon$dispatch("406002113", new Object[]{this});
        }
        if (!this.mTextColorParsed) {
            this.mTextColor = d.a(this.textColorStr);
            this.mTextColorParsed = true;
        }
        return this.mTextColor;
    }

    @JSONField(deserialize = false, serialize = false)
    public boolean isAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "188843806")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("188843806", new Object[]{this})).booleanValue();
        }
        if (TextUtils.isEmpty(this.type)) {
            return false;
        }
        return "action".equals(this.type);
    }

    @JSONField(deserialize = false, serialize = false)
    public boolean isDateValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508839611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("508839611", new Object[]{this})).booleanValue();
        }
        if (TextUtils.isEmpty(this.valueType)) {
            return false;
        }
        return "date".equals(this.valueType);
    }
}
