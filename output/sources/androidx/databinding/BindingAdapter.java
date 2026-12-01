package androidx.databinding;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Target({ElementType.METHOD})
public @interface BindingAdapter {
    boolean requireAll() default true;

    String[] value();
}
