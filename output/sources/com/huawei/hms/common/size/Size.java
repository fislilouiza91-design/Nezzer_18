package com.huawei.hms.common.size;

import androidx.emoji2.text.flatbuffer.d;
import com.huawei.hms.common.internal.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Size {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f47019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f47020b;

    public Size(int i12, int i13) {
        this.f47019a = i12;
        this.f47020b = i13;
    }

    public static Size parseSize(String str) {
        try {
            int iIndexOf = str.indexOf("x");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf("*");
            }
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (Exception unused) {
            throw new IllegalArgumentException("Size parses failed");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.f47019a == size.f47019a && this.f47020b == size.f47020b) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.f47020b;
    }

    public final int getWidth() {
        return this.f47019a;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
    }

    public final String toString() {
        return d.a(this.f47019a, this.f47020b, "Width is ", " Height is ");
    }
}
