package com.taobao.tao.messagekit.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.messagekit.core.model.IProtocol;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Package<M extends IProtocol> implements Comparable<Package<M>> {
    public long alongTime;
    public int connectionType;
    public Object context;
    public String dataId;
    public int dataSourceType;
    public M msg;
    public long netTime;
    public long offset;
    public long packTime;
    public int sysCode;
    public String tag;
    public int timeout;

    public Package(@NonNull M m12) {
        this.connectionType = 0;
        this.timeout = 60;
        this.msg = m12;
        this.sysCode = m12.sysCode();
    }

    @Override // java.lang.Comparable
    public int compareTo(@Nullable Package r6) {
        return (r6 == null || r6.msg == null || !this.msg.getID().equals(r6.msg.getID())) ? 1 : 0;
    }

    public Package(@NonNull Package<M> r6) {
        this(r6.msg);
        this.dataId = r6.dataId;
        this.dataSourceType = r6.dataSourceType;
        this.tag = r6.tag;
        this.context = r6.context;
    }
}
