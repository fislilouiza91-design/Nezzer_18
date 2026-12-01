package com.google.android.gms.maps.model;

import ai1.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.maps.zzaf;
import com.google.android.gms.internal.maps.zzag;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "TileOverlayOptionsCreator")
@SafeParcelable.Reserved({1})
public final class TileOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new zzu();

    @SafeParcelable.Field(getter = "getZIndex", id = 4)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 3)
    private boolean zzct;

    @SafeParcelable.Field(getter = "getTransparency", id = 6)
    private float zzda;

    @SafeParcelable.Field(getter = "getTileProviderDelegate", id = 2, type = "android.os.IBinder")
    private zzaf zzei;
    private TileProvider zzej;

    @SafeParcelable.Field(defaultValue = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, getter = "getFadeIn", id = 5)
    private boolean zzek;

    public TileOverlayOptions() {
        this.zzct = true;
        this.zzek = true;
        this.zzda = 0.0f;
    }

    public final TileOverlayOptions fadeIn(boolean z12) {
        this.zzek = z12;
        return this;
    }

    public final boolean getFadeIn() {
        return this.zzek;
    }

    public final TileProvider getTileProvider() {
        return this.zzej;
    }

    public final float getTransparency() {
        return this.zzda;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final TileOverlayOptions tileProvider(TileProvider tileProvider) {
        this.zzej = tileProvider;
        this.zzei = tileProvider == null ? null : new zzt(this, tileProvider);
        return this;
    }

    public final TileOverlayOptions transparency(float f12) {
        g.a("Transparency must be in the range [0..1]", f12 >= 0.0f && f12 <= 1.0f);
        this.zzda = f12;
        return this;
    }

    public final TileOverlayOptions visible(boolean z12) {
        this.zzct = z12;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        a.e(parcel, 2, this.zzei.asBinder());
        boolean zIsVisible = isVisible();
        a.r(parcel, 3, 4);
        parcel.writeInt(zIsVisible ? 1 : 0);
        float zIndex = getZIndex();
        a.r(parcel, 4, 4);
        parcel.writeFloat(zIndex);
        boolean fadeIn = getFadeIn();
        a.r(parcel, 5, 4);
        parcel.writeInt(fadeIn ? 1 : 0);
        float transparency = getTransparency();
        a.r(parcel, 6, 4);
        parcel.writeFloat(transparency);
        a.q(parcel, iP);
    }

    public final TileOverlayOptions zIndex(float f12) {
        this.zzcs = f12;
        return this;
    }

    @SafeParcelable.Constructor
    public TileOverlayOptions(@SafeParcelable.Param(id = 2) IBinder iBinder, @SafeParcelable.Param(id = 3) boolean z12, @SafeParcelable.Param(id = 4) float f12, @SafeParcelable.Param(id = 5) boolean z13, @SafeParcelable.Param(id = 6) float f13) {
        this.zzct = true;
        this.zzek = true;
        this.zzda = 0.0f;
        zzaf zzafVarZzk = zzag.zzk(iBinder);
        this.zzei = zzafVarZzk;
        this.zzej = zzafVarZzk == null ? null : new zzs(this);
        this.zzct = z12;
        this.zzcs = f12;
        this.zzek = z13;
        this.zzda = f13;
    }
}
