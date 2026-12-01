package com.ahe.android.hybrid.tempate;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AEHybridTemplate implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String compilerVersion;
    private String interpreterVersion;
    public String name;
    public String templateUrl;
    public String version;

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705628948")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1705628948", new Object[]{this})).booleanValue();
        }
        return !TextUtils.isEmpty(this.name);
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "490922341")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("490922341", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AEHybridTemplate aEHybridTemplate = (AEHybridTemplate) obj;
            String str = this.name;
            if (str == null ? aEHybridTemplate.name != null : !str.equals(aEHybridTemplate.name)) {
                return false;
            }
            String str2 = this.version;
            String str3 = aEHybridTemplate.version;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public String getCompilerVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-252818369") ? (String) iSurgeon.surgeon$dispatch("-252818369", new Object[]{this}) : this.compilerVersion;
    }

    public String getInterpreterVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "721436718") ? (String) iSurgeon.surgeon$dispatch("721436718", new Object[]{this}) : this.interpreterVersion;
    }

    public boolean isPreset() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816419361") ? ((Boolean) iSurgeon.surgeon$dispatch("-1816419361", new Object[]{this})).booleanValue() : TextUtils.isEmpty(this.version);
    }

    public void setCompilerVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034378519")) {
            iSurgeon.surgeon$dispatch("1034378519", new Object[]{this, str});
        } else {
            this.compilerVersion = str;
        }
    }

    public void setInterpreterVersion(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847695216")) {
            iSurgeon.surgeon$dispatch("847695216", new Object[]{this, str});
        } else {
            this.interpreterVersion = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-849600408")) {
            return (String) iSurgeon.surgeon$dispatch("-849600408", new Object[]{this});
        }
        return "name=" + this.name + "version=" + this.version + "templateUrl=" + this.templateUrl;
    }
}
