package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f43773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f43775c;

    @CanIgnoreReturnValue
    public final void a(Object obj) {
        obj.getClass();
        int i12 = this.f43774b;
        int i13 = i12 + 1;
        Object[] objArr = this.f43773a;
        int length = objArr.length;
        if (length < i13) {
            int i14 = length + (length >> 1) + 1;
            if (i14 < i13) {
                int iHighestOneBit = Integer.highestOneBit(i12);
                i14 = iHighestOneBit + iHighestOneBit;
            }
            if (i14 < 0) {
                i14 = Integer.MAX_VALUE;
            }
            this.f43773a = Arrays.copyOf(objArr, i14);
            this.f43775c = false;
        } else if (this.f43775c) {
            this.f43773a = (Object[]) objArr.clone();
            this.f43775c = false;
        }
        Object[] objArr2 = this.f43773a;
        int i15 = this.f43774b;
        this.f43774b = i15 + 1;
        objArr2[i15] = obj;
    }
}
