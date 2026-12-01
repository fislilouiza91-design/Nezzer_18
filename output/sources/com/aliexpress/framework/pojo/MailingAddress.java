package com.aliexpress.framework.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MailingAddress implements Serializable, Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ADDRESS_STATUS_ERROR = "ERROR";
    public static final String ADDRESS_STATUS_NORMAL = "NORMAL";
    public static final String ADDRESS_TYPE_NORMAL = "residential";
    public static final String ADDRESS_TYPE_SELF_PICK_UP = "self_pick_up";
    public static final Parcelable.Creator<MailingAddress> CREATOR = new Parcelable.Creator<MailingAddress>() { // from class: com.aliexpress.framework.pojo.MailingAddress.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MailingAddress createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1409414664") ? (MailingAddress) iSurgeon.surgeon$dispatch("-1409414664", new Object[]{this, parcel}) : new MailingAddress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MailingAddress[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1860550023") ? (MailingAddress[]) iSurgeon.surgeon$dispatch("-1860550023", new Object[]{this, Integer.valueOf(i12)}) : new MailingAddress[i12];
        }
    };
    public static final String NEED_UPDATE_CITY = "city";
    public static final String NEED_UPDATE_PROVINCE = "province";
    public static final String TARGET_LANG_EN = "en_US";
    public static final String TARGET_LANG_RU = "ru_RU";
    public String address;
    public String address2;

    @Nullable
    public String addressStatus;
    public String addressType;
    public String birthday;
    public String city;
    public String cityCode;
    public String contactPerson;
    public String country;
    public String countryName;
    public String cpf;

    @Nullable
    public String divisionName;
    public String encryptCpf;
    public String errorFieldName;

    @Nullable
    public String errorIcon;
    public String errorMsg;
    public String faxArea;
    public String faxCountry;
    public String faxNumber;
    public String googlePlaceId;
    public boolean hasPassportInfo;
    public long id;
    public String idNumber;
    public boolean isDefault;
    public boolean isForeigner;
    public double latitude;
    public String locale;
    public double longitude;
    public String mobileNo;
    public boolean needToForceUpdate;
    public boolean needUpdate;
    public String passportDate;
    public String passportName;
    public String passportNo;
    public String passportOrganization;
    public String phone;
    public String phoneArea;
    public String phoneCountry;
    public String phoneNumber;
    public String province;
    public String provinceCode;

    @Nullable
    public String subTitle;
    public String taxNumber;

    @Nullable
    public JSONObject tip;

    @Nullable
    public String title;
    public String type;
    public boolean useLocalAddress;
    public String zip;

    public MailingAddress() {
    }

    private boolean isNull(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566649741")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1566649741", new Object[]{this, str})).booleanValue();
        }
        return str == null || str.trim().length() == 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919956994")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-919956994", new Object[]{this})).intValue();
        }
        return 0;
    }

    public String getFaxString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872214328")) {
            return (String) iSurgeon.surgeon$dispatch("-872214328", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        if (!isNull(this.faxCountry)) {
            sb2.append(this.faxCountry);
            sb2.append("-");
        }
        if (!isNull(this.faxArea)) {
            sb2.append(this.faxArea);
            sb2.append("-");
        }
        if (!isNull(this.faxNumber)) {
            sb2.append(this.faxNumber);
        }
        return sb2.toString();
    }

    public String getPhoneString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747032551")) {
            return (String) iSurgeon.surgeon$dispatch("-747032551", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        if (!isNull(this.phoneCountry)) {
            sb2.append(this.phoneCountry);
            sb2.append("-");
        }
        if (!isNull(this.phoneArea)) {
            sb2.append(this.phoneArea);
            sb2.append("-");
        }
        if (!isNull(this.phoneNumber)) {
            sb2.append(this.phoneNumber);
        }
        return sb2.toString();
    }

    public void readFromParcel(Parcel parcel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1892555322")) {
            iSurgeon.surgeon$dispatch("-1892555322", new Object[]{this, parcel});
            return;
        }
        this.faxArea = parcel.readString();
        this.faxNumber = parcel.readString();
        this.zip = parcel.readString();
        this.phone = parcel.readString();
        this.faxCountry = parcel.readString();
        this.address2 = parcel.readString();
        this.type = parcel.readString();
        this.country = parcel.readString();
        this.countryName = parcel.readString();
        this.city = parcel.readString();
        this.cityCode = parcel.readString();
        this.id = parcel.readLong();
        this.phoneNumber = parcel.readString();
        this.address = parcel.readString();
        this.province = parcel.readString();
        this.provinceCode = parcel.readString();
        this.phoneArea = parcel.readString();
        this.phoneCountry = parcel.readString();
        this.contactPerson = parcel.readString();
        this.mobileNo = parcel.readString();
        this.cpf = parcel.readString();
        this.encryptCpf = parcel.readString();
        this.locale = parcel.readString();
        this.hasPassportInfo = parcel.readByte() != 0;
        this.passportName = parcel.readString();
        this.passportNo = parcel.readString();
        this.passportDate = parcel.readString();
        this.passportOrganization = parcel.readString();
        this.taxNumber = parcel.readString();
        this.googlePlaceId = parcel.readString();
        this.needUpdate = parcel.readByte() != 0;
        this.needToForceUpdate = parcel.readByte() != 0;
        this.errorMsg = parcel.readString();
        this.errorFieldName = parcel.readString();
        this.isDefault = parcel.readByte() != 0;
        this.addressType = parcel.readString();
        this.isForeigner = parcel.readByte() != 0;
        this.birthday = parcel.readString();
        this.idNumber = parcel.readString();
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
        this.useLocalAddress = parcel.readByte() != 0;
        this.errorIcon = parcel.readString();
        this.addressStatus = parcel.readString();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.tip = (JSONObject) parcel.readSerializable();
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
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527707789")) {
            iSurgeon.surgeon$dispatch("527707789", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.faxArea);
        parcel.writeString(this.faxNumber);
        parcel.writeString(this.zip);
        parcel.writeString(this.phone);
        parcel.writeString(this.faxCountry);
        parcel.writeString(this.address2);
        parcel.writeString(this.type);
        parcel.writeString(this.country);
        parcel.writeString(this.countryName);
        parcel.writeString(this.city);
        parcel.writeString(this.cityCode);
        parcel.writeLong(this.id);
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.address);
        parcel.writeString(this.province);
        parcel.writeString(this.provinceCode);
        parcel.writeString(this.phoneArea);
        parcel.writeString(this.phoneCountry);
        parcel.writeString(this.contactPerson);
        parcel.writeString(this.mobileNo);
        parcel.writeString(this.cpf);
        parcel.writeString(this.encryptCpf);
        parcel.writeString(this.locale);
        parcel.writeByte(this.hasPassportInfo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.passportName);
        parcel.writeString(this.passportNo);
        parcel.writeString(this.passportDate);
        parcel.writeString(this.passportOrganization);
        parcel.writeString(this.taxNumber);
        parcel.writeString(this.googlePlaceId);
        parcel.writeByte(this.needUpdate ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needToForceUpdate ? (byte) 1 : (byte) 0);
        parcel.writeString(this.errorMsg);
        parcel.writeString(this.errorFieldName);
        parcel.writeByte(this.isDefault ? (byte) 1 : (byte) 0);
        parcel.writeString(this.addressType);
        parcel.writeByte(this.isForeigner ? (byte) 1 : (byte) 0);
        parcel.writeString(this.birthday);
        parcel.writeString(this.idNumber);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeByte(this.useLocalAddress ? (byte) 1 : (byte) 0);
        parcel.writeString(this.errorIcon);
        parcel.writeString(this.addressStatus);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeSerializable(this.tip);
    }

    public MailingAddress(Parcel parcel) {
        this.faxArea = parcel.readString();
        this.faxNumber = parcel.readString();
        this.zip = parcel.readString();
        this.phone = parcel.readString();
        this.faxCountry = parcel.readString();
        this.address2 = parcel.readString();
        this.type = parcel.readString();
        this.country = parcel.readString();
        this.countryName = parcel.readString();
        this.city = parcel.readString();
        this.cityCode = parcel.readString();
        this.id = parcel.readLong();
        this.phoneNumber = parcel.readString();
        this.address = parcel.readString();
        this.province = parcel.readString();
        this.provinceCode = parcel.readString();
        this.phoneArea = parcel.readString();
        this.phoneCountry = parcel.readString();
        this.contactPerson = parcel.readString();
        this.mobileNo = parcel.readString();
        this.cpf = parcel.readString();
        this.encryptCpf = parcel.readString();
        this.locale = parcel.readString();
        this.hasPassportInfo = parcel.readByte() != 0;
        this.passportName = parcel.readString();
        this.passportNo = parcel.readString();
        this.passportDate = parcel.readString();
        this.passportOrganization = parcel.readString();
        this.taxNumber = parcel.readString();
        this.googlePlaceId = parcel.readString();
        this.needUpdate = parcel.readByte() != 0;
        this.needToForceUpdate = parcel.readByte() != 0;
        this.errorMsg = parcel.readString();
        this.errorFieldName = parcel.readString();
        this.isDefault = parcel.readByte() != 0;
        this.addressType = parcel.readString();
        this.isForeigner = parcel.readByte() != 0;
        this.birthday = parcel.readString();
        this.idNumber = parcel.readString();
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
        this.useLocalAddress = parcel.readByte() != 0;
        this.errorIcon = parcel.readString();
        this.addressStatus = parcel.readString();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.tip = (JSONObject) parcel.readSerializable();
    }
}
