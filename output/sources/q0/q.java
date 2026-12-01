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

    void commitFail(String str, int i12, String str2, String str3);

    void commitPackageQueueInfo(String str, long j12, long j13);

    void commitPackageUpdateStartInfo(long j12, long j13);

    void commitPackageVisitError(String str, String str2, String str3);

    void commitPackageVisitInfo(String str, String str2, long j12, long j13, long j14, long j15, long j16);

    void commitPackageVisitSuccess(String str, long j12);

    void commitPackageWarning(String str, String str2);

    void commitZCacheDiurnalOverview(String str);

    void commitZCacheDownLoadTime(String str, long j12, long j13, long j14, String str2, boolean z12);

    void onStartCleanAppCache(long j12, int i12, int i13, int i14, float f12, int i15, int i16, float f13, int i17);

    void packageApp(u0.a aVar, String str, String str2, String str3, boolean z12, long j12, long j13, int i12, String str4, boolean z13, long j14);

    void uploadBackgroundTime(long j12);

    void uploadDiffTimeTime(long j12);

    void uploadStartAppTime(long j12);
}
