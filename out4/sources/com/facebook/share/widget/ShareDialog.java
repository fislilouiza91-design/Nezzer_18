package com.facebook.share.widget;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.module.share.ui.AEFacebookActivity;
import com.facebook.AccessToken;
import com.facebook.d0;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.i;
import com.facebook.internal.p0;
import com.facebook.p;
import com.facebook.share.internal.CameraEffectFeature;
import com.facebook.share.internal.ShareDialogFeature;
import com.facebook.share.internal.ShareStoryFeature;
import com.facebook.share.model.ShareCameraEffectContent;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareHashtag;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.ShareMediaContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.share.model.ShareStoryContent;
import com.facebook.share.model.ShareVideoContent;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.r;
import ng1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ShareDialog extends i<ShareContent<?, ?>, hh1.a> {
    public static final int h = CallbackManagerImpl.RequestCodeOffset.Share.toRequestCode();
    public final boolean f;

    @NotNull
    public final ArrayList g;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/share/widget/ShareDialog$Mode;", "", "(Ljava/lang/String;I)V", "AUTOMATIC", "NATIVE", "WEB", "FEED", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Mode {
        AUTOMATIC,
        NATIVE,
        WEB,
        FEED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Mode[] valuesCustom() {
            Mode[] modeArrValuesCustom = values();
            return (Mode[]) Arrays.copyOf(modeArrValuesCustom, modeArrValuesCustom.length);
        }
    }

    public final class a extends i<ShareContent<?, ?>, hh1.a>.a {
        public final /* synthetic */ ShareDialog b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ShareDialog shareDialog) {
            super(shareDialog);
            kotlin.jvm.internal.i.f(shareDialog, "this$0");
            this.b = shareDialog;
            Mode mode = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.a
        public final boolean a(ShareLinkContent shareLinkContent) {
            return false;
        }

        @Override // com.facebook.internal.i.a
        public final com.facebook.internal.a b(ShareLinkContent shareLinkContent) {
            ih1.d.b(shareLinkContent, ih1.d.b);
            com.facebook.internal.a aVarB = this.b.b();
            int i = ShareDialog.h;
            com.facebook.internal.e eVarA = b.a(shareLinkContent.getClass());
            if (eVarA == null) {
                return null;
            }
            com.facebook.internal.g.c(aVarB, new com.facebook.share.widget.a(aVarB, shareLinkContent), eVarA);
            return aVarB;
        }
    }

    public static final class b {
        public static com.facebook.internal.e a(Class cls) {
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.SHARE_DIALOG;
            }
            if (SharePhotoContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.PHOTOS;
            }
            if (ShareVideoContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.VIDEO;
            }
            if (ShareMediaContent.class.isAssignableFrom(cls)) {
                return ShareDialogFeature.MULTIMEDIA;
            }
            if (ShareCameraEffectContent.class.isAssignableFrom(cls)) {
                return CameraEffectFeature.SHARE_CAMERA_EFFECT;
            }
            if (ShareStoryContent.class.isAssignableFrom(cls)) {
                return ShareStoryFeature.SHARE_STORY_ASSET;
            }
            return null;
        }
    }

    public final class c extends i<ShareContent<?, ?>, hh1.a>.a {
        public final /* synthetic */ ShareDialog b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ShareDialog shareDialog) {
            super(shareDialog);
            kotlin.jvm.internal.i.f(shareDialog, "this$0");
            this.b = shareDialog;
            Mode mode = Mode.FEED;
        }

        @Override // com.facebook.internal.i.a
        public final boolean a(ShareLinkContent shareLinkContent) {
            return true;
        }

        @Override // com.facebook.internal.i.a
        public final com.facebook.internal.a b(ShareLinkContent shareLinkContent) {
            ShareDialog shareDialog = this.b;
            ShareDialog.a(shareDialog, shareDialog.a, shareLinkContent, Mode.FEED);
            com.facebook.internal.a aVarB = shareDialog.b();
            ih1.d.b(shareLinkContent, ih1.d.a);
            Bundle bundle = new Bundle();
            p0 p0Var = p0.a;
            Uri contentUrl = shareLinkContent.getContentUrl();
            p0.H(bundle, "link", contentUrl == null ? null : contentUrl.toString());
            p0.H(bundle, "quote", shareLinkContent.getQuote());
            ShareHashtag shareHashtag = shareLinkContent.getShareHashtag();
            p0.H(bundle, "hashtag", shareHashtag != null ? shareHashtag.getHashtag() : null);
            com.facebook.internal.g.e(aVarB, "feed", bundle);
            return aVarB;
        }
    }

    public final class d extends i<ShareContent<?, ?>, hh1.a>.a {
        public final /* synthetic */ ShareDialog b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ShareDialog shareDialog) {
            super(shareDialog);
            kotlin.jvm.internal.i.f(shareDialog, "this$0");
            this.b = shareDialog;
            Mode mode = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.a
        public final boolean a(ShareLinkContent shareLinkContent) {
            int i = ShareDialog.h;
            com.facebook.internal.e eVarA = b.a(shareLinkContent.getClass());
            return eVarA != null && com.facebook.internal.g.a(eVarA);
        }

        @Override // com.facebook.internal.i.a
        public final com.facebook.internal.a b(ShareLinkContent shareLinkContent) {
            ShareDialog shareDialog = this.b;
            ShareDialog.a(shareDialog, shareDialog.a, shareLinkContent, Mode.NATIVE);
            ih1.d.b(shareLinkContent, ih1.d.b);
            com.facebook.internal.a aVarB = shareDialog.b();
            int i = ShareDialog.h;
            com.facebook.internal.e eVarA = b.a(shareLinkContent.getClass());
            if (eVarA == null) {
                return null;
            }
            com.facebook.internal.g.c(aVarB, new com.facebook.share.widget.b(aVarB, shareLinkContent), eVarA);
            return aVarB;
        }
    }

    public final class e extends i<ShareContent<?, ?>, hh1.a>.a {
        public final /* synthetic */ ShareDialog b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ShareDialog shareDialog) {
            super(shareDialog);
            kotlin.jvm.internal.i.f(shareDialog, "this$0");
            this.b = shareDialog;
            Mode mode = Mode.NATIVE;
        }

        @Override // com.facebook.internal.i.a
        public final boolean a(ShareLinkContent shareLinkContent) {
            return false;
        }

        @Override // com.facebook.internal.i.a
        public final com.facebook.internal.a b(ShareLinkContent shareLinkContent) {
            ih1.d.C0091d c0091d = ih1.d.a;
            ih1.d.b(shareLinkContent, ih1.d.c);
            com.facebook.internal.a aVarB = this.b.b();
            int i = ShareDialog.h;
            com.facebook.internal.e eVarA = b.a(shareLinkContent.getClass());
            if (eVarA == null) {
                return null;
            }
            com.facebook.internal.g.c(aVarB, new com.facebook.share.widget.c(aVarB, shareLinkContent), eVarA);
            return aVarB;
        }
    }

    public final class f extends i<ShareContent<?, ?>, hh1.a>.a {
        public final /* synthetic */ ShareDialog b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ShareDialog shareDialog) {
            super(shareDialog);
            kotlin.jvm.internal.i.f(shareDialog, "this$0");
            this.b = shareDialog;
            Mode mode = Mode.WEB;
        }

        @Override // com.facebook.internal.i.a
        public final boolean a(ShareLinkContent shareLinkContent) {
            int i = ShareDialog.h;
            Class<?> cls = shareLinkContent.getClass();
            if (ShareLinkContent.class.isAssignableFrom(cls)) {
                return true;
            }
            if (!SharePhotoContent.class.isAssignableFrom(cls)) {
                return false;
            }
            AccessToken.INSTANCE.getClass();
            return AccessToken.Companion.f();
        }

        @Override // com.facebook.internal.i.a
        public final com.facebook.internal.a b(ShareLinkContent shareLinkContent) {
            ShareDialog shareDialog = this.b;
            ShareDialog.a(shareDialog, shareDialog.a, shareLinkContent, Mode.WEB);
            com.facebook.internal.a aVarB = shareDialog.b();
            ih1.d.b(shareLinkContent, ih1.d.a);
            Bundle bundle = new Bundle();
            p0 p0Var = p0.a;
            ShareHashtag shareHashtag = shareLinkContent.getShareHashtag();
            p0.H(bundle, "hashtag", shareHashtag == null ? null : shareHashtag.getHashtag());
            Uri contentUrl = shareLinkContent.getContentUrl();
            if (contentUrl != null) {
                p0.H(bundle, QuickReplyInfo.ACTION_TYPE_HREF, contentUrl.toString());
            }
            p0.H(bundle, "quote", shareLinkContent.getQuote());
            com.facebook.internal.g.e(aVarB, FirebaseAnalytics.Event.SHARE, bundle);
            return aVarB;
        }
    }

    public /* synthetic */ class g {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.valuesCustom().length];
            iArr[Mode.AUTOMATIC.ordinal()] = 1;
            iArr[Mode.WEB.ordinal()] = 2;
            iArr[Mode.NATIVE.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShareDialog(@NotNull AEFacebookActivity aEFacebookActivity) {
        final int i = h;
        super(aEFacebookActivity, i);
        this.f = true;
        this.g = r.c(new i.a[]{new d(this), new c(this), new f(this), new a(this), new e(this)});
        CallbackManagerImpl.b.a(i, new CallbackManagerImpl.a() { // from class: ih1.f
            @Override // com.facebook.internal.CallbackManagerImpl.a
            public final boolean a(int i2, Intent intent) {
                return h.c(i, intent, new g(null));
            }
        });
    }

    public static final void a(ShareDialog shareDialog, Activity activity, ShareContent shareContent, Mode mode) {
        String str;
        if (shareDialog.f) {
            mode = Mode.AUTOMATIC;
        }
        int i = g.a[mode.ordinal()];
        String str2 = "unknown";
        if (i == 1) {
            str = "automatic";
        } else if (i != 2) {
            str = i != 3 ? "unknown" : "native";
        } else {
            str = "web";
        }
        com.facebook.internal.e eVarA = b.a(shareContent.getClass());
        if (eVarA == ShareDialogFeature.SHARE_DIALOG) {
            str2 = CommonConstant.KEY_STATUS;
        } else if (eVarA == ShareDialogFeature.PHOTOS) {
            str2 = "photo";
        } else if (eVarA == ShareDialogFeature.VIDEO) {
            str2 = "video";
        }
        l lVar = new l(activity, p.b());
        Bundle bundleA = androidx.credentials.e.a("fb_share_dialog_show", str, "fb_share_dialog_content_type", str2);
        if (d0.c()) {
            lVar.f(bundleA, "fb_share_dialog_show");
        }
    }

    @NotNull
    public final com.facebook.internal.a b() {
        return new com.facebook.internal.a(this.c);
    }
}
