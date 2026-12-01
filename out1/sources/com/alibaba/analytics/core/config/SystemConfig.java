package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.db.annotation.Column;
import com.alibaba.analytics.core.db.annotation.TableName;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@TableName("utap_system")
public class SystemConfig extends hh.b {

    @Column("key")
    protected String key;

    @Column("value")
    protected String value;
}
