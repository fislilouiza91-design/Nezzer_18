package com.facebook.result.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.p;
import com.aliexpress.app.d;
import com.facebook.AccessToken;
import com.facebook.LoggingBehavior;
import com.facebook.Profile;
import com.facebook.f;
import com.facebook.internal.d0;
import com.facebook.internal.v;
import com.facebook.internal.w;
import com.facebook.x;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import dh1.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 G2\u00020\u0001:\u0002HIB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001dH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b&\u0010\u0010R.\u0010/\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00102\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u0010<\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010F\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u00103\"\u0004\bE\u00105¨\u0006J"}, d2 = {"Lcom/facebook/login/widget/ProfilePictureView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "inputBitmap", "Lkotlin/l;", "setDefaultProfilePicture", "(Landroid/graphics/Bitmap;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "changed", "left", ProtocolConst.VAL_CORNER_TYPE_TOP, "right", ProtocolConst.VAL_CORNER_TYPE_BOTTOM, "onLayout", "(ZIIII)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onDetachedFromWindow", "()V", "imageBitmap", "setImageBitmap", "", "value", "g", "Ljava/lang/String;", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "profileId", "h", "Z", "isCropped", "()Z", "setCropped", "(Z)V", "i", "I", "getPresetSize", "()I", "setPresetSize", "(I)V", "presetSize", "Lcom/facebook/login/widget/ProfilePictureView$b;", "onErrorListener", "Lcom/facebook/login/widget/ProfilePictureView$b;", "getOnErrorListener", "()Lcom/facebook/login/widget/ProfilePictureView$b;", "setOnErrorListener", "(Lcom/facebook/login/widget/ProfilePictureView$b;)V", "getShouldUpdateOnProfileChange", "setShouldUpdateOnProfileChange", "shouldUpdateOnProfileChange", "Companion", "a", "b", "facebook-login_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ProfilePictureView extends FrameLayout {
    public static final int CUSTOM = -1;
    public static final int LARGE = -4;
    public static final int NORMAL = -3;
    public static final int SMALL = -2;

    @NotNull
    public final ImageView a;
    public int b;
    public int c;

    @Nullable
    public w d;

    @Nullable
    public Bitmap e;

    @Nullable
    public c f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public String profileId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isCropped;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int presetSize;

    public interface b {
    }

    public static final class c extends x {
        public c() {
        }

        @Override // com.facebook.x
        public final void a(@Nullable Profile profile) {
            String id = profile == null ? null : profile.getId();
            ProfilePictureView profilePictureView = ProfilePictureView.this;
            profilePictureView.setProfileId(id);
            profilePictureView.e(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.a = new ImageView(getContext());
        this.isCropped = true;
        this.presetSize = -1;
        c();
    }

    public static void a(ProfilePictureView profilePictureView, com.facebook.internal.x xVar) {
        i.f(profilePictureView, "this$0");
        if (a.b(profilePictureView)) {
            return;
        }
        try {
            if (i.a(xVar.a, profilePictureView.d)) {
                profilePictureView.d = null;
                Bitmap bitmap = xVar.d;
                Exception exc = xVar.b;
                if (exc != null) {
                    d0.a aVar = d0.d;
                    d0.a.c(LoggingBehavior.REQUESTS, "ProfilePictureView", exc.toString());
                } else {
                    if (bitmap == null) {
                        return;
                    }
                    profilePictureView.setImageBitmap(bitmap);
                    if (xVar.c) {
                        profilePictureView.f(false);
                    }
                }
            }
        } catch (Throwable th) {
            a.a(profilePictureView, th);
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "ProfilePictureView";
    }

    private final void setImageBitmap(Bitmap imageBitmap) {
        if (a.b(this) || imageBitmap == null) {
            return;
        }
        try {
            this.a.setImageBitmap(imageBitmap);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001c, code lost:
    
        if (r0 != (-1)) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(boolean r5) {
        /*
            r4 = this;
            boolean r0 = dh1.a.b(r4)
            r1 = 0
            if (r0 == 0) goto L8
            goto L1e
        L8:
            int r0 = r4.presetSize     // Catch: java.lang.Throwable -> L2f
            r2 = -1
            if (r0 != r2) goto L10
            if (r5 != 0) goto L10
            goto L1e
        L10:
            r5 = -4
            if (r0 == r5) goto L23
            r5 = -3
            r3 = 2131165468(0x7f07011c, float:1.7945154E38)
            if (r0 == r5) goto L26
            r5 = -2
            if (r0 == r5) goto L1f
            if (r0 == r2) goto L26
        L1e:
            return r1
        L1f:
            r3 = 2131165469(0x7f07011d, float:1.7945156E38)
            goto L26
        L23:
            r3 = 2131165467(0x7f07011b, float:1.7945152E38)
        L26:
            android.content.res.Resources r5 = r4.getResources()     // Catch: java.lang.Throwable -> L2f
            int r5 = r5.getDimensionPixelSize(r3)     // Catch: java.lang.Throwable -> L2f
            return r5
        L2f:
            r5 = move-exception
            dh1.a.a(r4, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.result.widget.ProfilePictureView.b(boolean):int");
    }

    public final void c() {
        ImageView imageView = this.a;
        if (a.b(this)) {
            return;
        }
        try {
            removeAllViews();
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            addView(imageView);
            this.f = new c();
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void d(AttributeSet attributeSet) {
        if (a.b(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.f4);
            i.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttributes(attrs, R.styleable.com_facebook_profile_picture_view)");
            setPresetSize(typedArrayObtainStyledAttributes.getInt(1, -1));
            setCropped(typedArrayObtainStyledAttributes.getBoolean(0, true));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void e(boolean z) {
        if (a.b(this)) {
            return;
        }
        try {
            boolean zH = h();
            String str = this.profileId;
            if (str != null && str.length() != 0) {
                if (!(this.c == 0 && this.b == 0)) {
                    if (!zH && !z) {
                        return;
                    }
                    f(true);
                    return;
                }
            }
            g();
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:5:0x0009, B:8:0x0016, B:11:0x001d, B:17:0x0028, B:19:0x0037, B:21:0x0041, B:23:0x0047, B:28:0x0052, B:30:0x0065, B:34:0x0083, B:33:0x0080, B:29:0x005b), top: B:38:0x0009 }] */
    public final void f(boolean z) {
        Uri uriA;
        AccessToken accessTokenD;
        String token;
        if (a.b(this)) {
            return;
        }
        try {
            AccessToken.INSTANCE.getClass();
            String str = "";
            if (AccessToken.Companion.f() && (accessTokenD = AccessToken.Companion.d()) != null && (token = accessTokenD.getToken()) != null) {
                str = token;
            }
            Profile.INSTANCE.getClass();
            Profile profile = com.facebook.w.d.a().c;
            if (profile == null) {
                uriA = w.b.a(this.c, this.b, this.profileId, str);
            } else {
                AccessToken accessToken = f.f.a().c;
                if ((accessToken == null || accessToken.isExpired() || !accessToken.isInstagramToken()) ? false : true) {
                    uriA = profile.getProfilePictureUri(this.c, this.b);
                } else {
                    uriA = w.b.a(this.c, this.b, this.profileId, str);
                }
            }
            i.e(getContext(), "context");
            i.f(uriA, "imageUri");
            w wVar = new w(uriA, new com.aliexpress.android.aehome.page.repo.w(this), z, this);
            w wVar2 = this.d;
            if (wVar2 != null) {
                v.c(wVar2);
            }
            this.d = wVar;
            v.d(wVar);
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void g() {
        if (a.b(this)) {
            return;
        }
        try {
            w wVar = this.d;
            if (wVar != null) {
                v.c(wVar);
            }
            Bitmap bitmap = this.e;
            if (bitmap == null) {
                setImageBitmap(BitmapFactory.decodeResource(getResources(), this.isCropped ? 2131231590 : 2131231589));
            } else {
                h();
                setImageBitmap(Bitmap.createScaledBitmap(bitmap, this.c, this.b, false));
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Nullable
    public final b getOnErrorListener() {
        return null;
    }

    public final int getPresetSize() {
        return this.presetSize;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    public final boolean getShouldUpdateOnProfileChange() {
        c cVar = this.f;
        if (cVar == null) {
            return false;
        }
        return cVar.c;
    }

    public final boolean h() {
        if (a.b(this)) {
            return false;
        }
        try {
            int height = getHeight();
            int width = getWidth();
            boolean z = true;
            if (width >= 1 && height >= 1) {
                int iB = b(false);
                if (iB != 0) {
                    height = iB;
                    width = height;
                }
                if (width <= height) {
                    height = this.isCropped ? width : 0;
                } else {
                    width = this.isCropped ? height : 0;
                }
                if (width == this.c && height == this.b) {
                    z = false;
                }
                this.c = width;
                this.b = height;
                return z;
            }
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: isCropped, reason: from getter */
    public final boolean getIsCropped() {
        return this.isCropped;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        e(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        boolean z;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
        boolean z2 = true;
        if (View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824 || layoutParams.height != -2) {
            z = false;
        } else {
            size = b(true);
            heightMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            z = true;
        }
        if (View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 || layoutParams.width != -2) {
            z2 = z;
        } else {
            size2 = b(true);
            widthMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
        }
        if (!z2) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(size2, size);
            measureChildren(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@NotNull Parcelable state) {
        i.f(state, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        if (!state.getClass().equals(Bundle.class)) {
            super.onRestoreInstanceState(state);
            return;
        }
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable("ProfilePictureView_superState"));
        setProfileId(bundle.getString("ProfilePictureView_profileId"));
        setPresetSize(bundle.getInt("ProfilePictureView_presetSize"));
        setCropped(bundle.getBoolean("ProfilePictureView_isCropped"));
        this.c = bundle.getInt("ProfilePictureView_width");
        this.b = bundle.getInt("ProfilePictureView_height");
        e(true);
    }

    @Override // android.view.View
    @NotNull
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("ProfilePictureView_superState", parcelableOnSaveInstanceState);
        bundle.putString("ProfilePictureView_profileId", this.profileId);
        bundle.putInt("ProfilePictureView_presetSize", this.presetSize);
        bundle.putBoolean("ProfilePictureView_isCropped", this.isCropped);
        bundle.putInt("ProfilePictureView_width", this.c);
        bundle.putInt("ProfilePictureView_height", this.b);
        bundle.putBoolean("ProfilePictureView_refresh", this.d != null);
        return bundle;
    }

    public final void setCropped(boolean z) {
        this.isCropped = z;
        e(false);
    }

    public final void setDefaultProfilePicture(@Nullable Bitmap inputBitmap) {
        this.e = inputBitmap;
    }

    public final void setOnErrorListener(@Nullable b bVar) {
    }

    public final void setPresetSize(int i) {
        if (i != -4 && i != -3 && i != -2 && i != -1) {
            throw new IllegalArgumentException("Must use a predefined preset size");
        }
        this.presetSize = i;
        requestLayout();
    }

    public final void setProfileId(@Nullable String str) {
        String str2 = this.profileId;
        boolean z = true;
        if (str2 == null || str2.length() == 0 || !t.m(this.profileId, str, true)) {
            g();
        } else {
            z = false;
        }
        this.profileId = str;
        e(z);
    }

    public final void setShouldUpdateOnProfileChange(boolean z) {
        if (z) {
            c cVar = this.f;
            if (cVar == null || cVar.c) {
                return;
            }
            cVar.b.c(cVar.a, p.a("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED"));
            cVar.c = true;
            return;
        }
        c cVar2 = this.f;
        if (cVar2 != null && cVar2.c) {
            cVar2.b.e(cVar2.a);
            cVar2.c = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        i.f(attributeSet, "attrs");
        this.a = new ImageView(getContext());
        this.isCropped = true;
        this.presetSize = -1;
        c();
        d(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePictureView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        i.f(attributeSet, "attrs");
        this.a = new ImageView(getContext());
        this.isCropped = true;
        this.presetSize = -1;
        c();
        d(attributeSet);
    }
}
