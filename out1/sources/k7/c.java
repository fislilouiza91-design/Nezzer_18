package k7;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f14391c;

    /* JADX WARN: Code duplicated, block: B:107:0x0103  */
    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cf  */
    public static int b(b bVar) {
        int i10;
        if (bVar == null) {
            return 0;
        }
        int i11 = bVar.f14372c;
        int i12 = 9;
        if (i11 >= 8) {
            float f10 = bVar.f14373d;
            if (f10 >= 1.9f) {
                i10 = 10;
            } else if (f10 >= 1.8f) {
                i10 = 9;
            } else if (f10 >= 1.7f) {
                i10 = 8;
            } else if (f10 >= 1.5f) {
                i10 = 7;
            } else if (f10 >= 1.4f) {
                i10 = 6;
            } else if (f10 >= 1.3f) {
                i10 = 5;
            } else if (f10 >= 1.2f) {
                i10 = 4;
            } else if (f10 >= 1.0f) {
                i10 = 3;
            } else {
                i10 = 1;
            }
        } else {
            float f11 = bVar.f14373d;
            if (f11 >= 2.4f) {
                i10 = 10;
            } else if (f11 >= 2.2f) {
                i10 = 9;
            } else if (f11 >= 2.0f) {
                i10 = 8;
            } else if (f11 >= 1.8f) {
                i10 = 7;
            } else if (f11 >= 1.5f) {
                i10 = 6;
            } else if (f11 >= 1.3f) {
                i10 = 5;
            } else if (f11 >= 1.2f) {
                i10 = 3;
            } else if (f11 >= 1.0f) {
                i10 = 2;
            } else {
                i10 = 1;
            }
        }
        float f12 = bVar.f14374e;
        if (i11 >= 8) {
            if (f12 >= 1.6f) {
                i12 = 10;
            } else if (f12 < 1.5f) {
                if (f12 >= 1.4f) {
                    i12 = 8;
                } else if (f12 >= 1.3f) {
                    i12 = 6;
                } else if (f12 >= 1.2f) {
                    i12 = 5;
                } else if (f12 >= 1.1f) {
                    i12 = 3;
                } else if (f12 >= 1.0f) {
                    i12 = 2;
                } else {
                    i12 = 1;
                }
            }
        } else if (f12 >= 2.0f) {
            i12 = 10;
        } else if (f12 < 1.8f) {
            if (f12 >= 1.6f) {
                i12 = 8;
            } else if (f12 >= 1.5f) {
                i12 = 7;
            } else if (f12 >= 1.4f) {
                i12 = 6;
            } else if (f12 >= 1.3f) {
                i12 = 5;
            } else if (f12 >= 1.2f) {
                i12 = 4;
            } else if (f12 >= 1.1f) {
                i12 = 3;
            } else if (f12 >= 1.0f) {
                i12 = 2;
            } else {
                i12 = 1;
            }
        }
        return (i10 + i12) / 2;
    }

    public final int a(String str) {
        if (this.f14389a == null) {
            return -1;
        }
        String[] strArr = this.f14391c;
        for (int length = strArr.length - 1; length >= 0; length--) {
            String str2 = strArr[length];
            if (str2 != null && str2.contains(str)) {
                return length;
            }
        }
        return -1;
    }
}
