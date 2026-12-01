package com.aliexpress.module.addon.anc.data;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MultiOptionBean implements Serializable {
    public boolean checked;

    @Nullable
    public List<Option> multiOption;

    @Nullable
    public String text;

    @Nullable
    public String type;

    @Nullable
    public String value;

    public static class Option implements Serializable {
        public boolean checked;

        @Nullable
        public String text;

        @Nullable
        public String type;

        @Nullable
        public String value;
    }
}
