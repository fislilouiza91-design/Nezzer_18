package ih1;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.p0;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareVideoContent;
import com.huawei.hms.api.FailedBinderCallBack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    @JvmStatic
    @Nullable
    public static final Bundle a(@NotNull UUID uuid, @NotNull ShareContent shareContent) {
        i.f(uuid, FailedBinderCallBack.CALLER_ID);
        if (shareContent instanceof ShareLinkContent) {
            return b((ShareLinkContent) shareContent);
        }
        if (!(shareContent instanceof SharePhotoContent)) {
            boolean z = shareContent instanceof ShareVideoContent;
            return null;
        }
        SharePhotoContent sharePhotoContent = (SharePhotoContent) shareContent;
        EmptyList emptyListA = h.a(sharePhotoContent, uuid);
        if (emptyListA == null) {
            emptyListA = EmptyList.INSTANCE;
        }
        Bundle bundleB = b(sharePhotoContent);
        bundleB.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList<>((Collection) emptyListA));
        return bundleB;
    }

    public static Bundle b(ShareContent shareContent) {
        Bundle bundle = new Bundle();
        p0 p0Var = p0.a;
        Uri contentUrl = shareContent.getContentUrl();
        if (contentUrl != null) {
            p0.H(bundle, "com.facebook.platform.extra.LINK", contentUrl.toString());
        }
        p0.H(bundle, "com.facebook.platform.extra.PLACE", shareContent.getPlaceId());
        p0.H(bundle, "com.facebook.platform.extra.REF", shareContent.getRef());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", false);
        List<String> peopleIds = shareContent.getPeopleIds();
        if (peopleIds != null && !peopleIds.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(peopleIds));
        }
        return bundle;
    }
}
