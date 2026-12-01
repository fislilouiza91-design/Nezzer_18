package com.taobao.orange.model;

import anet.channel.statist.Dimension;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import aq0.a0;
import com.taobao.orange.OConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Monitor(module = OConstant.MONITOR_PRIVATE_MODULE, monitorPoint = OConstant.POINT_INDEX_ACK)
public class IndexAckDO extends StatObject implements Serializable {

    @Dimension
    public String indexId;

    @Dimension
    public String md5;

    @Dimension
    public String updateTime;

    public IndexAckDO() {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IndexAckDO{indexId='");
        sb2.append(this.indexId);
        sb2.append("', updateTime='");
        sb2.append(this.updateTime);
        sb2.append("', md5='");
        return a0.b(sb2, this.md5, "'}");
    }

    public IndexAckDO(String str, String str2, String str3) {
        this.indexId = str;
        this.updateTime = str2;
        this.md5 = str3;
    }
}
