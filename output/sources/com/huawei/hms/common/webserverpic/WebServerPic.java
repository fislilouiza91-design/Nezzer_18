package com.huawei.hms.common.webserverpic;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.b;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class WebServerPic {
    public static final Parcelable.Creator<WebServerPic> CREATOR = new WebServerPicCreator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f47022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f47023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f47024c;

    public WebServerPic(Uri uri, int i12, int i13) throws IllegalArgumentException {
        this.f47022a = uri;
        this.f47023b = i12;
        this.f47024c = i13;
        if (uri == null) {
            throw new IllegalArgumentException("url is not able to be null");
        }
        if (i12 < 0 || i13 < 0) {
            throw new IllegalArgumentException("width and height should be positive or 0");
        }
    }

    public final int getHeight() {
        return this.f47024c;
    }

    public final Uri getUrl() {
        return this.f47022a;
    }

    public final int getWidth() {
        return this.f47023b;
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        int i12 = this.f47023b;
        int i13 = this.f47024c;
        String string = this.f47022a.toString();
        StringBuilder sbB = b.b(i12, "Image ", i13, "x", " ");
        sbB.append(string);
        return sbB.toString();
    }

    public final void writeToParcel(Parcel parcel, int i12) {
        Preconditions.checkNotNull(parcel);
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, getUrl(), i12, false);
        SafeParcelWriter.writeInt(parcel, 2, getWidth());
        SafeParcelWriter.writeInt(parcel, 3, getHeight());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public WebServerPic(Uri uri) throws IllegalArgumentException {
        this(uri, 0, 0);
    }
}
