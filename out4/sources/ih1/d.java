package ih1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookException;
import com.facebook.internal.p0;
import com.facebook.internal.q0;
import com.facebook.p;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    @NotNull
    public static final C0091d a = new C0091d();

    @NotNull
    public static final c b = new c();

    @NotNull
    public static final b c;

    public static final class a extends c {
        @Override // ih1.d.c
        public final void a(@NotNull ShareLinkContent shareLinkContent) {
            p0 p0Var = p0.a;
            if (!p0.A(shareLinkContent.getQuote())) {
                throw new FacebookException("Cannot share link content with quote using the share api");
            }
        }

        @Override // ih1.d.c
        public final void c(@NotNull ShareMediaContent shareMediaContent) {
            throw new FacebookException("Cannot share ShareMediaContent using the share api");
        }

        @Override // ih1.d.c
        public final void d(@NotNull SharePhoto sharePhoto) {
            i.f(sharePhoto, "photo");
            C0091d c0091d = d.a;
            Bitmap bitmap = sharePhoto.getBitmap();
            Uri imageUrl = sharePhoto.getImageUrl();
            if (bitmap == null && imageUrl == null) {
                throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
            }
            Bitmap bitmap2 = sharePhoto.getBitmap();
            Uri imageUrl2 = sharePhoto.getImageUrl();
            if (bitmap2 == null && p0.B(imageUrl2)) {
                throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
            }
        }

        @Override // ih1.d.c
        public final void g(@NotNull ShareVideoContent shareVideoContent) {
            p0 p0Var = p0.a;
            if (!p0.A(shareVideoContent.getPlaceId())) {
                throw new FacebookException("Cannot share video content with place IDs using the share api");
            }
            List<String> peopleIds = shareVideoContent.getPeopleIds();
            if (peopleIds != null && !peopleIds.isEmpty()) {
                throw new FacebookException("Cannot share video content with people IDs using the share api");
            }
            if (!p0.A(shareVideoContent.getRef())) {
                throw new FacebookException("Cannot share video content with referrer URL using the share api");
            }
        }
    }

    public static final class b extends c {
        @Override // ih1.d.c
        public final void e(@Nullable ShareStoryContent shareStoryContent) {
            d.a(shareStoryContent, this);
        }
    }

    public static class c {
        public static void f(@Nullable ShareVideo shareVideo) {
            C0091d c0091d = d.a;
            if (shareVideo == null) {
                throw new FacebookException("Cannot share a null ShareVideo");
            }
            Uri localUrl = shareVideo.getLocalUrl();
            if (localUrl == null) {
                throw new FacebookException("ShareVideo does not have a LocalUrl specified");
            }
            p0 p0Var = p0.a;
            if (!"content".equalsIgnoreCase(localUrl.getScheme()) && !MonitorCacheEvent.CACHE_FILE.equalsIgnoreCase(localUrl.getScheme())) {
                throw new FacebookException("ShareVideo must reference a video that is on the device");
            }
        }

        public void a(@NotNull ShareLinkContent shareLinkContent) {
            C0091d c0091d = d.a;
            Uri contentUrl = shareLinkContent.getContentUrl();
            if (contentUrl != null && !p0.B(contentUrl)) {
                throw new FacebookException("Content Url must be an http:// or https:// url");
            }
        }

        public final void b(@NotNull ShareMedia<?, ?> shareMedia) {
            i.f(shareMedia, "medium");
            C0091d c0091d = d.a;
            if (shareMedia instanceof SharePhoto) {
                d((SharePhoto) shareMedia);
            } else {
                if (!(shareMedia instanceof ShareVideo)) {
                    throw new FacebookException(String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{shareMedia.getClass().getSimpleName()}, 1)));
                }
                f((ShareVideo) shareMedia);
            }
        }

        public void c(@NotNull ShareMediaContent shareMediaContent) {
            C0091d c0091d = d.a;
            List<ShareMedia<?, ?>> media = shareMediaContent.getMedia();
            if (media == null || media.isEmpty()) {
                throw new FacebookException("Must specify at least one medium in ShareMediaContent.");
            }
            if (media.size() > 6) {
                throw new FacebookException(String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1)));
            }
            Iterator<ShareMedia<?, ?>> it = media.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
        }

        public void d(@NotNull SharePhoto sharePhoto) {
            i.f(sharePhoto, "photo");
            C0091d c0091d = d.a;
            Bitmap bitmap = sharePhoto.getBitmap();
            Uri imageUrl = sharePhoto.getImageUrl();
            if (bitmap == null && imageUrl == null) {
                throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
            }
            Bitmap bitmap2 = sharePhoto.getBitmap();
            Uri imageUrl2 = sharePhoto.getImageUrl();
            if (bitmap2 == null && p0.B(imageUrl2)) {
                throw new FacebookException("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
            }
            if (sharePhoto.getBitmap() == null) {
                p0 p0Var = p0.a;
                if (p0.B(sharePhoto.getImageUrl())) {
                    return;
                }
            }
            int i = q0.a;
            Context contextA = p.a();
            String strB = p.b();
            PackageManager packageManager = contextA.getPackageManager();
            if (packageManager != null) {
                String strL = i.l(strB, "com.facebook.app.FacebookContentProvider");
                if (packageManager.resolveContentProvider(strL, 0) == null) {
                    throw new IllegalStateException(String.format("A ContentProvider for this app was not set up in the AndroidManifest.xml, please add %s as a provider to your AndroidManifest.xml file. See https://developers.facebook.com/docs/sharing/android for more info.", Arrays.copyOf(new Object[]{strL}, 1)).toString());
                }
            }
        }

        public void e(@Nullable ShareStoryContent shareStoryContent) {
            d.a(shareStoryContent, this);
        }

        public void g(@NotNull ShareVideoContent shareVideoContent) {
            C0091d c0091d = d.a;
            f(shareVideoContent.getVideo());
            SharePhoto previewPhoto = shareVideoContent.getPreviewPhoto();
            if (previewPhoto != null) {
                d(previewPhoto);
            }
        }
    }

    /* JADX INFO: renamed from: ih1.d$d, reason: collision with other inner class name */
    public static final class C0091d extends c {
        @Override // ih1.d.c
        public final void c(@NotNull ShareMediaContent shareMediaContent) {
            throw new FacebookException("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // ih1.d.c
        public final void d(@NotNull SharePhoto sharePhoto) {
            i.f(sharePhoto, "photo");
            C0091d c0091d = d.a;
            Bitmap bitmap = sharePhoto.getBitmap();
            Uri imageUrl = sharePhoto.getImageUrl();
            if (bitmap == null && imageUrl == null) {
                throw new FacebookException("SharePhoto does not have a Bitmap or ImageUrl specified");
            }
        }

        @Override // ih1.d.c
        public final void g(@NotNull ShareVideoContent shareVideoContent) {
            throw new FacebookException("Cannot share ShareVideoContent via web sharing dialogs");
        }
    }

    static {
        new a();
        c = new b();
    }

    public static final void a(ShareStoryContent shareStoryContent, c cVar) {
        if (shareStoryContent.getBackgroundAsset() == null && shareStoryContent.getStickerAsset() == null) {
            throw new FacebookException("Must pass the Facebook app a background asset, a sticker asset, or both");
        }
        if (shareStoryContent.getBackgroundAsset() != null) {
            cVar.b(shareStoryContent.getBackgroundAsset());
        }
        if (shareStoryContent.getStickerAsset() != null) {
            cVar.d(shareStoryContent.getStickerAsset());
        }
    }

    public static void b(ShareContent shareContent, c cVar) throws FacebookException {
        if (shareContent instanceof ShareLinkContent) {
            cVar.a((ShareLinkContent) shareContent);
            return;
        }
        if (shareContent instanceof SharePhotoContent) {
            cVar.getClass();
            List<SharePhoto> photos = ((SharePhotoContent) shareContent).getPhotos();
            if (photos == null || photos.isEmpty()) {
                throw new FacebookException("Must specify at least one Photo in SharePhotoContent.");
            }
            if (photos.size() > 6) {
                throw new FacebookException(String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1)));
            }
            Iterator<SharePhoto> it = photos.iterator();
            while (it.hasNext()) {
                cVar.d(it.next());
            }
            return;
        }
        if (shareContent instanceof ShareVideoContent) {
            cVar.g((ShareVideoContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareMediaContent) {
            cVar.c((ShareMediaContent) shareContent);
            return;
        }
        if (shareContent instanceof ShareCameraEffectContent) {
            cVar.getClass();
            if (p0.A(((ShareCameraEffectContent) shareContent).getEffectId())) {
                throw new FacebookException("Must specify a non-empty effectId");
            }
        } else if (shareContent instanceof ShareStoryContent) {
            cVar.e((ShareStoryContent) shareContent);
        }
    }
}
