package com.aliexpress.android.globalhouyi.trigger;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Event implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<Event> CREATOR = new a();
    public final String attachKeyCode;
    private long createTimeStamp;
    public final String curPage;
    public final String curPageUrl;
    public final int domain;
    public String originUri;
    public final String param;
    public final int source;
    public boolean triggerMainProcess;
    public final String uri;

    public class a implements Parcelable.Creator<Event> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final Event createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-263759875") ? (Event) iSurgeon.surgeon$dispatch("-263759875", new Object[]{this, parcel}) : new Event(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Event[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "160359036") ? (Event[]) iSurgeon.surgeon$dispatch("160359036", new Object[]{this, Integer.valueOf(i12)}) : new Event[i12];
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static boolean a(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "964984060")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("964984060", new Object[]{Integer.valueOf(i12)})).booleanValue();
            }
            return i12 == 1 || i12 == 3;
        }

        public static String b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "332774297")) {
                return (String) iSurgeon.surgeon$dispatch("332774297", new Object[]{Integer.valueOf(i12)});
            }
            if (i12 == 1) {
                return "BroadcastSchema";
            }
            if (i12 == 2) {
                return "PageSwitch";
            }
            if (i12 != 3) {
                return null;
            }
            return "BroadcastDirectly";
        }
    }

    public Event(int i12, String str, String str2, String str3, String str4, String str5, int i13) {
        this.domain = i12;
        this.uri = str;
        this.originUri = str;
        this.param = str2;
        this.attachKeyCode = str3;
        this.curPage = str4;
        this.source = i13;
        this.curPageUrl = str5;
        this.triggerMainProcess = PopLayer.m().x();
        this.createTimeStamp = PopLayer.m().g(false);
    }

    public static boolean isDirectlyOpen(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127727611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2127727611", new Object[]{str})).booleanValue();
        }
        if (str.startsWith("poplayer")) {
            return "directly".equals(Uri.parse(str).getQueryParameter("openType"));
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002069743")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1002069743", new Object[]{this})).intValue();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667024798")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-667024798", new Object[]{this, obj})).booleanValue();
        }
        if (!(obj instanceof Event)) {
            return super.equals(obj);
        }
        Event event = (Event) obj;
        int i12 = event.source;
        int i13 = this.source;
        if (i12 != i13 || b.a(i13)) {
            return super.equals(obj);
        }
        return t30.k.b(this.uri, event.uri) && t30.k.b(this.attachKeyCode, event.attachKeyCode) && t30.k.b(this.curPage, event.curPage) && t30.k.b(this.curPageUrl, event.curPageUrl);
    }

    public long getCreateTimeStamp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "727273841") ? ((Long) iSurgeon.surgeon$dispatch("727273841", new Object[]{this})).longValue() : this.createTimeStamp;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908743947")) {
            return (String) iSurgeon.surgeon$dispatch("1908743947", new Object[]{this});
        }
        try {
            return "{domain: " + this.domain + ", uri: " + this.uri + ", param: " + this.param + ", keyCode: " + this.attachKeyCode + ", source: " + b.b(this.source) + "}";
        } catch (Throwable th2) {
            t30.f.h("Event.toString.error", th2);
            return "_event:" + this.uri;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974746692")) {
            iSurgeon.surgeon$dispatch("-1974746692", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeInt(this.domain);
        parcel.writeString(this.uri);
        parcel.writeString(this.param);
        parcel.writeInt(this.source);
        parcel.writeString(this.attachKeyCode);
        parcel.writeString(this.curPage);
        parcel.writeString(this.curPageUrl);
        parcel.writeString(this.originUri);
        parcel.writeByte(this.triggerMainProcess ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.createTimeStamp);
    }

    public Event(Parcel parcel) {
        this.domain = parcel.readInt();
        this.uri = parcel.readString();
        this.param = parcel.readString();
        this.source = parcel.readInt();
        this.attachKeyCode = parcel.readString();
        this.curPage = parcel.readString();
        this.curPageUrl = parcel.readString();
        this.originUri = parcel.readString();
        this.triggerMainProcess = parcel.readByte() != 0;
        this.createTimeStamp = parcel.readLong();
    }
}
