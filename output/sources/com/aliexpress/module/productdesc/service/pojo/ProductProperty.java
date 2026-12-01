package com.aliexpress.module.productdesc.service.pojo;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProductProperty implements Serializable {
    private static final long serialVersionUID = 5397937372211247900L;

    @Nullable
    public String attrName;

    @Nullable
    public String attrNameId;

    @Nullable
    public String attrValue;

    @Nullable
    public String attrValueId;

    @Nullable
    public List<AttributeValue> attrValues;

    public static class AttributeValue implements Serializable {

        @Nullable
        public String name;

        @Nullable
        public String value;
    }
}
