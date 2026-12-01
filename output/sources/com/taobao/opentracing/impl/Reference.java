package com.taobao.opentracing.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Reference {
    private final String referenceType;
    private final OTSpanContext spanContext;

    public Reference(OTSpanContext oTSpanContext, String str) {
        this.spanContext = oTSpanContext;
        this.referenceType = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Reference reference = (Reference) obj;
            if (this.spanContext.equals(reference.spanContext) && this.referenceType.equals(reference.referenceType)) {
                return true;
            }
        }
        return false;
    }

    public String getReferenceType() {
        return this.referenceType;
    }

    public OTSpanContext getSpanContext() {
        return this.spanContext;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.spanContext, this.referenceType});
    }
}
