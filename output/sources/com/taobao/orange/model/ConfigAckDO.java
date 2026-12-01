package com.taobao.orange.model;

import androidx.credentials.d1;
import anet.channel.statist.Dimension;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import com.taobao.orange.OConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Monitor(module = OConstant.MONITOR_PRIVATE_MODULE, monitorPoint = OConstant.POINT_CONFIG_ACK)
public class ConfigAckDO extends StatObject implements Serializable {

    @Dimension
    public String name;

    @Dimension
    public String namespaceId;

    @Dimension
    public String updateTime;

    @Dimension
    public String version;

    public ConfigAckDO() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ConfigAckDO configAckDO = (ConfigAckDO) obj;
        if (this.name.equals(configAckDO.name) && this.namespaceId.equals(configAckDO.namespaceId) && this.updateTime.equals(configAckDO.updateTime)) {
            return this.version.equals(configAckDO.version);
        }
        return false;
    }

    public int hashCode() {
        return this.version.hashCode() + d1.a(d1.a(this.name.hashCode() * 31, 31, this.namespaceId), 31, this.updateTime);
    }

    public ConfigAckDO(String str, String str2, String str3, String str4) {
        this.name = str;
        this.namespaceId = str2;
        this.updateTime = str3;
        this.version = str4;
    }
}
