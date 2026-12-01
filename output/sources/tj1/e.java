package tj1;

import android.os.Process;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f69358a;

    static {
        new HashSet(Arrays.asList("app_update", "review"));
        new HashSet(Arrays.asList("native", "unity"));
        f69358a = new HashMap();
        androidx.room.j.d(Process.myUid(), "UID: [", Process.myPid(), "]  PID: [", "] ").concat("PlayCoreVersion");
    }
}
