package kotlin.reflect.jvm.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.findPropertyDescriptor$lambda$4(v0.a, obj, obj2);
    }
}
