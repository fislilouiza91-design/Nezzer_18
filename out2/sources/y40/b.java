package y40;

import android.media.MediaMetadataRetriever;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.media.compress.CompressLevel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.windvane.plugin.AEWVVideo;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final b a = new b();
    public static int b = 1080;

    public static final class a implements zg0.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onConfigUpdate(@Nullable String str) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-880434468")) {
                iSurgeon.surgeon$dispatch("-880434468", new Object[]{this, str});
                return;
            }
            if (str == null || str.length() == 0) {
                return;
            }
            b bVar = b.a;
            try {
                obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(str)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                obj = 1080;
            }
            b.b = ((Number) obj).intValue();
        }
    }

    /* JADX INFO: renamed from: y40.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0232b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CompressLevel.values().length];
            iArr[CompressLevel.LOW.ordinal()] = 1;
            iArr[CompressLevel.MEDIUM.ordinal()] = 2;
            iArr[CompressLevel.HIGH.ordinal()] = 3;
            iArr[CompressLevel.AUTO.ordinal()] = 4;
            a = iArr;
        }
    }

    static {
        zg0.a.a(InitSecurityBridge.ORANGE_APP_CONFIG_GROUP, "video_upload_max_size", new a());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static void a(String str, AEWVVideo.b bVar, CompressLevel compressLevel, File file) throws Exception {
        int[] iArr;
        b bVar2 = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886092404")) {
            iSurgeon.surgeon$dispatch("-1886092404", new Object[]{str, bVar, bVar2, compressLevel, file});
            return;
        }
        i.f(str, "$filePath");
        i.f(compressLevel, "$level");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
        Integer numValueOf = strExtractMetadata == null ? null : Integer.valueOf(Integer.parseInt(strExtractMetadata));
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        Integer numValueOf2 = strExtractMetadata2 == null ? null : Integer.valueOf(Integer.parseInt(strExtractMetadata2));
        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(20);
        Integer numValueOf3 = strExtractMetadata3 != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata3)) : null;
        mediaMetadataRetriever.release();
        if (numValueOf == null || numValueOf2 == null || numValueOf3 == null) {
            bVar.b(SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_DATA_FILE);
            return;
        }
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        int iIntValue3 = numValueOf3.intValue();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1071281775")) {
            iArr = (int[]) iSurgeon2.surgeon$dispatch("-1071281775", new Object[]{bVar2, numValueOf, numValueOf2, numValueOf3, compressLevel});
        } else {
            int i = C0232b.a[compressLevel.ordinal()];
            if (i == 1) {
                iIntValue3 = (iIntValue3 * 3) / 4;
            } else if (i == 2) {
                iIntValue3 /= 2;
            } else if (i == 3) {
                iIntValue3 /= 3;
            } else if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = b;
            if (iIntValue > i2 || iIntValue2 > i2) {
                if (iIntValue > iIntValue2) {
                    iIntValue2 = (iIntValue2 * i2) / iIntValue;
                    iIntValue = i2;
                } else {
                    iIntValue = (iIntValue * i2) / iIntValue2;
                    iIntValue2 = i2;
                }
            }
            iArr = new int[]{iIntValue, iIntValue2, iIntValue3};
        }
        String str2 = file.getAbsolutePath() + ((Object) File.separator) + System.currentTimeMillis() + ".mp4";
        z40.d.c(com.aidc.immortal.a.a).c(str).f(str2).a(compressLevel == CompressLevel.AUTO).e(iArr[0]).d(iArr[1]).b(iArr[2]).h(new c(bVar, str2)).g();
    }

    @JvmStatic
    public static final void b(@NotNull final String str, @NotNull final CompressLevel compressLevel, @NotNull final AEWVVideo.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935646005")) {
            iSurgeon.surgeon$dispatch("1935646005", new Object[]{str, compressLevel, bVar});
            return;
        }
        i.f(str, "filePath");
        i.f(compressLevel, "level");
        try {
            if (new File(str).exists()) {
                final File file = new File(com.aidc.immortal.a.a.getExternalCacheDir(), "compressVideos");
                if (!file.exists() && !file.mkdirs()) {
                    bVar.b(SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH);
                } else if (i.a(Looper.getMainLooper(), Looper.myLooper())) {
                    t3.b.f(1, new Runnable() { // from class: y40.a
                        {
                            b bVar2 = b.a;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws Exception {
                            b bVar2 = b.a;
                            File file2 = file;
                            b.a(str, bVar, compressLevel, file2);
                        }
                    });
                }
            } else {
                bVar.b(1001);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
