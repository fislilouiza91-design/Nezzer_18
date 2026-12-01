package com.aliexpress.android.aeflash.safemode.startup;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class StartupContext implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<StartupContext> CREATOR = new a();
    public final Intent intent;
    public final String launchSource;
    public final String packageName;
    public final String processName;
    public final String referrer;

    public class a implements Parcelable.Creator<StartupContext> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final StartupContext createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-760236066") ? (StartupContext) iSurgeon.surgeon$dispatch("-760236066", new Object[]{this, parcel}) : new StartupContext(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final StartupContext[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1946011655") ? (StartupContext[]) iSurgeon.surgeon$dispatch("-1946011655", new Object[]{this, Integer.valueOf(i12)}) : new StartupContext[i12];
        }
    }

    public StartupContext(String str, String str2, String str3, Intent intent) {
        this.packageName = str;
        this.processName = str2;
        this.referrer = str3;
        this.intent = intent;
        this.launchSource = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833991649")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1833991649", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean isLaunchFromActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138154655")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-138154655", new Object[]{this})).booleanValue();
        }
        return this.launchSource == null;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832417881")) {
            return (String) iSurgeon.surgeon$dispatch("832417881", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("StartupContext{packageName='");
        sb2.append(this.packageName);
        sb2.append("', processName='");
        sb2.append(this.processName);
        sb2.append("', referrer='");
        sb2.append(this.referrer);
        sb2.append("', intent=");
        sb2.append(this.intent);
        sb2.append(", launchSource='");
        return a0.b(sb2, this.launchSource, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505600758")) {
            iSurgeon.surgeon$dispatch("-505600758", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeString(this.packageName);
        parcel.writeString(this.processName);
        parcel.writeString(this.referrer);
        parcel.writeParcelable(this.intent, i12);
        parcel.writeString(this.launchSource);
    }

    public StartupContext(String str) {
        this.packageName = null;
        this.processName = null;
        this.referrer = null;
        this.intent = null;
        this.launchSource = str;
    }

    public StartupContext(Parcel parcel) {
        this.packageName = parcel.readString();
        this.processName = parcel.readString();
        this.referrer = parcel.readString();
        this.intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.launchSource = parcel.readString();
    }
}
