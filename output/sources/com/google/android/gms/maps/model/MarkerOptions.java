package com.google.android.gms.maps.model;

import ai1.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "MarkerOptionsCreator")
@SafeParcelable.Reserved({1})
public final class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new zzh();

    @SafeParcelable.Field(defaultValue = "1.0f", getter = "getAlpha", id = 14)
    private float alpha;

    @SafeParcelable.Field(getter = "getPosition", id = 2)
    private LatLng position;

    @SafeParcelable.Field(getter = "getZIndex", id = 15)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 9)
    private boolean zzct;

    @SafeParcelable.Field(getter = "getAnchorU", id = 6)
    private float zzdb;

    @SafeParcelable.Field(getter = "getAnchorV", id = 7)
    private float zzdc;

    @SafeParcelable.Field(getter = "getTitle", id = 3)
    private String zzdn;

    @SafeParcelable.Field(getter = "getSnippet", id = 4)
    private String zzdo;

    @SafeParcelable.Field(getter = "getWrappedIconDescriptorImplBinder", id = 5, type = "android.os.IBinder")
    private BitmapDescriptor zzdp;

    @SafeParcelable.Field(getter = "isDraggable", id = 8)
    private boolean zzdq;

    @SafeParcelable.Field(getter = "isFlat", id = 10)
    private boolean zzdr;

    @SafeParcelable.Field(getter = "getRotation", id = 11)
    private float zzds;

    @SafeParcelable.Field(defaultValue = "0.5f", getter = "getInfoWindowAnchorU", id = 12)
    private float zzdt;

    @SafeParcelable.Field(getter = "getInfoWindowAnchorV", id = 13)
    private float zzdu;

    public MarkerOptions() {
        this.zzdb = 0.5f;
        this.zzdc = 1.0f;
        this.zzct = true;
        this.zzdr = false;
        this.zzds = 0.0f;
        this.zzdt = 0.5f;
        this.zzdu = 0.0f;
        this.alpha = 1.0f;
    }

    public final MarkerOptions alpha(float f12) {
        this.alpha = f12;
        return this;
    }

    public final MarkerOptions anchor(float f12, float f13) {
        this.zzdb = f12;
        this.zzdc = f13;
        return this;
    }

    public final MarkerOptions draggable(boolean z12) {
        this.zzdq = z12;
        return this;
    }

    public final MarkerOptions flat(boolean z12) {
        this.zzdr = z12;
        return this;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getAnchorU() {
        return this.zzdb;
    }

    public final float getAnchorV() {
        return this.zzdc;
    }

    public final BitmapDescriptor getIcon() {
        return this.zzdp;
    }

    public final float getInfoWindowAnchorU() {
        return this.zzdt;
    }

    public final float getInfoWindowAnchorV() {
        return this.zzdu;
    }

    public final LatLng getPosition() {
        return this.position;
    }

    public final float getRotation() {
        return this.zzds;
    }

    public final String getSnippet() {
        return this.zzdo;
    }

    public final String getTitle() {
        return this.zzdn;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final MarkerOptions icon(@Nullable BitmapDescriptor bitmapDescriptor) {
        this.zzdp = bitmapDescriptor;
        return this;
    }

    public final MarkerOptions infoWindowAnchor(float f12, float f13) {
        this.zzdt = f12;
        this.zzdu = f13;
        return this;
    }

    public final boolean isDraggable() {
        return this.zzdq;
    }

    public final boolean isFlat() {
        return this.zzdr;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final MarkerOptions position(@NonNull LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.position = latLng;
        return this;
    }

    public final MarkerOptions rotation(float f12) {
        this.zzds = f12;
        return this;
    }

    public final MarkerOptions snippet(@Nullable String str) {
        this.zzdo = str;
        return this;
    }

    public final MarkerOptions title(@Nullable String str) {
        this.zzdn = str;
        return this;
    }

    public final MarkerOptions visible(boolean z12) {
        this.zzct = z12;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        a.j(parcel, 2, getPosition(), i12, false);
        a.k(parcel, 3, getTitle(), false);
        a.k(parcel, 4, getSnippet(), false);
        BitmapDescriptor bitmapDescriptor = this.zzdp;
        a.e(parcel, 5, bitmapDescriptor == null ? null : bitmapDescriptor.zzb().asBinder());
        float anchorU = getAnchorU();
        a.r(parcel, 6, 4);
        parcel.writeFloat(anchorU);
        float anchorV = getAnchorV();
        a.r(parcel, 7, 4);
        parcel.writeFloat(anchorV);
        boolean zIsDraggable = isDraggable();
        a.r(parcel, 8, 4);
        parcel.writeInt(zIsDraggable ? 1 : 0);
        boolean zIsVisible = isVisible();
        a.r(parcel, 9, 4);
        parcel.writeInt(zIsVisible ? 1 : 0);
        boolean zIsFlat = isFlat();
        a.r(parcel, 10, 4);
        parcel.writeInt(zIsFlat ? 1 : 0);
        float rotation = getRotation();
        a.r(parcel, 11, 4);
        parcel.writeFloat(rotation);
        float infoWindowAnchorU = getInfoWindowAnchorU();
        a.r(parcel, 12, 4);
        parcel.writeFloat(infoWindowAnchorU);
        float infoWindowAnchorV = getInfoWindowAnchorV();
        a.r(parcel, 13, 4);
        parcel.writeFloat(infoWindowAnchorV);
        float alpha = getAlpha();
        a.r(parcel, 14, 4);
        parcel.writeFloat(alpha);
        float zIndex = getZIndex();
        a.r(parcel, 15, 4);
        parcel.writeFloat(zIndex);
        a.q(parcel, iP);
    }

    public final MarkerOptions zIndex(float f12) {
        this.zzcs = f12;
        return this;
    }

    @SafeParcelable.Constructor
    public MarkerOptions(@SafeParcelable.Param(id = 2) LatLng latLng, @SafeParcelable.Param(id = 3) String str, @SafeParcelable.Param(id = 4) String str2, @SafeParcelable.Param(id = 5) IBinder iBinder, @SafeParcelable.Param(id = 6) float f12, @SafeParcelable.Param(id = 7) float f13, @SafeParcelable.Param(id = 8) boolean z12, @SafeParcelable.Param(id = 9) boolean z13, @SafeParcelable.Param(id = 10) boolean z14, @SafeParcelable.Param(id = 11) float f14, @SafeParcelable.Param(id = 12) float f15, @SafeParcelable.Param(id = 13) float f16, @SafeParcelable.Param(id = 14) float f17, @SafeParcelable.Param(id = 15) float f18) {
        this.zzdb = 0.5f;
        this.zzdc = 1.0f;
        this.zzct = true;
        this.zzdr = false;
        this.zzds = 0.0f;
        this.zzdt = 0.5f;
        this.zzdu = 0.0f;
        this.alpha = 1.0f;
        this.position = latLng;
        this.zzdn = str;
        this.zzdo = str2;
        if (iBinder == null) {
            this.zzdp = null;
        } else {
            this.zzdp = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(iBinder));
        }
        this.zzdb = f12;
        this.zzdc = f13;
        this.zzdq = z12;
        this.zzct = z13;
        this.zzdr = z14;
        this.zzds = f14;
        this.zzdt = f15;
        this.zzdu = f16;
        this.alpha = f17;
        this.zzcs = f18;
    }
}
