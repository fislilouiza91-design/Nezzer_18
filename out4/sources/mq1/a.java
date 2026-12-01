package mq1;

import lq1.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a extends e {
    @Override // lq1.e
    public final int a(int i, @NotNull String str, @NotNull StringBuilder sb) {
        return b(str.charAt(i), sb) ? 1 : 0;
    }

    public abstract boolean b(int i, @NotNull StringBuilder sb);
}
