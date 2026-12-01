package com.taobao.monitor.impl.extension;

import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.monitor.impl.processor.custom.Page;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class ViewProcessExtension {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface CalculateType {
        public static final int DEFAULT = 0;
        public static final int IGNORE = 3;
        public static final int INVALID = 2;
        public static final int VALID = 1;
    }

    public abstract int getViewCalculateType(Page page, @NonNull View view);

    public boolean isValid() {
        return true;
    }
}
