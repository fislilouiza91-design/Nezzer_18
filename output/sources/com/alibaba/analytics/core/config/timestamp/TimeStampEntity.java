package com.alibaba.analytics.core.config.timestamp;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.TableName;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import hh.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("timestamp_config")
public class TimeStampEntity extends b {

    @Column(OfficialTabModelKey.NAMESPACE)
    public String namespace;

    @Column("timestamp")
    public String timestamp;

    public TimeStampEntity() {
    }

    public TimeStampEntity(String str, String str2) {
        this.namespace = str;
        this.timestamp = str2;
    }
}
