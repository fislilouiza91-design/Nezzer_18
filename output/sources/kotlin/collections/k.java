package kotlin.collections;

import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k extends d<Integer> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f57933a;

    public k(int[] iArr) {
        this.f57933a = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0024 A[RETURN] */
    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f57933a;
        kotlin.jvm.internal.i.f(iArr, "<this>");
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            if (iIntValue == iArr[i12]) {
                if (i12 >= 0) {
                    return true;
                }
                return false;
            }
            i12++;
        }
        i12 = -1;
        if (i12 >= 0) {
            return true;
        }
        return false;
    }

    @Override // kotlin.collections.d, java.util.List
    public final Object get(int i12) {
        return Integer.valueOf(this.f57933a[i12]);
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public final int getSize() {
        return this.f57933a.length;
    }

    @Override // kotlin.collections.d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f57933a;
        kotlin.jvm.internal.i.f(iArr, "<this>");
        int length = iArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (iIntValue == iArr[i12]) {
                return i12;
            }
        }
        return -1;
    }

    @Override // kotlin.collections.b, java.util.Collection
    public final boolean isEmpty() {
        return this.f57933a.length == 0;
    }

    @Override // kotlin.collections.d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f57933a;
        kotlin.jvm.internal.i.f(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i12 = length - 1;
                if (iIntValue == iArr[length]) {
                    return length;
                }
                if (i12 >= 0) {
                    length = i12;
                }
            }
        }
        return -1;
    }
}
