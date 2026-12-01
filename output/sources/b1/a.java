package b1;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, Pattern> f5553a;

    static {
        Collections.synchronizedSet(new HashSet());
        f5553a = Collections.synchronizedMap(new HashMap());
    }
}
