package com.aliexpress.w.library.page.common.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/w/library/page/common/bean/H5Result;", "Ljava/io/Serializable;", "()V", "data", "", "", "getData", "()Ljava/util/Map;", "setData", "(Ljava/util/Map;)V", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "getState", "()Ljava/lang/String;", "setState", "(Ljava/lang/String;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class H5Result implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Map<String, String> data;

    @Nullable
    private String state;

    @Nullable
    public final Map<String, String> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2117195802") ? (Map) iSurgeon.surgeon$dispatch("-2117195802", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "17945154") ? (String) iSurgeon.surgeon$dispatch("17945154", new Object[]{this}) : this.state;
    }

    public final void setData(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503572480")) {
            iSurgeon.surgeon$dispatch("-503572480", new Object[]{this, map});
        } else {
            this.data = map;
        }
    }

    public final void setState(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247299980")) {
            iSurgeon.surgeon$dispatch("-1247299980", new Object[]{this, str});
        } else {
            this.state = str;
        }
    }
}
