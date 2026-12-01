package com.facebook.result.widget;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.result.DefaultAudience;
import com.facebook.result.DeviceLoginManager;
import com.facebook.result.LoginBehavior;
import com.facebook.result.m;
import kotlin.Metadata;
import kotlin.e;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0018B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u00060\u0014R\u00020\u00018TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/facebook/login/widget/DeviceLoginButton;", "Lcom/facebook/login/widget/LoginButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "z", "Landroid/net/Uri;", "getDeviceRedirectUri", "()Landroid/net/Uri;", "setDeviceRedirectUri", "(Landroid/net/Uri;)V", "deviceRedirectUri", "Lcom/facebook/login/widget/LoginButton$c;", "getNewLoginClickListener", "()Lcom/facebook/login/widget/LoginButton$c;", "newLoginClickListener", "a", "facebook-login_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DeviceLoginButton extends LoginButton {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Uri deviceRedirectUri;

    public final class a extends LoginButton.c {
        public a() {
            super();
        }

        @Override // com.facebook.login.widget.LoginButton.c
        @NotNull
        public final m a() {
            e<DeviceLoginManager> eVar;
            DeviceLoginButton deviceLoginButton = DeviceLoginButton.this;
            if (dh1.a.b(this)) {
                return null;
            }
            try {
                DeviceLoginManager.l.getClass();
                if (dh1.a.b(DeviceLoginManager.class)) {
                    eVar = null;
                } else {
                    try {
                        eVar = DeviceLoginManager.m;
                    } catch (Throwable th) {
                        dh1.a.a(DeviceLoginManager.class, th);
                        eVar = null;
                    }
                }
                DeviceLoginManager deviceLoginManager = (DeviceLoginManager) eVar.getValue();
                DefaultAudience defaultAudience = deviceLoginButton.getDefaultAudience();
                deviceLoginManager.getClass();
                i.f(defaultAudience, "defaultAudience");
                deviceLoginManager.b = defaultAudience;
                LoginBehavior loginBehavior = LoginBehavior.DEVICE_AUTH;
                i.f(loginBehavior, "loginBehavior");
                deviceLoginManager.a = loginBehavior;
                deviceLoginButton.getDeviceRedirectUri();
                dh1.a.b(deviceLoginManager);
                return deviceLoginManager;
            } catch (Throwable th2) {
                dh1.a.a(this, th2);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceLoginButton(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        i.f(attributeSet, "attrs");
    }

    @Nullable
    public final Uri getDeviceRedirectUri() {
        return this.deviceRedirectUri;
    }

    @Override // com.facebook.result.widget.LoginButton
    @NotNull
    public LoginButton.c getNewLoginClickListener() {
        return new a();
    }

    public final void setDeviceRedirectUri(@Nullable Uri uri) {
        this.deviceRedirectUri = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceLoginButton(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        i.f(attributeSet, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceLoginButton(@NotNull Context context) {
        super(context);
        i.f(context, "context");
    }
}
