package com.google.android.gms.maps.model;

import ai1.a;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.GoogleMapOptions;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "LatLngBoundsCreator")
@SafeParcelable.Reserved({1})
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new zze();

    @SafeParcelable.Field(id = 3)
    public final LatLng northeast;

    @SafeParcelable.Field(id = 2)
    public final LatLng southwest;

    public static final class Builder {
        private double zzdh = Double.POSITIVE_INFINITY;
        private double zzdi = Double.NEGATIVE_INFINITY;
        private double zzdj = Double.NaN;
        private double zzdk = Double.NaN;

        public final LatLngBounds build() {
            g.k("no included points", !Double.isNaN(this.zzdj));
            return new LatLngBounds(new LatLng(this.zzdh, this.zzdj), new LatLng(this.zzdi, this.zzdk));
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
        
            if (r0 > r4) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.google.android.gms.maps.model.LatLngBounds.Builder include(com.google.android.gms.maps.model.LatLng r7) {
            /*
                r6 = this;
                double r0 = r6.zzdh
                double r2 = r7.latitude
                double r0 = java.lang.Math.min(r0, r2)
                r6.zzdh = r0
                double r0 = r6.zzdi
                double r2 = r7.latitude
                double r0 = java.lang.Math.max(r0, r2)
                r6.zzdi = r0
                double r0 = r7.longitude
                double r2 = r6.zzdj
                boolean r7 = java.lang.Double.isNaN(r2)
                if (r7 == 0) goto L21
                r6.zzdj = r0
                goto L4c
            L21:
                double r2 = r6.zzdj
                double r4 = r6.zzdk
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r7 > 0) goto L32
                int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r7 > 0) goto L3b
                int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r7 > 0) goto L3b
                return r6
            L32:
                int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r7 <= 0) goto L4e
                int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r7 > 0) goto L3b
                goto L4e
            L3b:
                double r2 = com.google.android.gms.maps.model.LatLngBounds.zzc(r2, r0)
                double r4 = r6.zzdk
                double r4 = com.google.android.gms.maps.model.LatLngBounds.zzd(r4, r0)
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r7 >= 0) goto L4c
                r6.zzdj = r0
                return r6
            L4c:
                r6.zzdk = r0
            L4e:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.maps.model.LatLngBounds.Builder.include(com.google.android.gms.maps.model.LatLng):com.google.android.gms.maps.model.LatLngBounds$Builder");
        }
    }

    @SafeParcelable.Constructor
    public LatLngBounds(@SafeParcelable.Param(id = 2) LatLng latLng, @SafeParcelable.Param(id = 3) LatLng latLng2) {
        g.j(latLng, "null southwest");
        g.j(latLng2, "null northeast");
        double d12 = latLng2.latitude;
        double d13 = latLng.latitude;
        boolean z12 = d12 >= d13;
        double d14 = latLng2.latitude;
        if (z12) {
            this.southwest = latLng;
            this.northeast = latLng2;
            return;
        }
        throw new IllegalArgumentException("southern latitude exceeds northern latitude (" + d13 + " > " + d14 + ")");
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LatLngBounds createFromAttributes(Context context, AttributeSet attributeSet) {
        return GoogleMapOptions.zza(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double zza(double d12, double d13) {
        return ((d12 - d13) + 360.0d) % 360.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double zzb(double d12, double d13) {
        return ((d13 - d12) + 360.0d) % 360.0d;
    }

    public final boolean contains(LatLng latLng) {
        double d12 = latLng.latitude;
        return this.southwest.latitude <= d12 && d12 <= this.northeast.latitude && zza(latLng.longitude);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.southwest.equals(latLngBounds.southwest) && this.northeast.equals(latLngBounds.northeast);
    }

    public final LatLng getCenter() {
        LatLng latLng = this.southwest;
        double d12 = latLng.latitude;
        LatLng latLng2 = this.northeast;
        double d13 = (d12 + latLng2.latitude) / 2.0d;
        double d14 = latLng2.longitude;
        double d15 = latLng.longitude;
        if (d15 > d14) {
            d14 += 360.0d;
        }
        return new LatLng(d13, (d14 + d15) / 2.0d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.southwest, this.northeast});
    }

    public final LatLngBounds including(LatLng latLng) {
        double dMin = Math.min(this.southwest.latitude, latLng.latitude);
        double dMax = Math.max(this.northeast.latitude, latLng.latitude);
        double d12 = this.northeast.longitude;
        double d13 = this.southwest.longitude;
        double d14 = latLng.longitude;
        if (!zza(d14)) {
            if (zza(d13, d14) < zzb(d12, d14)) {
                d13 = d14;
            } else {
                d12 = d14;
            }
        }
        return new LatLngBounds(new LatLng(dMin, d13), new LatLng(dMax, d12));
    }

    public final String toString() {
        f.a aVar = new f.a(this);
        aVar.a("southwest", this.southwest);
        aVar.a("northeast", this.northeast);
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        a.j(parcel, 2, this.southwest, i12, false);
        a.j(parcel, 3, this.northeast, i12, false);
        a.q(parcel, iP);
    }

    private final boolean zza(double d12) {
        double d13 = this.southwest.longitude;
        double d14 = this.northeast.longitude;
        if (d13 <= d14) {
            return d13 <= d12 && d12 <= d14;
        }
        return d13 <= d12 || d12 <= d14;
    }
}
