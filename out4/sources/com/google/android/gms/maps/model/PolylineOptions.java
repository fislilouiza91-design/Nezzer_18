package com.google.android.gms.maps.model;

import ai1.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "PolylineOptionsCreator")
@SafeParcelable.Reserved({1})
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new zzl();

    @SafeParcelable.Field(getter = "getColor", id = 4)
    private int color;

    @SafeParcelable.Field(getter = "getWidth", id = 3)
    private float width;

    @SafeParcelable.Field(getter = "getZIndex", id = 5)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 6)
    private boolean zzct;

    @SafeParcelable.Field(getter = "isClickable", id = 8)
    private boolean zzcu;

    @SafeParcelable.Field(getter = "getPoints", id = 2)
    private final List<LatLng> zzdx;

    @SafeParcelable.Field(getter = "isGeodesic", id = 7)
    private boolean zzdz;

    @NonNull
    @SafeParcelable.Field(getter = "getStartCap", id = 9)
    private Cap zzec;

    @NonNull
    @SafeParcelable.Field(getter = "getEndCap", id = 10)
    private Cap zzed;

    @SafeParcelable.Field(getter = "getJointType", id = 11)
    private int zzee;

    @Nullable
    @SafeParcelable.Field(getter = "getPattern", id = 12)
    private List<PatternItem> zzef;

    public PolylineOptions() {
        this.width = 10.0f;
        this.color = -16777216;
        this.zzcs = BitmapDescriptorFactory.HUE_RED;
        this.zzct = true;
        this.zzdz = false;
        this.zzcu = false;
        this.zzec = new ButtCap();
        this.zzed = new ButtCap();
        this.zzee = 0;
        this.zzef = null;
        this.zzdx = new ArrayList();
    }

    public final PolylineOptions add(LatLng latLng) {
        this.zzdx.add(latLng);
        return this;
    }

    public final PolylineOptions addAll(Iterable<LatLng> iterable) {
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.zzdx.add(it.next());
        }
        return this;
    }

    public final PolylineOptions clickable(boolean z) {
        this.zzcu = z;
        return this;
    }

    public final PolylineOptions color(int i) {
        this.color = i;
        return this;
    }

    public final PolylineOptions endCap(@NonNull Cap cap) {
        g.j(cap, "endCap must not be null");
        this.zzed = cap;
        return this;
    }

    public final PolylineOptions geodesic(boolean z) {
        this.zzdz = z;
        return this;
    }

    public final int getColor() {
        return this.color;
    }

    @NonNull
    public final Cap getEndCap() {
        return this.zzed;
    }

    public final int getJointType() {
        return this.zzee;
    }

    @Nullable
    public final List<PatternItem> getPattern() {
        return this.zzef;
    }

    public final List<LatLng> getPoints() {
        return this.zzdx;
    }

    @NonNull
    public final Cap getStartCap() {
        return this.zzec;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final boolean isClickable() {
        return this.zzcu;
    }

    public final boolean isGeodesic() {
        return this.zzdz;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final PolylineOptions jointType(int i) {
        this.zzee = i;
        return this;
    }

    public final PolylineOptions pattern(@Nullable List<PatternItem> list) {
        this.zzef = list;
        return this;
    }

    public final PolylineOptions startCap(@NonNull Cap cap) {
        g.j(cap, "startCap must not be null");
        this.zzec = cap;
        return this;
    }

    public final PolylineOptions visible(boolean z) {
        this.zzct = z;
        return this;
    }

    public final PolylineOptions width(float f) {
        this.width = f;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a.p(parcel, 20293);
        a.o(parcel, 2, getPoints(), false);
        float width = getWidth();
        a.r(parcel, 3, 4);
        parcel.writeFloat(width);
        int color = getColor();
        a.r(parcel, 4, 4);
        parcel.writeInt(color);
        float zIndex = getZIndex();
        a.r(parcel, 5, 4);
        parcel.writeFloat(zIndex);
        boolean zIsVisible = isVisible();
        a.r(parcel, 6, 4);
        parcel.writeInt(zIsVisible ? 1 : 0);
        boolean zIsGeodesic = isGeodesic();
        a.r(parcel, 7, 4);
        parcel.writeInt(zIsGeodesic ? 1 : 0);
        boolean zIsClickable = isClickable();
        a.r(parcel, 8, 4);
        parcel.writeInt(zIsClickable ? 1 : 0);
        a.j(parcel, 9, getStartCap(), i, false);
        a.j(parcel, 10, getEndCap(), i, false);
        int jointType = getJointType();
        a.r(parcel, 11, 4);
        parcel.writeInt(jointType);
        a.o(parcel, 12, getPattern(), false);
        a.q(parcel, iP);
    }

    public final PolylineOptions zIndex(float f) {
        this.zzcs = f;
        return this;
    }

    public final PolylineOptions add(LatLng... latLngArr) {
        this.zzdx.addAll(Arrays.asList(latLngArr));
        return this;
    }

    @SafeParcelable.Constructor
    public PolylineOptions(@SafeParcelable.Param(id = 2) List list, @SafeParcelable.Param(id = 3) float f, @SafeParcelable.Param(id = 4) int i, @SafeParcelable.Param(id = 5) float f2, @SafeParcelable.Param(id = 6) boolean z, @SafeParcelable.Param(id = 7) boolean z2, @SafeParcelable.Param(id = 8) boolean z3, @Nullable @SafeParcelable.Param(id = 9) Cap cap, @Nullable @SafeParcelable.Param(id = 10) Cap cap2, @SafeParcelable.Param(id = 11) int i2, @Nullable @SafeParcelable.Param(id = 12) List<PatternItem> list2) {
        this.width = 10.0f;
        this.color = -16777216;
        this.zzcs = BitmapDescriptorFactory.HUE_RED;
        this.zzct = true;
        this.zzdz = false;
        this.zzcu = false;
        this.zzec = new ButtCap();
        this.zzed = new ButtCap();
        this.zzee = 0;
        this.zzef = null;
        this.zzdx = list;
        this.width = f;
        this.color = i;
        this.zzcs = f2;
        this.zzct = z;
        this.zzdz = z2;
        this.zzcu = z3;
        if (cap != null) {
            this.zzec = cap;
        }
        if (cap2 != null) {
            this.zzed = cap2;
        }
        this.zzee = i2;
        this.zzef = list2;
    }
}
