package com.alibaba.analytics;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface IAnalytics extends IInterface {

    public static abstract class Stub extends Binder implements IAnalytics {
        static final int TRANSACTION_alarm_checkSampled = 39;
        static final int TRANSACTION_alarm_commitFail1 = 42;
        static final int TRANSACTION_alarm_commitFail2 = 43;
        static final int TRANSACTION_alarm_commitSuccess1 = 40;
        static final int TRANSACTION_alarm_commitSuccess2 = 41;
        static final int TRANSACTION_alarm_enableOfflineAgg = 54;
        static final int TRANSACTION_alarm_setSampling = 38;
        static final int TRANSACTION_alarm_setStatisticsInterval = 37;
        static final int TRANSACTION_counter_checkSampled = 30;
        static final int TRANSACTION_counter_commit1 = 31;
        static final int TRANSACTION_counter_commit2 = 32;
        static final int TRANSACTION_counter_setSampling = 29;
        static final int TRANSACTION_counter_setStatisticsInterval = 28;
        static final int TRANSACTION_destroy = 18;
        static final int TRANSACTION_disableNetworkStatusChecker = 9;
        static final int TRANSACTION_dispatchLocalHits = 10;
        static final int TRANSACTION_enableLog = 14;
        static final int TRANSACTION_getValue = 12;
        static final int TRANSACTION_init = 13;
        static final int TRANSACTION_initUT = 1;
        static final int TRANSACTION_offlinecounter_checkSampled = 35;
        static final int TRANSACTION_offlinecounter_commit = 36;
        static final int TRANSACTION_offlinecounter_setSampling = 34;
        static final int TRANSACTION_offlinecounter_setStatisticsInterval = 33;
        static final int TRANSACTION_onBackground = 59;
        static final int TRANSACTION_onForeground = 60;
        static final int TRANSACTION_register1 = 23;
        static final int TRANSACTION_register2 = 24;
        static final int TRANSACTION_register3 = 25;
        static final int TRANSACTION_register4 = 26;
        static final int TRANSACTION_removeGlobalProperty = 57;
        static final int TRANSACTION_saveCacheDataToLocal = 11;
        static final int TRANSACTION_selfCheck = 55;
        static final int TRANSACTION_sessionTimeout = 58;
        static final int TRANSACTION_setAppVersion = 3;
        static final int TRANSACTION_setChannel = 4;
        static final int TRANSACTION_setGlobalProperty = 56;
        static final int TRANSACTION_setRequestAuthInfo = 15;
        static final int TRANSACTION_setSampling = 20;
        static final int TRANSACTION_setSessionProperties = 6;
        static final int TRANSACTION_setStatisticsInterval1 = 21;
        static final int TRANSACTION_setStatisticsInterval2 = 22;
        static final int TRANSACTION_startMainProcess = 61;
        static final int TRANSACTION_stat_begin = 44;
        static final int TRANSACTION_stat_checkSampled = 48;
        static final int TRANSACTION_stat_commit1 = 49;
        static final int TRANSACTION_stat_commit2 = 50;
        static final int TRANSACTION_stat_commit3 = 51;
        static final int TRANSACTION_stat_end = 45;
        static final int TRANSACTION_stat_setSampling = 47;
        static final int TRANSACTION_stat_setStatisticsInterval = 46;
        static final int TRANSACTION_transaction_begin = 52;
        static final int TRANSACTION_transaction_end = 53;
        static final int TRANSACTION_transferLog = 8;
        static final int TRANSACTION_triggerUpload = 19;
        static final int TRANSACTION_turnOffRealTimeDebug = 17;
        static final int TRANSACTION_turnOnDebug = 7;
        static final int TRANSACTION_turnOnRealTimeDebug = 16;
        static final int TRANSACTION_updateMeasure = 27;
        static final int TRANSACTION_updateSessionProperties = 5;
        static final int TRANSACTION_updateUserAccount = 2;

        public static class Proxy implements IAnalytics {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final IBinder f8882a;

            public Proxy(IBinder iBinder) {
                this.f8882a = iBinder;
            }

            @Override // com.alibaba.analytics.IAnalytics
            public boolean alarm_checkSampled(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(39, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void alarm_commitFail1(String str, String str2, String str3, String str4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    this.f8882a.transact(Stub.TRANSACTION_alarm_commitFail1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void alarm_commitFail2(String str, String str2, String str3, String str4, String str5) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    this.f8882a.transact(Stub.TRANSACTION_alarm_commitFail2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void alarm_commitSuccess1(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(Stub.TRANSACTION_alarm_commitSuccess1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void alarm_commitSuccess2(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f8882a.transact(Stub.TRANSACTION_alarm_commitSuccess2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void alarm_setSampling(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_alarm_setSampling, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void alarm_setStatisticsInterval(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_alarm_setStatisticsInterval, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8882a;
            }

            @Override // com.alibaba.analytics.IAnalytics
            public boolean counter_checkSampled(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void counter_commit1(String str, String str2, double d10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeDouble(d10);
                    this.f8882a.transact(Stub.TRANSACTION_counter_commit1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void counter_commit2(String str, String str2, String str3, double d10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeDouble(d10);
                    this.f8882a.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void counter_setSampling(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_counter_setSampling, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void counter_setStatisticsInterval(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_counter_setStatisticsInterval, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void destroy() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void dispatchLocalHits() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void enableLog(boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8882a.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.alibaba.analytics.IAnalytics";
            }

            @Override // com.alibaba.analytics.IAnalytics
            public String getValue(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f8882a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void init() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void initUT() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public boolean offlinecounter_checkSampled(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(Stub.TRANSACTION_offlinecounter_checkSampled, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void offlinecounter_commit(String str, String str2, double d10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeDouble(d10);
                    this.f8882a.transact(Stub.TRANSACTION_offlinecounter_commit, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void offlinecounter_setSampling(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_offlinecounter_setSampling, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void offlinecounter_setStatisticsInterval(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_offlinecounter_setStatisticsInterval, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void onBackground() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(Stub.TRANSACTION_onBackground, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void onForeground() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(Stub.TRANSACTION_onForeground, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void register1(String str, String str2, MeasureSet measureSet) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f8882a.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void register2(String str, String str2, MeasureSet measureSet, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8882a.transact(Stub.TRANSACTION_register2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void register3(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (dimensionSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f8882a.transact(Stub.TRANSACTION_register3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void register4(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (dimensionSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8882a.transact(Stub.TRANSACTION_register4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void removeGlobalProperty(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f8882a.transact(Stub.TRANSACTION_removeGlobalProperty, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void saveCacheDataToLocal() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public String selfCheck(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f8882a.transact(Stub.TRANSACTION_selfCheck, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void sessionTimeout() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(Stub.TRANSACTION_sessionTimeout, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setAppVersion(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f8882a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setChannel(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f8882a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setGlobalProperty(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(Stub.TRANSACTION_setGlobalProperty, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setRequestAuthInfo(boolean z10, boolean z11, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setSampling(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setSessionProperties(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f8882a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setStatisticsInterval1(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void setStatisticsInterval2(int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8882a.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void startMainProcess(long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeLong(j10);
                    this.f8882a.transact(Stub.TRANSACTION_startMainProcess, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_begin(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f8882a.transact(Stub.TRANSACTION_stat_begin, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public boolean stat_checkSampled(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f8882a.transact(Stub.TRANSACTION_stat_checkSampled, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_commit1(String str, String str2, double d10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeDouble(d10);
                    this.f8882a.transact(Stub.TRANSACTION_stat_commit1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_commit2(String str, String str2, DimensionValueSet dimensionValueSet, double d10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (dimensionValueSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionValueSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeDouble(d10);
                    this.f8882a.transact(50, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_commit3(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (dimensionValueSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionValueSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (measureValueSet != null) {
                        parcelObtain.writeInt(1);
                        measureValueSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f8882a.transact(Stub.TRANSACTION_stat_commit3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_end(String str, String str2, String str3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f8882a.transact(Stub.TRANSACTION_stat_end, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_setSampling(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_stat_setSampling, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void stat_setStatisticsInterval(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(i10);
                    this.f8882a.transact(Stub.TRANSACTION_stat_setStatisticsInterval, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void transaction_begin(Transaction transaction, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    if (transaction != null) {
                        parcelObtain.writeInt(1);
                        transaction.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    this.f8882a.transact(Stub.TRANSACTION_transaction_begin, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void transaction_end(Transaction transaction, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    if (transaction != null) {
                        parcelObtain.writeInt(1);
                        transaction.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    this.f8882a.transact(Stub.TRANSACTION_transaction_end, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void transferLog(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f8882a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void triggerUpload() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(Stub.TRANSACTION_triggerUpload, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void turnOffRealTimeDebug() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void turnOnDebug() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f8882a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void turnOnRealTimeDebug(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f8882a.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void updateMeasure(String str, String str2, String str3, double d10, double d11, double d12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeDouble(d10);
                    parcelObtain.writeDouble(d11);
                    parcelObtain.writeDouble(d12);
                    this.f8882a.transact(Stub.TRANSACTION_updateMeasure, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void updateSessionProperties(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f8882a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.IAnalytics
            public void updateUserAccount(String str, String str2, String str3, String str4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    this.f8882a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.alibaba.analytics.IAnalytics");
        }

        public static IAnalytics asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.alibaba.analytics.IAnalytics");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAnalytics)) ? new Proxy(iBinder) : (IAnalytics) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1598968902) {
                parcel2.writeString("com.alibaba.analytics.IAnalytics");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    initUT();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    updateUserAccount(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    setAppVersion(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    setChannel(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    updateSessionProperties(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    setSessionProperties(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    turnOnDebug();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    transferLog(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                default:
                    switch (i10) {
                        case 10:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            dispatchLocalHits();
                            parcel2.writeNoException();
                            return true;
                        case 11:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            saveCacheDataToLocal();
                            parcel2.writeNoException();
                            return true;
                        case 12:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            String value = getValue(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(value);
                            return true;
                        case 13:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            init();
                            parcel2.writeNoException();
                            return true;
                        case 14:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            enableLog(parcel.readInt() != 0);
                            parcel2.writeNoException();
                            return true;
                        case 15:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            setRequestAuthInfo(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 16:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            turnOnRealTimeDebug(parcel.readHashMap(getClass().getClassLoader()));
                            parcel2.writeNoException();
                            return true;
                        case 17:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            turnOffRealTimeDebug();
                            parcel2.writeNoException();
                            return true;
                        case 18:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            destroy();
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_triggerUpload /* 19 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            triggerUpload();
                            parcel2.writeNoException();
                            return true;
                        case 20:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            setSampling(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 21:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            setStatisticsInterval1(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 22:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            setStatisticsInterval2(parcel.readInt(), parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 23:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            register1(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (MeasureSet) MeasureSet.CREATOR.createFromParcel(parcel) : null);
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_register2 /* 24 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            register2(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (MeasureSet) MeasureSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_register3 /* 25 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            register3(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (MeasureSet) MeasureSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (DimensionSet) DimensionSet.CREATOR.createFromParcel(parcel) : null);
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_register4 /* 26 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            register4(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (MeasureSet) MeasureSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (DimensionSet) DimensionSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_updateMeasure /* 27 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            updateMeasure(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_counter_setStatisticsInterval /* 28 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            counter_setStatisticsInterval(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_counter_setSampling /* 29 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            counter_setSampling(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 30:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zCounter_checkSampled = counter_checkSampled(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zCounter_checkSampled ? 1 : 0);
                            return true;
                        case TRANSACTION_counter_commit1 /* 31 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            counter_commit1(parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 32:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            counter_commit2(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_offlinecounter_setStatisticsInterval /* 33 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            offlinecounter_setStatisticsInterval(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_offlinecounter_setSampling /* 34 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            offlinecounter_setSampling(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_offlinecounter_checkSampled /* 35 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zOfflinecounter_checkSampled = offlinecounter_checkSampled(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zOfflinecounter_checkSampled ? 1 : 0);
                            return true;
                        case TRANSACTION_offlinecounter_commit /* 36 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            offlinecounter_commit(parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_alarm_setStatisticsInterval /* 37 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            alarm_setStatisticsInterval(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_alarm_setSampling /* 38 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            alarm_setSampling(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 39:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zAlarm_checkSampled = alarm_checkSampled(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zAlarm_checkSampled ? 1 : 0);
                            return true;
                        case TRANSACTION_alarm_commitSuccess1 /* 40 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            alarm_commitSuccess1(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_alarm_commitSuccess2 /* 41 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            alarm_commitSuccess2(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_alarm_commitFail1 /* 42 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            alarm_commitFail1(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_alarm_commitFail2 /* 43 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            alarm_commitFail2(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stat_begin /* 44 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_begin(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stat_end /* 45 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_end(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stat_setStatisticsInterval /* 46 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_setStatisticsInterval(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stat_setSampling /* 47 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_setSampling(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stat_checkSampled /* 48 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zStat_checkSampled = stat_checkSampled(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zStat_checkSampled ? 1 : 0);
                            return true;
                        case TRANSACTION_stat_commit1 /* 49 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_commit1(parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 50:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_commit2(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (DimensionValueSet) DimensionValueSet.CREATOR.createFromParcel(parcel) : null, parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_stat_commit3 /* 51 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            stat_commit3(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? (DimensionValueSet) DimensionValueSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (MeasureValueSet) MeasureValueSet.CREATOR.createFromParcel(parcel) : null);
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_transaction_begin /* 52 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            transaction_begin(parcel.readInt() != 0 ? (Transaction) Transaction.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case TRANSACTION_transaction_end /* 53 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            transaction_end(parcel.readInt() != 0 ? (Transaction) Transaction.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        default:
                            switch (i10) {
                                case TRANSACTION_selfCheck /* 55 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    String strSelfCheck = selfCheck(parcel.readString());
                                    parcel2.writeNoException();
                                    parcel2.writeString(strSelfCheck);
                                    return true;
                                case TRANSACTION_setGlobalProperty /* 56 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    setGlobalProperty(parcel.readString(), parcel.readString());
                                    parcel2.writeNoException();
                                    return true;
                                case TRANSACTION_removeGlobalProperty /* 57 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    removeGlobalProperty(parcel.readString());
                                    parcel2.writeNoException();
                                    return true;
                                case TRANSACTION_sessionTimeout /* 58 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    sessionTimeout();
                                    parcel2.writeNoException();
                                    return true;
                                case TRANSACTION_onBackground /* 59 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    onBackground();
                                    parcel2.writeNoException();
                                    return true;
                                case TRANSACTION_onForeground /* 60 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    onForeground();
                                    parcel2.writeNoException();
                                    return true;
                                case TRANSACTION_startMainProcess /* 61 */:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    startMainProcess(parcel.readLong());
                                    parcel2.writeNoException();
                                    return true;
                                default:
                                    return super.onTransact(i10, parcel, parcel2, i11);
                            }
                    }
            }
        }
    }

    boolean alarm_checkSampled(String str, String str2) throws RemoteException;

    void alarm_commitFail1(String str, String str2, String str3, String str4) throws RemoteException;

    void alarm_commitFail2(String str, String str2, String str3, String str4, String str5) throws RemoteException;

    void alarm_commitSuccess1(String str, String str2) throws RemoteException;

    void alarm_commitSuccess2(String str, String str2, String str3) throws RemoteException;

    void alarm_setSampling(int i10) throws RemoteException;

    void alarm_setStatisticsInterval(int i10) throws RemoteException;

    boolean counter_checkSampled(String str, String str2) throws RemoteException;

    void counter_commit1(String str, String str2, double d10) throws RemoteException;

    void counter_commit2(String str, String str2, String str3, double d10) throws RemoteException;

    void counter_setSampling(int i10) throws RemoteException;

    void counter_setStatisticsInterval(int i10) throws RemoteException;

    void destroy() throws RemoteException;

    void dispatchLocalHits() throws RemoteException;

    void enableLog(boolean z10) throws RemoteException;

    String getValue(String str) throws RemoteException;

    void init() throws RemoteException;

    void initUT() throws RemoteException;

    boolean offlinecounter_checkSampled(String str, String str2) throws RemoteException;

    void offlinecounter_commit(String str, String str2, double d10) throws RemoteException;

    void offlinecounter_setSampling(int i10) throws RemoteException;

    void offlinecounter_setStatisticsInterval(int i10) throws RemoteException;

    void onBackground() throws RemoteException;

    void onForeground() throws RemoteException;

    void register1(String str, String str2, MeasureSet measureSet) throws RemoteException;

    void register2(String str, String str2, MeasureSet measureSet, boolean z10) throws RemoteException;

    void register3(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) throws RemoteException;

    void register4(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z10) throws RemoteException;

    void removeGlobalProperty(String str) throws RemoteException;

    void saveCacheDataToLocal() throws RemoteException;

    String selfCheck(String str) throws RemoteException;

    void sessionTimeout() throws RemoteException;

    void setAppVersion(String str) throws RemoteException;

    void setChannel(String str) throws RemoteException;

    void setGlobalProperty(String str, String str2) throws RemoteException;

    void setRequestAuthInfo(boolean z10, boolean z11, String str, String str2) throws RemoteException;

    void setSampling(int i10) throws RemoteException;

    void setSessionProperties(Map map) throws RemoteException;

    void setStatisticsInterval1(int i10) throws RemoteException;

    void setStatisticsInterval2(int i10, int i11) throws RemoteException;

    void startMainProcess(long j10) throws RemoteException;

    void stat_begin(String str, String str2, String str3) throws RemoteException;

    boolean stat_checkSampled(String str, String str2) throws RemoteException;

    void stat_commit1(String str, String str2, double d10) throws RemoteException;

    void stat_commit2(String str, String str2, DimensionValueSet dimensionValueSet, double d10) throws RemoteException;

    void stat_commit3(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) throws RemoteException;

    void stat_end(String str, String str2, String str3) throws RemoteException;

    void stat_setSampling(int i10) throws RemoteException;

    void stat_setStatisticsInterval(int i10) throws RemoteException;

    void transaction_begin(Transaction transaction, String str) throws RemoteException;

    void transaction_end(Transaction transaction, String str) throws RemoteException;

    void transferLog(Map map) throws RemoteException;

    void triggerUpload() throws RemoteException;

    void turnOffRealTimeDebug() throws RemoteException;

    void turnOnDebug() throws RemoteException;

    void turnOnRealTimeDebug(Map map) throws RemoteException;

    void updateMeasure(String str, String str2, String str3, double d10, double d11, double d12) throws RemoteException;

    void updateSessionProperties(Map map) throws RemoteException;

    void updateUserAccount(String str, String str2, String str3, String str4) throws RemoteException;
}
