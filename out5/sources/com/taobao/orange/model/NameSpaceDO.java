package com.taobao.orange.model;

import android.os.Build;
import android.text.TextUtils;
import aq0.a0;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.SPUtil;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NameSpaceDO implements Serializable {
    public static final int HIGH_INIT = 0;
    public static final int HIGH_LAZY = 1;
    public static final String LEVEL_DEFAULT = "DEFAULT";
    public static final String LEVEL_HIGH = "HIGH";
    private static final String TAG = "NameSpaceDO";
    public static final String TYPE_CUSTOM = "CUSTOM";
    public static final String TYPE_STANDARD = "STANDARD";
    private static final long serialVersionUID = -4740785816043854483L;
    public List<CandidateDO> candidates;
    private String changeVersion;
    public transient CandidateDO curCandidateDO;
    public transient boolean hasChanged;
    public Integer highLazy = 0;
    public String loadLevel;
    public String md5;
    public String name;
    public String resourceId;
    public String type;
    public String version;

    private boolean skipCheckConfigValid(ConfigDO configDO, boolean z) {
        if (!z) {
            String str = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "appVersion", "");
            String str2 = (String) SPUtil.getFromSharePreference(GlobalOrange.context, OConstant.SYSKEY_OS_VERSION, "");
            if (TextUtils.equals(str, GlobalOrange.appVersion) && TextUtils.equals(str2, String.valueOf(Build.VERSION.SDK_INT))) {
                if (configDO != null && configDO.getConfigStatus() == 2) {
                    OLog.e(TAG, "skipCheckConfigValid update failed config", OfficialTabModelKey.NAME, configDO.name, "localVersion", configDO.getCurVersion(), "localChangeVersion", configDO.getChangeVersion(), OConstant.DIMEN_CONFIG_CHANGE_VERSION, this.changeVersion);
                    OrangeMonitor.commitCount(OConstant.POINT_EXT_CFG_CHECK, OConstant.POINT_CONFIG_UPDATE_FAIL_COUNTS, configDO.name, 1.0d);
                    z = true;
                }
            } else if (configDO != null) {
                configDO.setConfigStatus(2);
                OLog.e(TAG, "skipCheckConfigValid localEnvironment changed", new Object[0]);
                z = true;
            }
        }
        long j = configDO == null ? 0L : OrangeUtils.parseLong(configDO.getChangeVersion());
        return ((j == 0 && OrangeUtils.parseLong(this.changeVersion) == 0) || j < OrangeUtils.parseLong(this.changeVersion) || z) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    public boolean checkValid(ConfigDO configDO, boolean z) {
        char c;
        ?? r17;
        if (skipCheckConfigValid(configDO, z)) {
            if (configDO != null) {
                OLog.e(TAG, "skipCheckConfigValid", OfficialTabModelKey.NAME, configDO.name, OConstant.DIMEN_CONFIG_CHANGE_VERSION, this.changeVersion, "version", this.version, "localChangeVersion", configDO.getChangeVersion(), "localVersion", configDO.getCurVersion());
            }
            return false;
        }
        long j = 0;
        long j2 = configDO == null ? 0L : OrangeUtils.parseLong(configDO.getCurVersion());
        boolean z2 = (configDO == null || configDO.candidate == null) ? false : true;
        if (configDO != null && !z2) {
            j = OrangeUtils.parseLong(configDO.version);
        }
        long j3 = OrangeUtils.parseLong(this.version);
        List<CandidateDO> list = this.candidates;
        if (list != null && !list.isEmpty()) {
            if (OLog.isPrintLog(0)) {
                c = 2;
                OLog.v(TAG, "checkCandidates start", "config", this.name, "candidates.size", Integer.valueOf(this.candidates.size()));
            } else {
                c = 2;
            }
            for (int i = 0; i < this.candidates.size(); i++) {
                CandidateDO candidateDO = this.candidates.get(i);
                if (OLog.isPrintLog(0)) {
                    Integer numValueOf = Integer.valueOf(i);
                    r17 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = PowerMsg4WW.KEY_INDEX;
                    objArr[1] = numValueOf;
                    objArr[c] = candidateDO;
                    OLog.v(TAG, "checkCandidate start", objArr);
                } else {
                    r17 = 1;
                }
                if (candidateDO.checkValid() && candidateDO.checkMatch(this.name)) {
                    if (z2 && OrangeUtils.parseLong(candidateDO.version) == j2) {
                        if (OLog.isPrintLog(r17)) {
                            OLog.d(TAG, "checkCandidate match but no version update", new Object[0]);
                        }
                        return false;
                    }
                    if (OLog.isPrintLog(r17)) {
                        Long lValueOf = Long.valueOf(j2);
                        String str = candidateDO.version;
                        Object[] objArr2 = new Object[4];
                        objArr2[0] = "localV";
                        objArr2[r17] = lValueOf;
                        objArr2[c] = "remoteV";
                        objArr2[3] = str;
                        OLog.d(TAG, "checkCandidate match", objArr2);
                    }
                    this.curCandidateDO = candidateDO;
                    return r17;
                }
            }
            if (OLog.isPrintLog(1)) {
                OLog.d(TAG, "checkCandidates finish", "not any match");
            }
        }
        boolean z3 = j3 != j;
        if (!z3 && OLog.isPrintLog(1)) {
            OLog.d(TAG, "checkValid", "no version update");
        }
        return z3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NameSpaceDO nameSpaceDO = (NameSpaceDO) obj;
            String str = this.loadLevel;
            if (str == null ? nameSpaceDO.loadLevel != null : !str.equals(nameSpaceDO.loadLevel)) {
                return false;
            }
            String str2 = this.md5;
            if (str2 == null ? nameSpaceDO.md5 != null : !str2.equals(nameSpaceDO.md5)) {
                return false;
            }
            String str3 = this.name;
            if (str3 == null ? nameSpaceDO.name != null : !str3.equals(nameSpaceDO.name)) {
                return false;
            }
            String str4 = this.resourceId;
            if (str4 == null ? nameSpaceDO.resourceId != null : !str4.equals(nameSpaceDO.resourceId)) {
                return false;
            }
            String str5 = this.version;
            if (str5 == null ? nameSpaceDO.version != null : !str5.equals(nameSpaceDO.version)) {
                return false;
            }
            if (getChangeVersion() == null ? nameSpaceDO.getChangeVersion() != null : !getChangeVersion().equals(nameSpaceDO.getChangeVersion())) {
                return false;
            }
            List<CandidateDO> list = this.candidates;
            List<CandidateDO> list2 = nameSpaceDO.candidates;
            if (list != null) {
                return list.equals(list2);
            }
            if (list2 == null) {
                return true;
            }
        }
        return false;
    }

    public String getChangeVersion() {
        return this.changeVersion;
    }

    public void setChangeVersion(String str) {
        this.changeVersion = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NameSpaceDO{loadLevel='");
        sb.append(this.loadLevel);
        sb.append("', name='");
        sb.append(this.name);
        sb.append("', version='");
        return a0.b(sb, this.version, "'}");
    }
}
