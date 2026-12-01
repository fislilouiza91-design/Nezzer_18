package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MutablePropertyReference extends PropertyReference implements kotlin.reflect.h {
    public MutablePropertyReference() {
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.l
    @NotNull
    public abstract /* synthetic */ kotlin.reflect.l.a getGetter();

    @Override // kotlin.reflect.h
    @NotNull
    public abstract /* synthetic */ kotlin.reflect.h.a getSetter();

    @SinceKotlin(version = "1.1")
    public MutablePropertyReference(Object obj) {
        super(obj);
    }

    @SinceKotlin(version = "1.4")
    public MutablePropertyReference(Object obj, Class cls, String str, String str2, int i12) {
        super(obj, cls, str, str2, i12);
    }
}
