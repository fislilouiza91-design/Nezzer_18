package com.alibaba.fastjson.serializer;

import androidx.core.util.c;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import com.taobao.ju.track.impl.TrackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SerialContext {
    public final int features;
    public final Object fieldName;
    public final Object object;
    public final SerialContext parent;

    public SerialContext(SerialContext serialContext, Object obj, Object obj2, int i12) {
        this.parent = serialContext;
        this.object = obj;
        this.fieldName = obj2;
        this.features = i12;
    }

    public String toString() {
        if (this.parent == null) {
            return WeexUrlConvertRule.KEY_QUERY_PATH_VALUE;
        }
        if (this.fieldName instanceof Integer) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.parent.toString());
            sb2.append("[");
            return c.a(sb2, "]", this.fieldName);
        }
        return this.parent.toString() + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + this.fieldName;
    }
}
