package com.taobao.message.common.inter.service.model.pdo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageSettingDO {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int STATUS_INVALID = 0;
    public static int STATUS_NORMAL = 1;
    public String desc;
    public boolean pushStatus;
    public int status;
    public String switchType;
    public String title;
    public long version;

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743806789")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1743806789", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MessageSettingDO messageSettingDO = (MessageSettingDO) obj;
            if (this.pushStatus != messageSettingDO.pushStatus || this.status != messageSettingDO.status || this.version != messageSettingDO.version) {
                return false;
            }
            String str = this.switchType;
            if (str == null ? messageSettingDO.switchType != null : !str.equals(messageSettingDO.switchType)) {
                return false;
            }
            String str2 = this.title;
            if (str2 == null ? messageSettingDO.title != null : !str2.equals(messageSettingDO.title)) {
                return false;
            }
            String str3 = this.desc;
            String str4 = messageSettingDO.desc;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718700804")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-718700804", new Object[]{this})).intValue();
        }
        String str = this.switchType;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.desc;
        int iHashCode3 = (((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.pushStatus ? 1 : 0)) * 31) + this.status) * 31;
        long j12 = this.version;
        return iHashCode3 + ((int) (j12 ^ (j12 >>> 32)));
    }
}
