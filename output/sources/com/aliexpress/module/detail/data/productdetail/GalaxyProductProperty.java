package com.aliexpress.module.detail.data.productdetail;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxyProductProperty implements Serializable {
    private static final long serialVersionUID = 5397937372211247900L;

    @Nullable
    public String attrValueId;

    @Nullable
    public List<AttributeValue> attrValues;

    @Nullable
    public String name;

    @Nullable
    public String nameId;

    @Nullable
    public String value;

    public static class AttributeValue implements Serializable {

        @Nullable
        public String name;

        @Nullable
        public String value;
    }
}
