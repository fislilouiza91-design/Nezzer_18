package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ContentInfoCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final e f1876a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Flags {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Source {
    }

    @RequiresApi(31)
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ContentInfo.Builder f1877a;

        public a(@NonNull ClipData clipData, int i10) {
            this.f1877a = androidx.core.view.f.a(clipData, i10);
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        public final void a(@Nullable Uri uri) {
            this.f1877a.setLinkUri(uri);
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        public final void b(int i10) {
            this.f1877a.setFlags(i10);
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        @NonNull
        public final ContentInfoCompat build() {
            return new ContentInfoCompat(new d(this.f1877a.build()));
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        public final void setExtras(@Nullable Bundle bundle) {
            this.f1877a.setExtras(bundle);
        }
    }

    public interface b {
        void a(@Nullable Uri uri);

        void b(int i10);

        @NonNull
        ContentInfoCompat build();

        void setExtras(@Nullable Bundle bundle);
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public ClipData f1878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1880c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Uri f1881d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public Bundle f1882e;

        @Override // androidx.core.view.ContentInfoCompat.b
        public final void a(@Nullable Uri uri) {
            this.f1881d = uri;
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        public final void b(int i10) {
            this.f1880c = i10;
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        @NonNull
        public final ContentInfoCompat build() {
            return new ContentInfoCompat(new f(this));
        }

        @Override // androidx.core.view.ContentInfoCompat.b
        public final void setExtras(@Nullable Bundle bundle) {
            this.f1882e = bundle;
        }
    }

    @RequiresApi(31)
    public static final class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ContentInfo f1883a;

        public d(@NonNull ContentInfo contentInfo) {
            contentInfo.getClass();
            this.f1883a = androidx.core.view.c.a(contentInfo);
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        public final int f() {
            return this.f1883a.getSource();
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        @NonNull
        public final ContentInfo g() {
            return this.f1883a;
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        public final int getFlags() {
            return this.f1883a.getFlags();
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        @NonNull
        public final ClipData h() {
            return this.f1883a.getClip();
        }

        @NonNull
        public final String toString() {
            return "ContentInfoCompat{" + this.f1883a + "}";
        }
    }

    public interface e {
        int f();

        @Nullable
        ContentInfo g();

        int getFlags();

        @NonNull
        ClipData h();
    }

    public static final class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final ClipData f1884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Uri f1887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Bundle f1888e;

        public f(c cVar) {
            ClipData clipData = cVar.f1878a;
            clipData.getClass();
            this.f1884a = clipData;
            int i10 = cVar.f1879b;
            androidx.core.util.g.b(i10, 0, 5, "source");
            this.f1885b = i10;
            int i11 = cVar.f1880c;
            if ((i11 & 1) == i11) {
                this.f1886c = i11;
                this.f1887d = cVar.f1881d;
                this.f1888e = cVar.f1882e;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i11) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        public final int f() {
            return this.f1885b;
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        @Nullable
        public final ContentInfo g() {
            return null;
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        public final int getFlags() {
            return this.f1886c;
        }

        @Override // androidx.core.view.ContentInfoCompat.e
        @NonNull
        public final ClipData h() {
            return this.f1884a;
        }

        @NonNull
        public final String toString() {
            String strValueOf;
            String str;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f1884a.getDescription());
            sb2.append(", source=");
            int i10 = this.f1885b;
            if (i10 == 0) {
                strValueOf = "SOURCE_APP";
            } else if (i10 == 1) {
                strValueOf = "SOURCE_CLIPBOARD";
            } else if (i10 == 2) {
                strValueOf = "SOURCE_INPUT_METHOD";
            } else if (i10 == 3) {
                strValueOf = "SOURCE_DRAG_AND_DROP";
            } else if (i10 != 4) {
                strValueOf = i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
            } else {
                strValueOf = "SOURCE_AUTOFILL";
            }
            sb2.append(strValueOf);
            sb2.append(", flags=");
            int i11 = this.f1886c;
            sb2.append((i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11));
            String str2 = CodeInputView.EMPTY_TEXT;
            Uri uri = this.f1887d;
            if (uri == null) {
                str = CodeInputView.EMPTY_TEXT;
            } else {
                str = ", hasLinkUri(" + uri.toString().length() + ")";
            }
            sb2.append(str);
            if (this.f1888e != null) {
                str2 = ", hasExtras";
            }
            return aq0.a0.b(sb2, str2, "}");
        }
    }

    public ContentInfoCompat(@NonNull e eVar) {
        this.f1876a = eVar;
    }

    @NonNull
    public final String toString() {
        return this.f1876a.toString();
    }
}
