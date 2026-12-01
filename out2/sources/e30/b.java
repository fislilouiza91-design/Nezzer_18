package e30;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    Map<String, ?> a();

    void b(int i, String str);

    void c(long j, boolean z, boolean z2);

    void clearMockCheckInfo();

    void d(String str);

    Set getMockCheckedIndexIDs();

    String getMockConfig();

    String getMockParamData();

    String getPersistentMockData();

    long getPersistentTimeTravelSec();

    long getTimeTravelSec();

    boolean isConstraintMocking();

    boolean isConstraintMockingDone();

    boolean isConstraintMockingForceCheck();

    boolean isMocking();

    boolean isPersistentMocking();

    void putConfigMockData(String str);

    void putPersistentTimeTravelSec(long j);

    void setMock(boolean z, String str, boolean z2, boolean z3, long j, String str2);
}
