package lq1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f61350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f61351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61353d;

    public d(@NotNull List<Pair<String, String>> lookupMap) {
        i.f(lookupMap, "lookupMap");
        this.f61350a = new LinkedHashMap();
        this.f61351b = new LinkedHashSet();
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        for (Pair<String, String> pair : lookupMap) {
            String strComponent1 = pair.component1();
            this.f61350a.put(strComponent1, pair.component2());
            this.f61351b.add(new k((short) strComponent1.charAt(0)));
            int length = strComponent1.length();
            i12 = length < i12 ? length : i12;
            if (length > i13) {
                i13 = length;
            }
        }
        this.f61352c = i12;
        this.f61353d = i13;
    }

    @Override // lq1.e
    public final int a(int i12, @NotNull String str, @NotNull StringBuilder sb2) {
        if (!this.f61351b.contains(new k((short) str.charAt(i12)))) {
            return 0;
        }
        int length = this.f61353d;
        if (i12 + length > str.length()) {
            length = str.length() - i12;
        }
        int i13 = this.f61352c;
        if (i13 > length) {
            return 0;
        }
        while (true) {
            int i14 = length - 1;
            CharSequence charSequenceSubSequence = str.subSequence(i12, i12 + length);
            String str2 = (String) this.f61350a.get(charSequenceSubSequence.toString());
            if (str2 != null) {
                sb2.append(str2);
                return charSequenceSubSequence.length();
            }
            if (length == i13) {
                return 0;
            }
            length = i14;
        }
    }
}
