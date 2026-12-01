package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Executor f3230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ProfileInstaller.c f3231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final byte[] f3232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final File f3233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final String f3234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3235f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public e[] f3236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public byte[] f3237h;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public d(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull ProfileInstaller.c cVar, @NonNull String str, @NonNull File file) {
        this.f3230a = executor;
        this.f3231b = cVar;
        this.f3234e = str;
        this.f3233d = file;
        int i10 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i10 >= 24 && i10 <= 33) {
            switch (i10) {
                case 24:
                case 25:
                    bArr = l.f3259e;
                    break;
                case 26:
                    bArr = l.f3258d;
                    break;
                case 27:
                    bArr = l.f3257c;
                    break;
                case 28:
                case 29:
                case v0.b.HIGH_LIMITED_APP_NUM /* 30 */:
                    bArr = l.f3256b;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = l.f3255a;
                    break;
            }
        }
        this.f3232c = bArr;
    }

    @Nullable
    public final FileInputStream a(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    public final void b(@Nullable Serializable serializable, final int i10) {
        final Serializable serializable2 = serializable;
        this.f3230a.execute(new Runnable(i10, serializable2) { // from class: androidx.profileinstaller.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f3228b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Serializable f3229c;

            {
                this.f3229c = serializable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3227a.f3231b.a(this.f3229c, this.f3228b);
            }
        });
    }
}
