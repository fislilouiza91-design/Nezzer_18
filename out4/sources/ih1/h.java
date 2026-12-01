package ih1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.g0;
import com.aliexpress.module.share.ui.AEFacebookActivity;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.d0;
import com.facebook.internal.e0;
import com.facebook.internal.p0;
import com.facebook.internal.t0;
import com.facebook.p;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.huawei.hms.api.FailedBinderCallBack;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.analysis.v3.FalcoSpanStatus;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import ng1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    @JvmStatic
    @Nullable
    public static final ArrayList a(@Nullable SharePhotoContent sharePhotoContent, @NotNull UUID uuid) {
        Uri imageUrl;
        Bitmap bitmap;
        i.f(uuid, "appCallId");
        List<SharePhoto> photos = sharePhotoContent.getPhotos();
        if (photos == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SharePhoto sharePhoto : photos) {
            if (g0.b(sharePhoto)) {
                bitmap = sharePhoto.getBitmap();
                imageUrl = sharePhoto.getImageUrl();
            } else {
                imageUrl = null;
                bitmap = null;
            }
            e0.a aVarB = bitmap != null ? e0.b(uuid, bitmap) : imageUrl != null ? e0.c(uuid, imageUrl) : null;
            if (aVarB != null) {
                arrayList.add(aVarB);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((e0.a) it.next()).d);
        }
        e0.a(arrayList);
        return arrayList2;
    }

    @JvmStatic
    @Nullable
    public static final String b(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        i.e(string, "uri.toString()");
        int iG = w.G(string, 0, '.', 6);
        if (iG == -1) {
            return null;
        }
        String strSubstring = string.substring(iG);
        i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:26:0x003c  */
    /* JADX WARN: Code duplicated, block: B:27:0x003d A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:7:0x000d, B:16:0x0020, B:18:0x002a, B:27:0x003d, B:24:0x0036, B:13:0x001a, B:21:0x0032, B:10:0x0016), top: B:118:0x000d, inners: #1, #2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.facebook.FacebookException, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0086 -> B:43:0x0069). Please report as a decompilation issue!!! */
    @JvmStatic
    public static final boolean c(int i, @Nullable Intent intent, @Nullable g gVar) {
        com.facebook.internal.a aVar;
        int i2;
        ?? r6;
        Bundle extras;
        Bundle bundle;
        UUID uuidI = com.facebook.internal.g0.i(intent);
        if (uuidI == null) {
            aVar = null;
        } else {
            com.facebook.internal.a.C0020a c0020a = com.facebook.internal.a.d;
            synchronized (c0020a) {
                try {
                    if (dh1.a.b(com.facebook.internal.a.class)) {
                        aVar = null;
                        if (aVar != null && i.a(aVar.a(), uuidI)) {
                            if (dh1.a.b(aVar)) {
                                i2 = 0;
                                if (i2 != i) {
                                    c0020a.a(null);
                                }
                            } else {
                                try {
                                    i2 = aVar.a;
                                } catch (Throwable th) {
                                    dh1.a.a(aVar, th);
                                    i2 = 0;
                                }
                                if (i2 != i) {
                                    c0020a.a(null);
                                }
                            }
                        }
                        aVar = null;
                    } else {
                        try {
                            aVar = com.facebook.internal.a.e;
                        } catch (Throwable th2) {
                            dh1.a.a(com.facebook.internal.a.class, th2);
                            aVar = null;
                        }
                        if (aVar != null) {
                            if (dh1.a.b(aVar)) {
                                i2 = 0;
                                if (i2 != i) {
                                    c0020a.a(null);
                                }
                            } else {
                                i2 = aVar.a;
                                if (i2 != i) {
                                    c0020a.a(null);
                                }
                            }
                        }
                        aVar = null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        if (aVar == null) {
            return false;
        }
        e0 e0Var = e0.a;
        UUID uuidA = aVar.a();
        i.f(uuidA, FailedBinderCallBack.CALLER_ID);
        File fileF = e0.f(uuidA, false);
        if (fileF != null) {
            kotlin.io.d.a(fileF);
        }
        if (intent != null) {
            Object objJ = com.facebook.internal.g0.class;
            if (dh1.a.b(objJ)) {
                bundle = null;
            } else {
                try {
                    if (com.facebook.internal.g0.o(intent)) {
                        Bundle bundleH = com.facebook.internal.g0.h(intent);
                        bundle = bundleH != null ? bundleH.getBundle("error") : intent.getExtras();
                    } else {
                        bundle = null;
                    }
                } catch (Throwable th4) {
                    dh1.a.a(objJ, th4);
                }
            }
            objJ = com.facebook.internal.g0.j(bundle);
            r6 = objJ;
        } else {
            r6 = 0;
        }
        if (r6 != 0) {
            if (r6 instanceof FacebookOperationCanceledException) {
                d("cancelled", null);
                AEFacebookActivity.a aVar2 = gVar.a;
                if (aVar2 == null) {
                    return true;
                }
                aVar2.onCancel();
                return true;
            }
            d("error", r6.getMessage());
            AEFacebookActivity.a aVar3 = gVar.a;
            if (aVar3 == null) {
                return true;
            }
            aVar3.a((FacebookException) r6);
            return true;
        }
        if (intent == null || dh1.a.b(com.facebook.internal.g0.class)) {
            extras = null;
        } else {
            try {
                int iN = com.facebook.internal.g0.n(intent);
                extras = intent.getExtras();
                if (com.facebook.internal.g0.p(iN) && extras != null) {
                    extras = extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
                }
            } catch (Throwable th5) {
                dh1.a.a(com.facebook.internal.g0.class, th5);
                extras = null;
            }
        }
        if (extras == null) {
            return true;
        }
        String string = extras.containsKey("completionGesture") ? extras.getString("completionGesture") : extras.getString("com.facebook.platform.extra.COMPLETION_GESTURE");
        AEFacebookActivity.a aVar4 = gVar.a;
        if (string != null && !"post".equalsIgnoreCase(string)) {
            if (FalcoSpanStatus.CANCEL.equalsIgnoreCase(string)) {
                d("cancelled", null);
                if (aVar4 == null) {
                    return true;
                }
                aVar4.onCancel();
                return true;
            }
            FacebookException facebookException = new FacebookException("UnknownError");
            d("error", facebookException.getMessage());
            if (aVar4 == null) {
                return true;
            }
            aVar4.a(facebookException);
            return true;
        }
        if (extras.containsKey("postId")) {
            extras.getString("postId");
        } else if (extras.containsKey("com.facebook.platform.extra.POST_ID")) {
            extras.getString("com.facebook.platform.extra.POST_ID");
        } else {
            extras.getString("post_id");
        }
        l lVar = new l(p.a(), (String) null);
        Bundle bundleA = androidx.recyclerview.widget.c.a("fb_share_dialog_outcome", "succeeded");
        if (d0.c()) {
            lVar.f(bundleA, "fb_share_dialog_result");
        }
        if (aVar4 == null) {
            return true;
        }
        aVar4.onSuccess(new hh1.a());
        return true;
    }

    public static void d(String str, String str2) {
        l lVar = new l(p.a(), (String) null);
        Bundle bundleA = androidx.recyclerview.widget.c.a("fb_share_dialog_outcome", str);
        if (str2 != null) {
            bundleA.putString("error_message", str2);
        }
        if (d0.c()) {
            lVar.f(bundleA, "fb_share_dialog_result");
        }
    }

    @JvmStatic
    @NotNull
    public static final GraphRequest e(@Nullable AccessToken accessToken, @NotNull Uri uri, @Nullable t0 t0Var) throws FileNotFoundException {
        String path = uri.getPath();
        p0 p0Var = p0.a;
        if (MonitorCacheEvent.CACHE_FILE.equalsIgnoreCase(uri.getScheme()) && path != null) {
            GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(ParcelFileDescriptor.open(new File(path), IAVFSCache.CACHE_KEY_NO_ENCRYPTION), "image/png");
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(MonitorCacheEvent.CACHE_FILE, parcelableResourceWithMimeType);
            return new GraphRequest(accessToken, "me/staging_resources", bundle, HttpMethod.POST, t0Var, 32);
        }
        if (!"content".equalsIgnoreCase(uri.getScheme())) {
            throw new FacebookException("The image Uri must be either a file:// or content:// Uri");
        }
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType2 = new GraphRequest.ParcelableResourceWithMimeType(uri, "image/png");
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable(MonitorCacheEvent.CACHE_FILE, parcelableResourceWithMimeType2);
        return new GraphRequest(accessToken, "me/staging_resources", bundle2, HttpMethod.POST, t0Var, 32);
    }
}
