package lq1;

import com.huawei.hms.framework.common.NetworkUtil;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends e {

    @NotNull
    public final LinkedHashMap a;

    @NotNull
    public final LinkedHashSet b;
    public final int c;
    public final int d;

    public d(@NotNull List<Pair<String, String>> list) {
        i.f(list, "lookupMap");
        this.a = new LinkedHashMap();
        this.b = new LinkedHashSet();
        int i = NetworkUtil.UNAVAILABLE;
        int i2 = 0;
        for (Pair<String, String> pair : list) {
            String str = (String) pair.component1();
            this.a.put(str, (String) pair.component2());
            this.b.add(new k((short) str.charAt(0)));
            int length = str.length();
            i = length < i ? length : i;
            if (length > i2) {
                i2 = length;
            }
        }
        this.c = i;
        this.d = i2;
    }

    @Override // lq1.e
    public final int a(int i, @NotNull String str, @NotNull StringBuilder sb) {
        if (!this.b.contains(new k((short) str.charAt(i)))) {
            return 0;
        }
        int length = this.d;
        if (i + length > str.length()) {
            length = str.length() - i;
        }
        int i2 = this.c;
        if (i2 > length) {
            return 0;
        }
        while (true) {
            int i3 = length - 1;
            CharSequence charSequenceSubSequence = str.subSequence(i, i + length);
            String str2 = (String) this.a.get(charSequenceSubSequence.toString());
            if (str2 != null) {
                sb.append(str2);
                return charSequenceSubSequence.length();
            }
            if (length == i2) {
                return 0;
            }
            length = i3;
        }
    }
}
