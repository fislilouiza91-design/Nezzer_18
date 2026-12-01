package lf1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements ef1.g<Uri, Drawable> {
    public static final ef1.e<Resources.Theme> b = new ef1.e<>("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, ef1.e.e);
    public final Context a;

    public k(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // ef1.g
    public final boolean a(@NonNull Uri uri, @NonNull ef1.f fVar) throws IOException {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    @Override // ef1.g
    @Nullable
    public final /* bridge */ /* synthetic */ s<Drawable> b(@NonNull Uri uri, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        return c(uri, fVar);
    }

    @Nullable
    public final s c(@NonNull Uri uri, @NonNull ef1.f fVar) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
        Context context = this.a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException(androidx.appcompat.widget.k.a(uri, "Failed to obtain context or unrecognized Uri format for: "), e);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException(androidx.appcompat.widget.k.a(uri, "Failed to find resource id for: "));
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException(androidx.appcompat.widget.k.a(uri, "Unrecognized Uri format: "));
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException(androidx.appcompat.widget.k.a(uri, "Unrecognized Uri format: "), e2);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) fVar.b(b) : null;
        Drawable drawableA = theme == null ? g.a(context, contextCreatePackageContext, identifier, null) : g.a(context, context, identifier, theme);
        if (drawableA != null) {
            return new j(drawableA);
        }
        return null;
    }
}
