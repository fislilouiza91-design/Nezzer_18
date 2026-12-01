package if1;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f55948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f55949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55951d;

    public c(HashMap map) {
        this.f55948a = map;
        this.f55949b = new ArrayList(map.keySet());
        for (Integer num : map.values()) {
            this.f55950c = num.intValue() + this.f55950c;
        }
    }
}
