package com.taobao.message.common.code;

import ag0.i;
import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.MessageWrapper;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public final class Code implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean DEBUG = true;
    private static final long serialVersionUID = -8184294884843009096L;
    private int cacheHashCode;
    private String clientId;
    private String id;
    private static Map<String, Integer> onlyClientIdMap = new ConcurrentHashMap();
    private static Map<String, Integer> linkIdMap = new ConcurrentHashMap();
    private static Map<String, String> checkMap = new ConcurrentHashMap();

    public static class CodeException extends RuntimeException {
        public CodeException() {
        }

        public CodeException(String str) {
            super(str);
        }

        public CodeException(String str, Throwable th2) {
            super(str, th2);
        }

        public CodeException(Throwable th2) {
            super(th2);
        }

        public CodeException(String str, Throwable th2, boolean z12, boolean z13) {
            super(str, th2, z12, z13);
        }
    }

    public Code(String str) {
        this(str, null);
    }

    private int calcHashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092952610")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2092952610", new Object[]{this})).intValue();
        }
        String str = this.id;
        if (str == null || linkIdMap.containsKey(str)) {
            return 0;
        }
        return this.id.hashCode();
    }

    @VisibleForTesting
    public static void resetTable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1079693856")) {
            iSurgeon.surgeon$dispatch("1079693856", new Object[0]);
            return;
        }
        onlyClientIdMap.clear();
        linkIdMap.clear();
        checkMap.clear();
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059137792")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1059137792", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && Code.class == obj.getClass()) {
            Code code = (Code) obj;
            if (this.id == null || code.id == null) {
                String str3 = this.clientId;
                if (str3 == null && code.clientId == null) {
                    return true;
                }
                if (str3 != null && (str = code.clientId) != null && str3.equals(str)) {
                    return true;
                }
            }
            String str4 = this.id;
            if (str4 != null && (str2 = code.id) != null && str4.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getClientId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1852758993") ? (String) iSurgeon.surgeon$dispatch("1852758993", new Object[]{this}) : this.clientId;
    }

    public String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-649853402") ? (String) iSurgeon.surgeon$dispatch("-649853402", new Object[]{this}) : this.id;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67581257")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-67581257", new Object[]{this})).intValue();
        }
        if (!DEBUG || calcHashCode() == this.cacheHashCode) {
            return this.cacheHashCode;
        }
        throw new CodeException("Stub!");
    }

    public boolean isNull() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214645714")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("214645714", new Object[]{this})).booleanValue();
        }
        return this.id == null && this.clientId == null;
    }

    public String toDisplayName() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "993651591")) {
            return (String) iSurgeon.surgeon$dispatch("993651591", new Object[]{this});
        }
        if (this.id != null) {
            return "N_" + this.id;
        }
        return MessageWrapper.CUSTOM_PRIX + this.clientId;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1656824275")) {
            return (String) iSurgeon.surgeon$dispatch("-1656824275", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Code{id='");
        sb2.append(this.id);
        sb2.append("', clientId='");
        return a0.b(sb2, this.clientId, "'}");
    }

    public Code(String str, String str2) {
        this.id = str;
        this.clientId = str2;
        if (DEBUG) {
            if (str != null && str2 != null) {
                checkMap.put(str2, str);
            }
            if (str == null && str2 != null && checkMap.containsKey(str2) && !onlyClientIdMap.containsKey(str2)) {
                StringBuilder sbC = i.c("Stub! id: ", str, ", clientId:", str2, ", onlyClientIdMap:");
                sbC.append(onlyClientIdMap.toString());
                sbC.append(", linkIdMap: ");
                sbC.append(linkIdMap.toString());
                sbC.append(", checkMap: ");
                sbC.append(checkMap.toString());
                throw new CodeException(sbC.toString());
            }
        }
        if (this.id == null && this.clientId != null) {
            onlyClientIdMap.put(str2, 1);
        }
        if (this.id != null && this.clientId != null && onlyClientIdMap.containsKey(str2)) {
            linkIdMap.put(str, 1);
        }
        this.cacheHashCode = calcHashCode();
    }
}
