package q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface q {
    public static final String CONFIG_CLOSED_FAILED = "23";
    public static final String CREATE_STREAM_FAILED = "11";
    public static final String FORCE_ONLINE_FAILED = "22";
    public static final String FORCE_UPDATE_FAILED = "21";
    public static final String MAPPING_URL_MATCH_FAILED = "14";
    public static final String MAPPING_URL_NULL_FAILED = "13";
    public static final String NOT_INSTALL_FAILED = "20";
    public static final String READ_COMBO_LOCAL_FILE_FAILED = "15";
    public static final String READ_LOCAL_FILE_FAILED = "12";
    public static final String SECURITY_FAILED = "10";
    public static final String UNKNOWN_FAILED = "9";
    public static final String ZIP_CONFIG_EMPTY_FAILED = "26";
    public static final String ZIP_REMOVED_BY_CLEAR = "24";
    public static final String ZIP_REMOVED_BY_CONFIG = "25";

    void commitFail(String str, int i10, String str2, String str3);

    void commitPackageQueueInfo(String str, long j10, long j11);

    void commitPackageUpdateStartInfo(long j10, long j11);

    void commitPackageVisitError(String str, String str2, String str3);

    void commitPackageVisitInfo(String str, String str2, long j10, long j11, long j12, long j13, long j14);

    void commitPackageVisitSuccess(String str, long j10);

    void commitPackageWarning(String str, String str2);

    void commitZCacheDiurnalOverview(String str);

    void commitZCacheDownLoadTime(String str, long j10, long j11, long j12, String str2, boolean z10);

    void onStartCleanAppCache(long j10, int i10, int i11, int i12, float f10, int i13, int i14, float f11, int i15);

    void packageApp(u0.a aVar, String str, String str2, String str3, boolean z10, long j10, long j11, int i10, String str4, boolean z11, long j12);

    void uploadBackgroundTime(long j10);

    void uploadDiffTimeTime(long j10);

    void uploadStartAppTime(long j10);
}
