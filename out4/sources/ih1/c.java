package ih1;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.e0;
import com.facebook.internal.p0;
import com.facebook.share.model.CameraEffectTextures;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.huawei.hms.api.FailedBinderCallBack;
import com.taobao.android.tcrash.config.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:90:0x01d0  */
    @JvmStatic
    @Nullable
    public static final Bundle a(@NotNull UUID uuid, @NotNull ShareContent shareContent) {
        Uri localUrl;
        Bitmap bitmap;
        Bundle bundle;
        Uri imageUrl;
        Bitmap bitmap2;
        Uri localUrl2;
        Bitmap bitmap3;
        Bundle bundle2;
        i.f(uuid, FailedBinderCallBack.CALLER_ID);
        if (shareContent instanceof ShareLinkContent) {
            ShareLinkContent shareLinkContent = (ShareLinkContent) shareContent;
            Bundle bundleB = b(shareLinkContent);
            p0 p0Var = p0.a;
            p0.H(bundleB, "QUOTE", shareLinkContent.getQuote());
            Uri contentUrl = shareLinkContent.getContentUrl();
            if (contentUrl != null) {
                p0.H(bundleB, "MESSENGER_LINK", contentUrl.toString());
            }
            Uri contentUrl2 = shareLinkContent.getContentUrl();
            if (contentUrl2 != null) {
                p0.H(bundleB, "TARGET_DISPLAY", contentUrl2.toString());
            }
            return bundleB;
        }
        if (shareContent instanceof SharePhotoContent) {
            SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
            EmptyList emptyListA = h.a(sharePhotoContent, uuid);
            if (emptyListA == null) {
                emptyListA = EmptyList.INSTANCE;
            }
            Bundle bundleB2 = b(sharePhotoContent);
            bundleB2.putStringArrayList("PHOTOS", new ArrayList<>((Collection) emptyListA));
            return bundleB2;
        }
        EmptyList bundle3 = null;
        if (shareContent instanceof ShareVideoContent) {
            ShareVideoContent shareVideoContent = (ShareVideoContent) shareContent;
            ShareVideo video = shareVideoContent.getVideo();
            Uri localUrl3 = video == null ? null : video.getLocalUrl();
            if (localUrl3 != null) {
                e0.a aVarC = e0.c(uuid, localUrl3);
                e0.a(q.b(aVarC));
                bundle3 = aVarC.d;
            }
            Bundle bundleB3 = b(shareVideoContent);
            p0 p0Var2 = p0.a;
            p0.H(bundleB3, "TITLE", shareVideoContent.getContentTitle());
            p0.H(bundleB3, "DESCRIPTION", shareVideoContent.getContentDescription());
            p0.H(bundleB3, "VIDEO", bundle3);
            return bundleB3;
        }
        if (shareContent instanceof ShareMediaContent) {
            ShareMediaContent shareMediaContent = (ShareMediaContent) shareContent;
            List<ShareMedia<?, ?>> media = shareMediaContent.getMedia();
            if (media != null) {
                ArrayList arrayList = new ArrayList();
                EmptyList arrayList2 = new ArrayList();
                Iterator<T> it = media.iterator();
                while (it.hasNext()) {
                    ShareMedia shareMedia = (ShareMedia) it.next();
                    if (shareMedia instanceof SharePhoto) {
                        SharePhoto sharePhoto = (SharePhoto) shareMedia;
                        bitmap3 = sharePhoto.getBitmap();
                        localUrl2 = sharePhoto.getImageUrl();
                    } else if (shareMedia instanceof ShareVideo) {
                        localUrl2 = ((ShareVideo) shareMedia).getLocalUrl();
                        bitmap3 = null;
                    } else {
                        localUrl2 = null;
                        bitmap3 = null;
                    }
                    e0.a aVarB = bitmap3 != null ? e0.b(uuid, bitmap3) : localUrl2 != null ? e0.c(uuid, localUrl2) : null;
                    if (aVarB == null) {
                        bundle2 = null;
                    } else {
                        arrayList.add(aVarB);
                        bundle2 = new Bundle();
                        bundle2.putString("type", shareMedia.getMediaType().name());
                        bundle2.putString("uri", aVarB.d);
                    }
                    if (bundle2 != null) {
                        arrayList2.add(bundle2);
                    }
                }
                e0.a(arrayList);
                bundle3 = arrayList2;
            }
            if (bundle3 == null) {
                bundle3 = EmptyList.INSTANCE;
            }
            Bundle bundleB4 = b(shareMediaContent);
            bundleB4.putParcelableArrayList("MEDIA", new ArrayList<>((Collection) bundle3));
            return bundleB4;
        }
        if (shareContent instanceof ShareCameraEffectContent) {
            ShareCameraEffectContent shareCameraEffectContent = (ShareCameraEffectContent) shareContent;
            CameraEffectTextures textures = shareCameraEffectContent.getTextures();
            if (textures != null) {
                EmptyList bundle4 = new Bundle();
                ArrayList arrayList3 = new ArrayList();
                for (String str : textures.keySet()) {
                    Uri textureUri = textures.getTextureUri(str);
                    Bitmap textureBitmap = textures.getTextureBitmap(str);
                    e0.a aVarB2 = textureBitmap != null ? e0.b(uuid, textureBitmap) : textureUri != null ? e0.c(uuid, textureUri) : null;
                    if (aVarB2 != null) {
                        arrayList3.add(aVarB2);
                        bundle4.putString(str, aVarB2.d);
                    }
                }
                e0.a(arrayList3);
                bundle3 = bundle4;
            }
            Bundle bundleB5 = b(shareCameraEffectContent);
            p0 p0Var3 = p0.a;
            p0.H(bundleB5, "effect_id", shareCameraEffectContent.getEffectId());
            if (bundle3 != null) {
                bundleB5.putBundle("effect_textures", bundle3);
            }
            try {
                HashMap<Class<?>, a.d> map = a.a;
                JSONObject jSONObjectA = a.a(shareCameraEffectContent.getArguments());
                if (jSONObjectA != null) {
                    p0.H(bundleB5, "effect_arguments", jSONObjectA.toString());
                }
                return bundleB5;
            } catch (JSONException e) {
                throw new FacebookException(i.l(e.getMessage(), "Unable to create a JSON Object from the provided CameraEffectArguments: "));
            }
        }
        if (!(shareContent instanceof ShareStoryContent)) {
            return null;
        }
        ShareStoryContent shareStoryContent = (ShareStoryContent) shareContent;
        if (shareStoryContent.getBackgroundAsset() == null) {
            bundle = null;
        } else {
            ShareMedia<?, ?> backgroundAsset = shareStoryContent.getBackgroundAsset();
            if (backgroundAsset instanceof SharePhoto) {
                SharePhoto sharePhoto2 = (SharePhoto) backgroundAsset;
                bitmap = sharePhoto2.getBitmap();
                localUrl = sharePhoto2.getImageUrl();
            } else if (backgroundAsset instanceof ShareVideo) {
                localUrl = ((ShareVideo) backgroundAsset).getLocalUrl();
                bitmap = null;
            } else {
                localUrl = null;
                bitmap = null;
            }
            e0.a aVarB3 = bitmap != null ? e0.b(uuid, bitmap) : localUrl != null ? e0.c(uuid, localUrl) : null;
            if (aVarB3 == null) {
                bundle = null;
            } else {
                bundle = new Bundle();
                bundle.putString("type", backgroundAsset.getMediaType().name());
                bundle.putString("uri", aVarB3.d);
                String strB = h.b(aVarB3.c);
                if (strB != null) {
                    p0.H(bundle, "extension", strB);
                }
                e0 e0Var = e0.a;
                e0.a(q.b(aVarB3));
            }
        }
        if (shareStoryContent.getStickerAsset() != null) {
            new ArrayList().add(shareStoryContent.getStickerAsset());
            SharePhoto stickerAsset = shareStoryContent.getStickerAsset();
            if (stickerAsset != null) {
                bitmap2 = stickerAsset.getBitmap();
                imageUrl = stickerAsset.getImageUrl();
            } else {
                imageUrl = null;
                bitmap2 = null;
            }
            e0.a aVarB4 = bitmap2 != null ? e0.b(uuid, bitmap2) : imageUrl != null ? e0.c(uuid, imageUrl) : null;
            if (aVarB4 != null) {
                bundle3 = new Bundle();
                bundle3.putString("uri", aVarB4.d);
                String strB2 = h.b(aVarB4.c);
                if (strB2 != null) {
                    p0.H(bundle3, "extension", strB2);
                }
                e0 e0Var2 = e0.a;
                e0.a(q.b(aVarB4));
            }
        }
        Bundle bundleB6 = b(shareStoryContent);
        if (bundle != null) {
            bundleB6.putParcelable("bg_asset", bundle);
        }
        if (bundle3 != null) {
            bundleB6.putParcelable("interactive_asset_uri", bundle3);
        }
        List<String> backgroundColorList = shareStoryContent.getBackgroundColorList();
        if (backgroundColorList != null && !backgroundColorList.isEmpty()) {
            bundleB6.putStringArrayList("top_background_color_list", new ArrayList<>(backgroundColorList));
        }
        p0 p0Var4 = p0.a;
        p0.H(bundleB6, "content_url", shareStoryContent.getAttributionLink());
        return bundleB6;
    }

    public static Bundle b(ShareContent shareContent) {
        Bundle bundle = new Bundle();
        p0 p0Var = p0.a;
        Uri contentUrl = shareContent.getContentUrl();
        if (contentUrl != null) {
            p0.H(bundle, "LINK", contentUrl.toString());
        }
        p0.H(bundle, "PLACE", shareContent.getPlaceId());
        p0.H(bundle, Constants.PAGE, shareContent.getPageId());
        p0.H(bundle, "REF", shareContent.getRef());
        p0.H(bundle, "REF", shareContent.getRef());
        bundle.putBoolean("DATA_FAILURES_FATAL", false);
        List<String> peopleIds = shareContent.getPeopleIds();
        if (peopleIds != null && !peopleIds.isEmpty()) {
            bundle.putStringArrayList("FRIENDS", new ArrayList<>(peopleIds));
        }
        ShareHashtag shareHashtag = shareContent.getShareHashtag();
        p0.H(bundle, "HASHTAG", shareHashtag == null ? null : shareHashtag.getHashtag());
        return bundle;
    }
}
