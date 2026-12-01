package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "GoogleMapOptionsCreator")
@SafeParcelable.Reserved({1})
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new k();

    @SafeParcelable.Field(getter = "getMapType", id = 4)
    private int mapType;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getZOrderOnTopForParcel", id = 2, type = "byte")
    private Boolean zzaj;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getUseViewLifecycleInFragmentForParcel", id = 3, type = "byte")
    private Boolean zzak;

    @SafeParcelable.Field(getter = "getCamera", id = 5)
    private CameraPosition zzal;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getZoomControlsEnabledForParcel", id = 6, type = "byte")
    private Boolean zzam;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getCompassEnabledForParcel", id = 7, type = "byte")
    private Boolean zzan;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getScrollGesturesEnabledForParcel", id = 8, type = "byte")
    private Boolean zzao;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getZoomGesturesEnabledForParcel", id = 9, type = "byte")
    private Boolean zzap;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getTiltGesturesEnabledForParcel", id = 10, type = "byte")
    private Boolean zzaq;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getRotateGesturesEnabledForParcel", id = 11, type = "byte")
    private Boolean zzar;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLiteModeForParcel", id = 12, type = "byte")
    private Boolean zzas;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getMapToolbarEnabledForParcel", id = 14, type = "byte")
    private Boolean zzat;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getAmbientEnabledForParcel", id = 15, type = "byte")
    private Boolean zzau;

    @SafeParcelable.Field(getter = "getMinZoomPreference", id = 16)
    private Float zzav;

    @SafeParcelable.Field(getter = "getMaxZoomPreference", id = 17)
    private Float zzaw;

    @SafeParcelable.Field(getter = "getLatLngBoundsForCameraTarget", id = 18)
    private LatLngBounds zzax;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getScrollGesturesEnabledDuringRotateOrZoomForParcel", id = 19, type = "byte")
    private Boolean zzay;

    @SafeParcelable.Constructor
    public GoogleMapOptions(@SafeParcelable.Param(id = 2) byte b, @SafeParcelable.Param(id = 3) byte b2, @SafeParcelable.Param(id = 4) int i, @SafeParcelable.Param(id = 5) CameraPosition cameraPosition, @SafeParcelable.Param(id = 6) byte b3, @SafeParcelable.Param(id = 7) byte b4, @SafeParcelable.Param(id = 8) byte b5, @SafeParcelable.Param(id = 9) byte b6, @SafeParcelable.Param(id = 10) byte b7, @SafeParcelable.Param(id = 11) byte b8, @SafeParcelable.Param(id = 12) byte b9, @SafeParcelable.Param(id = 14) byte b10, @SafeParcelable.Param(id = 15) byte b11, @SafeParcelable.Param(id = 16) Float f, @SafeParcelable.Param(id = 17) Float f2, @SafeParcelable.Param(id = 18) LatLngBounds latLngBounds, @SafeParcelable.Param(id = 19) byte b12) {
        this.mapType = -1;
        this.zzav = null;
        this.zzaw = null;
        this.zzax = null;
        this.zzaj = android.taobao.windvane.cache.b.h(b);
        this.zzak = android.taobao.windvane.cache.b.h(b2);
        this.mapType = i;
        this.zzal = cameraPosition;
        this.zzam = android.taobao.windvane.cache.b.h(b3);
        this.zzan = android.taobao.windvane.cache.b.h(b4);
        this.zzao = android.taobao.windvane.cache.b.h(b5);
        this.zzap = android.taobao.windvane.cache.b.h(b6);
        this.zzaq = android.taobao.windvane.cache.b.h(b7);
        this.zzar = android.taobao.windvane.cache.b.h(b8);
        this.zzas = android.taobao.windvane.cache.b.h(b9);
        this.zzat = android.taobao.windvane.cache.b.h(b10);
        this.zzau = android.taobao.windvane.cache.b.h(b11);
        this.zzav = f;
        this.zzaw = f2;
        this.zzax = latLngBounds;
        this.zzay = android.taobao.windvane.cache.b.h(b12);
    }

    public static GoogleMapOptions createFromAttributes(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, com.aliexpress.app.d.b2);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (typedArrayObtainAttributes.hasValue(13)) {
            googleMapOptions.mapType(typedArrayObtainAttributes.getInt(13, -1));
        }
        if (typedArrayObtainAttributes.hasValue(23)) {
            googleMapOptions.zOrderOnTop(typedArrayObtainAttributes.getBoolean(23, false));
        }
        if (typedArrayObtainAttributes.hasValue(22)) {
            googleMapOptions.useViewLifecycleInFragment(typedArrayObtainAttributes.getBoolean(22, false));
        }
        if (typedArrayObtainAttributes.hasValue(14)) {
            googleMapOptions.compassEnabled(typedArrayObtainAttributes.getBoolean(14, true));
        }
        if (typedArrayObtainAttributes.hasValue(16)) {
            googleMapOptions.rotateGesturesEnabled(typedArrayObtainAttributes.getBoolean(16, true));
        }
        if (typedArrayObtainAttributes.hasValue(18)) {
            googleMapOptions.scrollGesturesEnabledDuringRotateOrZoom(typedArrayObtainAttributes.getBoolean(18, true));
        }
        if (typedArrayObtainAttributes.hasValue(17)) {
            googleMapOptions.scrollGesturesEnabled(typedArrayObtainAttributes.getBoolean(17, true));
        }
        if (typedArrayObtainAttributes.hasValue(19)) {
            googleMapOptions.tiltGesturesEnabled(typedArrayObtainAttributes.getBoolean(19, true));
        }
        if (typedArrayObtainAttributes.hasValue(21)) {
            googleMapOptions.zoomGesturesEnabled(typedArrayObtainAttributes.getBoolean(21, true));
        }
        if (typedArrayObtainAttributes.hasValue(20)) {
            googleMapOptions.zoomControlsEnabled(typedArrayObtainAttributes.getBoolean(20, true));
        }
        if (typedArrayObtainAttributes.hasValue(12)) {
            googleMapOptions.liteMode(typedArrayObtainAttributes.getBoolean(12, false));
        }
        if (typedArrayObtainAttributes.hasValue(15)) {
            googleMapOptions.mapToolbarEnabled(typedArrayObtainAttributes.getBoolean(15, true));
        }
        if (typedArrayObtainAttributes.hasValue(0)) {
            googleMapOptions.ambientEnabled(typedArrayObtainAttributes.getBoolean(0, false));
        }
        if (typedArrayObtainAttributes.hasValue(3)) {
            googleMapOptions.minZoomPreference(typedArrayObtainAttributes.getFloat(3, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(3)) {
            googleMapOptions.maxZoomPreference(typedArrayObtainAttributes.getFloat(2, Float.POSITIVE_INFINITY));
        }
        googleMapOptions.latLngBoundsForCameraTarget(zza(context, attributeSet));
        googleMapOptions.camera(zzb(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public static LatLngBounds zza(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, com.aliexpress.app.d.b2);
        Float fValueOf = typedArrayObtainAttributes.hasValue(10) ? Float.valueOf(typedArrayObtainAttributes.getFloat(10, BitmapDescriptorFactory.HUE_RED)) : null;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(11) ? Float.valueOf(typedArrayObtainAttributes.getFloat(11, BitmapDescriptorFactory.HUE_RED)) : null;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(8) ? Float.valueOf(typedArrayObtainAttributes.getFloat(8, BitmapDescriptorFactory.HUE_RED)) : null;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(9) ? Float.valueOf(typedArrayObtainAttributes.getFloat(9, BitmapDescriptorFactory.HUE_RED)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    public static CameraPosition zzb(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, com.aliexpress.app.d.b2);
        LatLng latLng = new LatLng(typedArrayObtainAttributes.hasValue(4) ? typedArrayObtainAttributes.getFloat(4, BitmapDescriptorFactory.HUE_RED) : BitmapDescriptorFactory.HUE_RED, typedArrayObtainAttributes.hasValue(5) ? typedArrayObtainAttributes.getFloat(5, BitmapDescriptorFactory.HUE_RED) : BitmapDescriptorFactory.HUE_RED);
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLng);
        if (typedArrayObtainAttributes.hasValue(7)) {
            builder.zoom(typedArrayObtainAttributes.getFloat(7, BitmapDescriptorFactory.HUE_RED));
        }
        if (typedArrayObtainAttributes.hasValue(1)) {
            builder.bearing(typedArrayObtainAttributes.getFloat(1, BitmapDescriptorFactory.HUE_RED));
        }
        if (typedArrayObtainAttributes.hasValue(6)) {
            builder.tilt(typedArrayObtainAttributes.getFloat(6, BitmapDescriptorFactory.HUE_RED));
        }
        typedArrayObtainAttributes.recycle();
        return builder.build();
    }

    public final GoogleMapOptions ambientEnabled(boolean z) {
        this.zzau = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions camera(CameraPosition cameraPosition) {
        this.zzal = cameraPosition;
        return this;
    }

    public final GoogleMapOptions compassEnabled(boolean z) {
        this.zzan = Boolean.valueOf(z);
        return this;
    }

    public final Boolean getAmbientEnabled() {
        return this.zzau;
    }

    public final CameraPosition getCamera() {
        return this.zzal;
    }

    public final Boolean getCompassEnabled() {
        return this.zzan;
    }

    public final LatLngBounds getLatLngBoundsForCameraTarget() {
        return this.zzax;
    }

    public final Boolean getLiteMode() {
        return this.zzas;
    }

    public final Boolean getMapToolbarEnabled() {
        return this.zzat;
    }

    public final int getMapType() {
        return this.mapType;
    }

    public final Float getMaxZoomPreference() {
        return this.zzaw;
    }

    public final Float getMinZoomPreference() {
        return this.zzav;
    }

    public final Boolean getRotateGesturesEnabled() {
        return this.zzar;
    }

    public final Boolean getScrollGesturesEnabled() {
        return this.zzao;
    }

    public final Boolean getScrollGesturesEnabledDuringRotateOrZoom() {
        return this.zzay;
    }

    public final Boolean getTiltGesturesEnabled() {
        return this.zzaq;
    }

    public final Boolean getUseViewLifecycleInFragment() {
        return this.zzak;
    }

    public final Boolean getZOrderOnTop() {
        return this.zzaj;
    }

    public final Boolean getZoomControlsEnabled() {
        return this.zzam;
    }

    public final Boolean getZoomGesturesEnabled() {
        return this.zzap;
    }

    public final GoogleMapOptions latLngBoundsForCameraTarget(LatLngBounds latLngBounds) {
        this.zzax = latLngBounds;
        return this;
    }

    public final GoogleMapOptions liteMode(boolean z) {
        this.zzas = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions mapToolbarEnabled(boolean z) {
        this.zzat = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions mapType(int i) {
        this.mapType = i;
        return this;
    }

    public final GoogleMapOptions maxZoomPreference(float f) {
        this.zzaw = Float.valueOf(f);
        return this;
    }

    public final GoogleMapOptions minZoomPreference(float f) {
        this.zzav = Float.valueOf(f);
        return this;
    }

    public final GoogleMapOptions rotateGesturesEnabled(boolean z) {
        this.zzar = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions scrollGesturesEnabled(boolean z) {
        this.zzao = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions scrollGesturesEnabledDuringRotateOrZoom(boolean z) {
        this.zzay = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions tiltGesturesEnabled(boolean z) {
        this.zzaq = Boolean.valueOf(z);
        return this;
    }

    public final String toString() {
        com.google.android.gms.common.internal.f.a aVar = new com.google.android.gms.common.internal.f.a(this);
        aVar.a("MapType", Integer.valueOf(this.mapType));
        aVar.a("LiteMode", this.zzas);
        aVar.a("Camera", this.zzal);
        aVar.a("CompassEnabled", this.zzan);
        aVar.a("ZoomControlsEnabled", this.zzam);
        aVar.a("ScrollGesturesEnabled", this.zzao);
        aVar.a("ZoomGesturesEnabled", this.zzap);
        aVar.a("TiltGesturesEnabled", this.zzaq);
        aVar.a("RotateGesturesEnabled", this.zzar);
        aVar.a("ScrollGesturesEnabledDuringRotateOrZoom", this.zzay);
        aVar.a("MapToolbarEnabled", this.zzat);
        aVar.a("AmbientEnabled", this.zzau);
        aVar.a("MinZoomPreference", this.zzav);
        aVar.a("MaxZoomPreference", this.zzaw);
        aVar.a("LatLngBoundsForCameraTarget", this.zzax);
        aVar.a("ZOrderOnTop", this.zzaj);
        aVar.a("UseViewLifecycleInFragment", this.zzak);
        return aVar.toString();
    }

    public final GoogleMapOptions useViewLifecycleInFragment(boolean z) {
        this.zzak = Boolean.valueOf(z);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        byte bG = android.taobao.windvane.cache.b.g(this.zzaj);
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(bG);
        byte bG2 = android.taobao.windvane.cache.b.g(this.zzak);
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(bG2);
        int mapType = getMapType();
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(mapType);
        ai1.a.j(parcel, 5, getCamera(), i, false);
        byte bG3 = android.taobao.windvane.cache.b.g(this.zzam);
        ai1.a.r(parcel, 6, 4);
        parcel.writeInt(bG3);
        byte bG4 = android.taobao.windvane.cache.b.g(this.zzan);
        ai1.a.r(parcel, 7, 4);
        parcel.writeInt(bG4);
        byte bG5 = android.taobao.windvane.cache.b.g(this.zzao);
        ai1.a.r(parcel, 8, 4);
        parcel.writeInt(bG5);
        byte bG6 = android.taobao.windvane.cache.b.g(this.zzap);
        ai1.a.r(parcel, 9, 4);
        parcel.writeInt(bG6);
        byte bG7 = android.taobao.windvane.cache.b.g(this.zzaq);
        ai1.a.r(parcel, 10, 4);
        parcel.writeInt(bG7);
        byte bG8 = android.taobao.windvane.cache.b.g(this.zzar);
        ai1.a.r(parcel, 11, 4);
        parcel.writeInt(bG8);
        byte bG9 = android.taobao.windvane.cache.b.g(this.zzas);
        ai1.a.r(parcel, 12, 4);
        parcel.writeInt(bG9);
        byte bG10 = android.taobao.windvane.cache.b.g(this.zzat);
        ai1.a.r(parcel, 14, 4);
        parcel.writeInt(bG10);
        byte bG11 = android.taobao.windvane.cache.b.g(this.zzau);
        ai1.a.r(parcel, 15, 4);
        parcel.writeInt(bG11);
        ai1.a.d(parcel, 16, getMinZoomPreference());
        ai1.a.d(parcel, 17, getMaxZoomPreference());
        ai1.a.j(parcel, 18, getLatLngBoundsForCameraTarget(), i, false);
        byte bG12 = android.taobao.windvane.cache.b.g(this.zzay);
        ai1.a.r(parcel, 19, 4);
        parcel.writeInt(bG12);
        ai1.a.q(parcel, iP);
    }

    public final GoogleMapOptions zOrderOnTop(boolean z) {
        this.zzaj = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions zoomControlsEnabled(boolean z) {
        this.zzam = Boolean.valueOf(z);
        return this;
    }

    public final GoogleMapOptions zoomGesturesEnabled(boolean z) {
        this.zzap = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions() {
        this.mapType = -1;
        this.zzav = null;
        this.zzaw = null;
        this.zzax = null;
    }
}
