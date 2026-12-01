package com.taobao.orange.model;

import android.text.TextUtils;
import aq0.a0;
import com.taobao.orange.OConstant;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CandidateDO implements Serializable {
    private static final String TAG = "CandidateDO";
    public String match;
    public String md5;
    public String resourceId;
    public String version;

    public boolean checkMatch(String str) {
        try {
            MultiAnalyze multiAnalyzeComplie = MultiAnalyze.complie(this.match, true);
            boolean zMatch = multiAnalyzeComplie.match();
            if (multiAnalyzeComplie.unitAnalyzes.size() == 1 && "did_hash".equals(multiAnalyzeComplie.unitAnalyzes.get(0).key)) {
                String str2 = str + ":" + this.version + ":" + this.match;
                if (zMatch) {
                    OrangeMonitor.commitSuccess(OConstant.MONITOR_MODULE, "did_hash", str2);
                    return zMatch;
                }
                OrangeMonitor.commitFail(OConstant.MONITOR_MODULE, "did_hash", str2, null, null);
            }
            return zMatch;
        } catch (Exception e) {
            OLog.e(TAG, "checkMatch", e, new Object[0]);
            return false;
        }
    }

    public boolean checkValid() {
        if (!TextUtils.isEmpty(this.resourceId) && !TextUtils.isEmpty(this.match) && !TextUtils.isEmpty(this.version)) {
            return true;
        }
        OLog.w(TAG, "lack param", new Object[0]);
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CandidateDO candidateDO = (CandidateDO) obj;
            String str = this.resourceId;
            if (str == null ? candidateDO.resourceId != null : !str.equals(candidateDO.resourceId)) {
                return false;
            }
            String str2 = this.match;
            if (str2 == null ? candidateDO.match != null : !str2.equals(candidateDO.match)) {
                return false;
            }
            String str3 = this.version;
            String str4 = candidateDO.version;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CandidateDO{match:'");
        sb.append(this.match);
        sb.append("', version:'");
        return a0.b(sb, this.version, "'}");
    }
}
