package com.lazada.msg.ui.mtop.pojo;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.i0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class CMDFloatData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String FLOAT_TYPE_DETAIL = "detail";
    public static final String FLOAT_TYPE_OFFLINE_NOTICE = "offlineNotice";
    public static final String FLOAT_TYPE_ONLINE_NOTICE = "onlineNotice";
    public static final String FLOAT_TYPE_VACATION_NOTICE = "vacationNotice";
    public List<Action> actionList;
    public String cmdFloatType;
    public String content;
    public long countdown;

    @JSONField(deserialize = false, serialize = false)
    private transient Long mEndTime;
    public List<Placeholder> placeholderList;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FloatType {
    }

    @JSONField(deserialize = false, serialize = false)
    public Action getAction(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286481870")) {
            return (Action) iSurgeon.surgeon$dispatch("-1286481870", new Object[]{this, Integer.valueOf(i12)});
        }
        List<Action> list = this.actionList;
        if (list == null || i12 < 0 || i12 >= list.size()) {
            return null;
        }
        return this.actionList.get(i12);
    }

    @JSONField(deserialize = false, serialize = false)
    public long getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371948207")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1371948207", new Object[]{this})).longValue();
        }
        if (this.mEndTime == null) {
            this.mEndTime = Long.valueOf((this.countdown * 1000) + System.currentTimeMillis());
        }
        return this.mEndTime.longValue();
    }

    @Nullable
    @JSONField(deserialize = false, serialize = false)
    public CharSequence getRichContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412443442")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1412443442", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.content)) {
            return this.content;
        }
        List<Placeholder> list = this.placeholderList;
        return (list == null || list.isEmpty()) ? this.content : i0.a(this.content, list);
    }
}
