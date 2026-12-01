package com.aliexpress.component.countrypicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CyPrCtPickerResult implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final Parcelable.Creator<CyPrCtPickerResult> CREATOR = new a();
    public static int NAV_TO_CITY = 2;
    public static int NAV_TO_COUNTRY = 0;
    public static int NAV_TO_PROVINCE = 1;
    public String cityId;
    public String cityName;
    public String countryId;
    public String countryName;
    public boolean isHasCity;
    public boolean isHasProvince;
    public String provinceId;
    public String provinceName;

    public static final class a implements Parcelable.Creator<CyPrCtPickerResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final CyPrCtPickerResult createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-154109356") ? (CyPrCtPickerResult) iSurgeon.surgeon$dispatch("-154109356", new Object[]{this, parcel}) : new CyPrCtPickerResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final CyPrCtPickerResult[] newArray(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "322898847") ? (CyPrCtPickerResult[]) iSurgeon.surgeon$dispatch("322898847", new Object[]{this, Integer.valueOf(i)}) : new CyPrCtPickerResult[i];
        }
    }

    public CyPrCtPickerResult() {
    }

    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83637769")) {
            iSurgeon.surgeon$dispatch("-83637769", new Object[]{this});
        } else {
            clearProvince();
            clearCity();
        }
    }

    public void clearCity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-487801972")) {
            iSurgeon.surgeon$dispatch("-487801972", new Object[]{this});
            return;
        }
        this.cityName = InitSecurityBridge.BLANK_STRING;
        this.isHasCity = false;
        this.cityId = InitSecurityBridge.BLANK_STRING;
    }

    public void clearProvince() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836921689")) {
            iSurgeon.surgeon$dispatch("-836921689", new Object[]{this});
            return;
        }
        this.provinceId = InitSecurityBridge.BLANK_STRING;
        this.provinceName = InitSecurityBridge.BLANK_STRING;
        this.isHasProvince = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895457548")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-895457548", new Object[]{this})).intValue();
        }
        return 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242571863")) {
            iSurgeon.surgeon$dispatch("1242571863", new Object[]{this, parcel, Integer.valueOf(i)});
            return;
        }
        parcel.writeString(this.countryId);
        parcel.writeString(this.countryName);
        parcel.writeString(this.provinceId);
        parcel.writeString(this.provinceName);
        parcel.writeString(this.cityName);
        parcel.writeInt(this.isHasProvince ? 1 : 0);
        parcel.writeInt(this.isHasCity ? 1 : 0);
        parcel.writeString(this.cityId);
    }

    public CyPrCtPickerResult(Parcel parcel) {
        this.countryId = parcel.readString();
        this.countryName = parcel.readString();
        this.provinceId = parcel.readString();
        this.provinceName = parcel.readString();
        this.cityName = parcel.readString();
        this.isHasProvince = parcel.readInt() == 1;
        this.isHasCity = parcel.readInt() == 1;
        this.cityId = parcel.readString();
    }
}
