package com.alibaba.fastjson.parser;

import androidx.core.util.c;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import com.taobao.ju.track.impl.TrackImpl;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ParseContext {
    public final Object fieldName;
    public Object object;
    public final ParseContext parent;
    private transient String path;
    public Type type;

    public ParseContext(ParseContext parseContext, Object obj, Object obj2) {
        this.parent = parseContext;
        this.object = obj;
        this.fieldName = obj2;
    }

    public String toString() {
        if (this.path == null) {
            if (this.parent == null) {
                this.path = WeexUrlConvertRule.KEY_QUERY_PATH_VALUE;
            } else if (this.fieldName instanceof Integer) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.parent.toString());
                sb2.append("[");
                this.path = c.a(sb2, "]", this.fieldName);
            } else {
                this.path = this.parent.toString() + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + this.fieldName;
            }
        }
        return this.path;
    }
}
