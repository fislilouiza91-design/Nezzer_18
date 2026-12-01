package com.aliexpress.component.countrypickerv2;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/SelectedNodeInfo;", "Ljava/io/Serializable;", "()V", "code", InitSecurityBridge.BLANK_STRING, "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "name", "getName", "setName", "isValid", InitSecurityBridge.BLANK_STRING, "library_release"}, k = 1, mv = {1, 1, 15})
public final class SelectedNodeInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String code;

    @Nullable
    private String name;

    @Nullable
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "665789636") ? (String) iSurgeon.surgeon$dispatch("665789636", new Object[]{this}) : this.code;
    }

    @Nullable
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1480755614") ? (String) iSurgeon.surgeon$dispatch("-1480755614", new Object[]{this}) : this.name;
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300118415")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-300118415", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.code) || TextUtils.isEmpty(this.name)) ? false : true;
    }

    public final void setCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1128114534")) {
            iSurgeon.surgeon$dispatch("-1128114534", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public final void setName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048459452")) {
            iSurgeon.surgeon$dispatch("1048459452", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }
}
