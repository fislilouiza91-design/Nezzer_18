package e30;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    Map<String, ?> a();

    void b(int i12, String str);

    void c(long j12, boolean z12, boolean z13);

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

    void putPersistentTimeTravelSec(long j12);

    void setMock(boolean z12, String str, boolean z13, boolean z14, long j12, String str2);
}
