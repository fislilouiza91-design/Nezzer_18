package com.aliexpress.framework.antiseptic.utabtest.pojo;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UTABTestBO implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String componentName;
    public String moduleName;

    private UTABTestBO() {
    }

    public static UTABTestBO newInstance(@NonNull String str, @NonNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105797292")) {
            return (UTABTestBO) iSurgeon.surgeon$dispatch("2105797292", new Object[]{str, str2});
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        UTABTestBO uTABTestBO = new UTABTestBO();
        uTABTestBO.componentName = str;
        uTABTestBO.moduleName = str2;
        return uTABTestBO;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746673221")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-746673221", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UTABTestBO uTABTestBO = (UTABTestBO) obj;
            String str = this.componentName;
            if (str == null ? uTABTestBO.componentName != null : !str.equals(uTABTestBO.componentName)) {
                return false;
            }
            String str2 = this.moduleName;
            String str3 = uTABTestBO.moduleName;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360491890")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1360491890", new Object[]{this})).intValue();
        }
        String str = this.componentName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.moduleName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
