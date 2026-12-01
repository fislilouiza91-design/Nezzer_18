package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i12, kotlin.reflect.g gVar, String str, String str2) {
        super(i12, CallableReference.NO_RECEIVER, ((c) gVar).getJClass(), str, str2, !(gVar instanceof kotlin.reflect.d) ? 1 : 0);
    }

    @SinceKotlin(version = "1.4")
    public FunctionReferenceImpl(int i12, Class cls, String str, String str2, int i13) {
        super(i12, CallableReference.NO_RECEIVER, cls, str, str2, i13);
    }

    @SinceKotlin(version = "1.4")
    public FunctionReferenceImpl(int i12, Object obj, Class cls, String str, String str2, int i13) {
        super(i12, obj, cls, str, str2, i13);
    }
}
