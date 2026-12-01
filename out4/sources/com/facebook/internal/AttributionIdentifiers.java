package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.FacebookException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AttributionIdentifiers {

    @JvmField
    @Nullable
    public static AttributionIdentifiers f;

    @Nullable
    public String a;
    public long b;

    @Nullable
    public String c;

    @Nullable
    public String d;
    public boolean e;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/internal/AttributionIdentifiers$GoogleAdInfo;", "Landroid/os/IInterface;", "Landroid/os/IBinder;", "binder", "<init>", "(Landroid/os/IBinder;)V", "asBinder", "()Landroid/os/IBinder;", "", "getAdvertiserId", "()Ljava/lang/String;", "advertiserId", "", "isTrackingLimited", "()Z", "Companion", "a", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class GoogleAdInfo implements IInterface {

        @NotNull
        public final IBinder a;

        public GoogleAdInfo(@NotNull IBinder iBinder) {
            kotlin.jvm.internal.i.f(iBinder, "binder");
            this.a = iBinder;
        }

        @Override // android.os.IInterface
        @NotNull
        public IBinder asBinder() {
            return this.a;
        }

        @Nullable
        public final String getAdvertiserId() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.i.e(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            kotlin.jvm.internal.i.e(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean isTrackingLimited() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.i.e(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            kotlin.jvm.internal.i.e(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static final class a {
        /* JADX WARN: Code duplicated, block: B:104:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:111:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:26:0x0080  */
        /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:43:0x00dd A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0112 A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0121 A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0129 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:5:0x0016  */
        /* JADX WARN: Code duplicated, block: B:60:0x012b A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:62:0x013b A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0149  */
        /* JADX WARN: Code duplicated, block: B:67:0x014b A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0155 A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0159 A[Catch: all -> 0x00f3, Exception -> 0x00f6, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0162 A[Catch: all -> 0x00f3, Exception -> 0x00f6, TRY_LEAVE, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:76:0x0176  */
        /* JADX WARN: Code duplicated, block: B:77:0x0177 A[Catch: all -> 0x01a6, Exception -> 0x01a8, TryCatch #2 {all -> 0x01a6, blocks: (B:74:0x0170, B:77:0x0177, B:80:0x018d, B:82:0x0193, B:90:0x01b6, B:97:0x01cd), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:90:0x01b6 A[Catch: all -> 0x01a6, Exception -> 0x01a8, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01a6, blocks: (B:74:0x0170, B:77:0x0177, B:80:0x018d, B:82:0x0193, B:90:0x01b6, B:97:0x01cd), top: B:108:0x00cf }] */
        /* JADX WARN: Code duplicated, block: B:93:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:95:0x01c5 A[Catch: all -> 0x00f3, Exception -> 0x00f6, TRY_ENTER, TryCatch #8 {Exception -> 0x00f6, all -> 0x00f3, blocks: (B:41:0x00cf, B:43:0x00dd, B:45:0x00e1, B:53:0x00f8, B:55:0x0112, B:57:0x0121, B:64:0x0143, B:69:0x0155, B:71:0x0159, B:72:0x0162, B:67:0x014b, B:60:0x012b, B:62:0x013b, B:95:0x01c5, B:96:0x01cc), top: B:108:0x00cf }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v2, types: [android.database.Cursor] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @JvmStatic
        @Nullable
        public static AttributionIdentifiers a(@NotNull Context context) throws Throwable {
            AttributionIdentifiers attributionIdentifiers;
            Cursor cursorQuery;
            AttributionIdentifiers attributionIdentifiers2;
            String[] strArr;
            ProviderInfo providerInfoResolveContentProvider;
            ProviderInfo providerInfoResolveContentProvider2;
            Uri uri;
            String str;
            Uri uri2;
            PackageManager packageManager;
            String installerPackageName;
            int columnIndex;
            int columnIndex2;
            String str2;
            Method methodS;
            Object objV;
            kotlin.jvm.internal.i.f(context, "context");
            ?? r6 = 0;
            try {
                if (!b(context) || (methodS = p0.s("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objV = p0.v(null, methodS, context)) == null) {
                    attributionIdentifiers = null;
                } else {
                    Method methodR = p0.r(objV.getClass(), "getId", new Class[0]);
                    Method methodR2 = p0.r(objV.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                    if (methodR == null || methodR2 == null) {
                        attributionIdentifiers = null;
                    } else {
                        attributionIdentifiers = new AttributionIdentifiers();
                        attributionIdentifiers.a = (String) p0.v(objV, methodR, new Object[0]);
                        Boolean bool = (Boolean) p0.v(objV, methodR2, new Object[0]);
                        attributionIdentifiers.e = bool == null ? false : bool.booleanValue();
                    }
                }
            } catch (Exception unused) {
                p0 p0Var = p0.a;
                com.facebook.p pVar = com.facebook.p.a;
            }
            if (attributionIdentifiers == null) {
                if (b(context)) {
                    b bVar = new b();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (context.bindService(intent, bVar, 1)) {
                            try {
                                try {
                                    GoogleAdInfo googleAdInfo = new GoogleAdInfo(bVar.a());
                                    AttributionIdentifiers attributionIdentifiers3 = new AttributionIdentifiers();
                                    attributionIdentifiers3.a = googleAdInfo.getAdvertiserId();
                                    attributionIdentifiers3.e = googleAdInfo.isTrackingLimited();
                                    context.unbindService(bVar);
                                    attributionIdentifiers = attributionIdentifiers3;
                                } catch (Exception unused2) {
                                    p0 p0Var2 = p0.a;
                                    com.facebook.p pVar2 = com.facebook.p.a;
                                    context.unbindService(bVar);
                                    attributionIdentifiers = null;
                                    if (attributionIdentifiers == null) {
                                        attributionIdentifiers = new AttributionIdentifiers();
                                    }
                                    try {
                                        if (!kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                                            throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
                                        }
                                        attributionIdentifiers2 = AttributionIdentifiers.f;
                                        if (attributionIdentifiers2 == null) {
                                        }
                                        strArr = new String[]{"aid", "androidid", "limit_tracking"};
                                        providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                                        providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                                        if (providerInfoResolveContentProvider != null) {
                                            HashSet<String> hashSet = l.a;
                                            str2 = providerInfoResolveContentProvider.packageName;
                                            kotlin.jvm.internal.i.e(str2, "contentProviderInfo.packageName");
                                            if (l.a(context, str2)) {
                                                uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                                            } else {
                                                if (providerInfoResolveContentProvider2 != null) {
                                                    HashSet<String> hashSet2 = l.a;
                                                    str = providerInfoResolveContentProvider2.packageName;
                                                    kotlin.jvm.internal.i.e(str, "wakizashiProviderInfo.packageName");
                                                    if (l.a(context, str)) {
                                                        uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                                    }
                                                }
                                                uri = null;
                                            }
                                            uri = uri2;
                                        } else {
                                            if (providerInfoResolveContentProvider2 != null) {
                                                HashSet<String> hashSet3 = l.a;
                                                str = providerInfoResolveContentProvider2.packageName;
                                                kotlin.jvm.internal.i.e(str, "wakizashiProviderInfo.packageName");
                                                if (l.a(context, str)) {
                                                    uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                                    uri = uri2;
                                                }
                                            }
                                            uri = null;
                                        }
                                        packageManager = context.getPackageManager();
                                        if (packageManager == null) {
                                            installerPackageName = null;
                                        } else {
                                            installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
                                        }
                                        if (installerPackageName != null) {
                                            attributionIdentifiers.d = installerPackageName;
                                        }
                                        if (uri == null) {
                                            attributionIdentifiers.b = System.currentTimeMillis();
                                            AttributionIdentifiers.f = attributionIdentifiers;
                                        } else {
                                            cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                                            if (cursorQuery == null) {
                                                try {
                                                    if (cursorQuery.moveToFirst()) {
                                                        int columnIndex3 = cursorQuery.getColumnIndex("aid");
                                                        columnIndex = cursorQuery.getColumnIndex("androidid");
                                                        columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                                                        attributionIdentifiers.c = cursorQuery.getString(columnIndex3);
                                                        if (columnIndex > 0) {
                                                            attributionIdentifiers.a = cursorQuery.getString(columnIndex);
                                                            attributionIdentifiers.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                                                        }
                                                        cursorQuery.close();
                                                        attributionIdentifiers.b = System.currentTimeMillis();
                                                        AttributionIdentifiers.f = attributionIdentifiers;
                                                    } else {
                                                        attributionIdentifiers.b = System.currentTimeMillis();
                                                        AttributionIdentifiers.f = attributionIdentifiers;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    p0 p0Var3 = p0.a;
                                                    kotlin.jvm.internal.i.l(e, "Caught unexpected exception in getAttributionId(): ");
                                                    com.facebook.p pVar3 = com.facebook.p.a;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    return null;
                                                }
                                            } else {
                                                attributionIdentifiers.b = System.currentTimeMillis();
                                                AttributionIdentifiers.f = attributionIdentifiers;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                            }
                                        }
                                        return attributionIdentifiers;
                                    } catch (Throwable th) {
                                        th = th;
                                        r6 = context;
                                        if (r6 != 0) {
                                            r6.close();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                context.unbindService(bVar);
                                throw th2;
                            }
                        } else {
                            attributionIdentifiers = null;
                        }
                    } catch (SecurityException unused3) {
                    }
                } else {
                    attributionIdentifiers = null;
                }
                if (attributionIdentifiers == null) {
                    attributionIdentifiers = new AttributionIdentifiers();
                }
            }
            try {
                if (!kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                    throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
                }
                attributionIdentifiers2 = AttributionIdentifiers.f;
                if (attributionIdentifiers2 == null && System.currentTimeMillis() - attributionIdentifiers2.b < 3600000) {
                    return attributionIdentifiers2;
                }
                strArr = new String[]{"aid", "androidid", "limit_tracking"};
                providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                if (providerInfoResolveContentProvider != null) {
                    HashSet<String> hashSet4 = l.a;
                    str2 = providerInfoResolveContentProvider.packageName;
                    kotlin.jvm.internal.i.e(str2, "contentProviderInfo.packageName");
                    if (l.a(context, str2)) {
                        uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            HashSet<String> hashSet5 = l.a;
                            str = providerInfoResolveContentProvider2.packageName;
                            kotlin.jvm.internal.i.e(str, "wakizashiProviderInfo.packageName");
                            if (l.a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            }
                        }
                        uri = null;
                    }
                    uri = uri2;
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        HashSet<String> hashSet6 = l.a;
                        str = providerInfoResolveContentProvider2.packageName;
                        kotlin.jvm.internal.i.e(str, "wakizashiProviderInfo.packageName");
                        if (l.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = uri2;
                        }
                    }
                    uri = null;
                }
                packageManager = context.getPackageManager();
                if (packageManager == null) {
                    installerPackageName = null;
                } else {
                    installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
                }
                if (installerPackageName != null) {
                    attributionIdentifiers.d = installerPackageName;
                }
                if (uri == null) {
                    attributionIdentifiers.b = System.currentTimeMillis();
                    AttributionIdentifiers.f = attributionIdentifiers;
                } else {
                    cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                    if (cursorQuery == null) {
                        attributionIdentifiers.b = System.currentTimeMillis();
                        AttributionIdentifiers.f = attributionIdentifiers;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } else if (cursorQuery.moveToFirst()) {
                        attributionIdentifiers.b = System.currentTimeMillis();
                        AttributionIdentifiers.f = attributionIdentifiers;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } else {
                        int columnIndex4 = cursorQuery.getColumnIndex("aid");
                        columnIndex = cursorQuery.getColumnIndex("androidid");
                        columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                        attributionIdentifiers.c = cursorQuery.getString(columnIndex4);
                        if (columnIndex > 0 && columnIndex2 > 0 && attributionIdentifiers.a() == null) {
                            attributionIdentifiers.a = cursorQuery.getString(columnIndex);
                            attributionIdentifiers.e = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                        }
                        cursorQuery.close();
                        attributionIdentifiers.b = System.currentTimeMillis();
                        AttributionIdentifiers.f = attributionIdentifiers;
                    }
                }
                return attributionIdentifiers;
            } catch (Exception e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (r6 != 0) {
                    r6.close();
                }
                throw th;
            }
        }

        public static boolean b(Context context) {
            Method methodS = p0.s("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (methodS != null) {
                Object objV = p0.v(null, methodS, context);
                if ((objV instanceof Integer) && kotlin.jvm.internal.i.a(objV, 0)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class b implements ServiceConnection {

        @NotNull
        public final AtomicBoolean a = new AtomicBoolean(false);

        @NotNull
        public final LinkedBlockingDeque b = new LinkedBlockingDeque();

        @NotNull
        public final IBinder a() throws InterruptedException {
            if (this.a.compareAndSet(true, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            Object objTake = this.b.take();
            kotlin.jvm.internal.i.e(objTake, "queue.take()");
            return (IBinder) objTake;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(@Nullable ComponentName componentName, @Nullable IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.b.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(@Nullable ComponentName componentName) {
        }
    }

    @Nullable
    public final String a() {
        if (com.facebook.p.r.get() && com.facebook.d0.b()) {
            return this.a;
        }
        return null;
    }
}
