package com.google.android.gms.common.data;

import android.database.AbstractWindowedCursor;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.database.CursorWrapper;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
@KeepName
@SafeParcelable.Class(creator = "DataHolderCreator", validate = true)
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = new d();
    private static final a zaf = new b(new String[0]);

    @SafeParcelable.VersionField(id = 1000)
    final int zaa;
    Bundle zab;
    int[] zac;
    int zad;
    boolean zae;

    @SafeParcelable.Field(getter = "getColumns", id = 1)
    private final String[] zag;

    @SafeParcelable.Field(getter = "getWindows", id = 2)
    private final CursorWindow[] zah;

    @SafeParcelable.Field(getter = "getStatusCode", id = 3)
    private final int zai;

    @Nullable
    @SafeParcelable.Field(getter = "getMetadata", id = 4)
    private final Bundle zaj;
    private boolean zak;

    @KeepForSdk
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f43391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f43392b;

        public /* synthetic */ a(String[] strArr) {
            g.i(strArr);
            this.f43391a = strArr;
            this.f43392b = new ArrayList();
            new HashMap();
        }
    }

    private DataHolder(a aVar, int i12, @Nullable Bundle bundle) {
        this(aVar.f43391a, zaf(aVar, -1), i12, (Bundle) null);
    }

    @NonNull
    @KeepForSdk
    public static a builder(@NonNull String[] strArr) {
        return new a(strArr);
    }

    @NonNull
    @KeepForSdk
    public static DataHolder empty(int i12) {
        return new DataHolder(zaf, i12, (Bundle) null);
    }

    private final void zae(String str, int i12) {
        Bundle bundle = this.zab;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new IllegalArgumentException("No such column: ".concat(String.valueOf(str)));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i12 < 0 || i12 >= this.zad) {
            throw new CursorIndexOutOfBoundsException(i12, this.zad);
        }
    }

    private static CursorWindow[] zaf(a aVar, int i12) {
        if (aVar.f43391a.length == 0) {
            return new CursorWindow[0];
        }
        ArrayList arrayList = aVar.f43392b;
        int size = arrayList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(cursorWindow);
        String[] strArr = aVar.f43391a;
        cursorWindow.setNumColumns(strArr.length);
        int i13 = 0;
        boolean z12 = false;
        while (i13 < size) {
            try {
                if (!cursorWindow.allocRow()) {
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i13);
                    cursorWindow.setNumColumns(strArr.length);
                    arrayList2.add(cursorWindow);
                    if (!cursorWindow.allocRow()) {
                        arrayList2.remove(cursorWindow);
                        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
                    }
                }
                Map map = (Map) arrayList.get(i13);
                int i14 = 0;
                boolean zPutDouble = true;
                while (true) {
                    if (i14 >= strArr.length) {
                        z12 = zPutDouble ? false : true;
                        i13++;
                    } else if (zPutDouble) {
                        String str = strArr[i14];
                        Object obj = map.get(str);
                        if (obj == null) {
                            zPutDouble = cursorWindow.putNull(i13, i14);
                        } else if (obj instanceof String) {
                            zPutDouble = cursorWindow.putString((String) obj, i13, i14);
                        } else if (obj instanceof Long) {
                            zPutDouble = cursorWindow.putLong(((Long) obj).longValue(), i13, i14);
                        } else if (obj instanceof Integer) {
                            zPutDouble = cursorWindow.putLong(((Integer) obj).intValue(), i13, i14);
                        } else if (obj instanceof Boolean) {
                            zPutDouble = cursorWindow.putLong(true != ((Boolean) obj).booleanValue() ? 0L : 1L, i13, i14);
                        } else if (obj instanceof byte[]) {
                            zPutDouble = cursorWindow.putBlob((byte[]) obj, i13, i14);
                        } else if (obj instanceof Double) {
                            zPutDouble = cursorWindow.putDouble(((Double) obj).doubleValue(), i13, i14);
                        } else {
                            if (!(obj instanceof Float)) {
                                throw new IllegalArgumentException("Unsupported object for column " + str + ": " + obj.toString());
                            }
                            zPutDouble = cursorWindow.putDouble(((Float) obj).floatValue(), i13, i14);
                        }
                        i14++;
                    }
                    if (z12) {
                        throw new zad("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                    }
                    cursorWindow.freeLastRow();
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i13);
                    cursorWindow.setNumColumns(strArr.length);
                    arrayList2.add(cursorWindow);
                    i13--;
                    i13++;
                }
            } catch (RuntimeException e12) {
                int size2 = arrayList2.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    ((CursorWindow) arrayList2.get(i15)).close();
                }
                throw e12;
            }
        }
        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public void close() {
        synchronized (this) {
            try {
                if (!this.zae) {
                    this.zae = true;
                    int i12 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.zah;
                        if (i12 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i12].close();
                        i12++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (this.zak && this.zah.length > 0 && !isClosed()) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    @KeepForSdk
    public boolean getBoolean(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getLong(i12, this.zab.getInt(str)) == 1;
    }

    @NonNull
    @KeepForSdk
    public byte[] getByteArray(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getBlob(i12, this.zab.getInt(str));
    }

    @KeepForSdk
    public int getCount() {
        return this.zad;
    }

    @KeepForSdk
    public int getInteger(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getInt(i12, this.zab.getInt(str));
    }

    @KeepForSdk
    public long getLong(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getLong(i12, this.zab.getInt(str));
    }

    @Nullable
    @KeepForSdk
    public Bundle getMetadata() {
        return this.zaj;
    }

    @KeepForSdk
    public int getStatusCode() {
        return this.zai;
    }

    @NonNull
    @KeepForSdk
    public String getString(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getString(i12, this.zab.getInt(str));
    }

    @KeepForSdk
    public int getWindowIndex(int i12) {
        int length;
        if (i12 < 0 || i12 >= this.zad) {
            throw new IllegalStateException();
        }
        int i13 = 0;
        while (true) {
            int[] iArr = this.zac;
            length = iArr.length;
            if (i13 >= length) {
                break;
            }
            if (i12 < iArr[i13]) {
                i13--;
                break;
            }
            i13++;
        }
        return i13 == length ? i13 - 1 : i13;
    }

    @KeepForSdk
    public boolean hasColumn(@NonNull String str) {
        return this.zab.containsKey(str);
    }

    @KeepForSdk
    public boolean hasNull(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].isNull(i12, this.zab.getInt(str));
    }

    @KeepForSdk
    public boolean isClosed() {
        boolean z12;
        synchronized (this) {
            z12 = this.zae;
        }
        return z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i12) {
        String[] strArr = this.zag;
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.l(parcel, 1, strArr, false);
        ai1.a.n(parcel, 2, this.zah, i12);
        int statusCode = getStatusCode();
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(statusCode);
        ai1.a.a(parcel, 4, getMetadata(), false);
        int i13 = this.zaa;
        ai1.a.r(parcel, 1000, 4);
        parcel.writeInt(i13);
        ai1.a.q(parcel, iP);
        if ((i12 & 1) != 0) {
            close();
        }
    }

    public final double zaa(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getDouble(i12, this.zab.getInt(str));
    }

    public final float zab(@NonNull String str, int i12, int i13) {
        zae(str, i12);
        return this.zah[i13].getFloat(i12, this.zab.getInt(str));
    }

    public final void zac(@NonNull String str, int i12, int i13, @NonNull CharArrayBuffer charArrayBuffer) {
        zae(str, i12);
        this.zah[i13].copyStringToBuffer(i12, this.zab.getInt(str), charArrayBuffer);
    }

    public final void zad() {
        this.zab = new Bundle();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            String[] strArr = this.zag;
            if (i13 >= strArr.length) {
                break;
            }
            this.zab.putInt(strArr[i13], i13);
            i13++;
        }
        this.zac = new int[this.zah.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.zah;
            if (i12 >= cursorWindowArr.length) {
                this.zad = numRows;
                return;
            }
            this.zac[i12] = numRows;
            numRows += this.zah[i12].getNumRows() - (numRows - cursorWindowArr[i12].getStartPosition());
            i12++;
        }
    }

    @SafeParcelable.Constructor
    public DataHolder(@SafeParcelable.Param(id = 1000) int i12, @SafeParcelable.Param(id = 1) String[] strArr, @SafeParcelable.Param(id = 2) CursorWindow[] cursorWindowArr, @SafeParcelable.Param(id = 3) int i13, @Nullable @SafeParcelable.Param(id = 4) Bundle bundle) {
        this.zae = false;
        this.zak = true;
        this.zaa = i12;
        this.zag = strArr;
        this.zah = cursorWindowArr;
        this.zai = i13;
        this.zaj = bundle;
    }

    @KeepForSdk
    public DataHolder(@NonNull String[] strArr, @NonNull CursorWindow[] cursorWindowArr, int i12, @Nullable Bundle bundle) {
        this.zae = false;
        this.zak = true;
        this.zaa = 1;
        g.i(strArr);
        this.zag = strArr;
        g.i(cursorWindowArr);
        this.zah = cursorWindowArr;
        this.zai = i12;
        this.zaj = bundle;
        zad();
    }

    public DataHolder(@NonNull Cursor cursor, int i12, @Nullable Bundle bundle) {
        int startPosition;
        di1.a aVar = new di1.a(cursor);
        for (int i13 = 0; i13 < 10 && (cursor instanceof CursorWrapper); i13++) {
            cursor = ((CursorWrapper) cursor).getWrappedCursor();
        }
        if (cursor instanceof AbstractWindowedCursor) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursor;
            aVar.f51373a = abstractWindowedCursor;
            String[] columnNames = aVar.getColumnNames();
            ArrayList arrayList = new ArrayList();
            try {
                int count = aVar.getCount();
                CursorWindow window = abstractWindowedCursor.getWindow();
                if (window == null || window.getStartPosition() != 0) {
                    startPosition = 0;
                } else {
                    window.acquireReference();
                    aVar.f51373a.setWindow(null);
                    arrayList.add(window);
                    startPosition = window.getNumRows();
                }
                while (startPosition < count && aVar.moveToPosition(startPosition)) {
                    CursorWindow window2 = aVar.f51373a.getWindow();
                    if (window2 != null) {
                        window2.acquireReference();
                        aVar.f51373a.setWindow(null);
                    } else {
                        window2 = new CursorWindow(false);
                        window2.setStartPosition(startPosition);
                        aVar.fillWindow(startPosition, window2);
                    }
                    if (window2.getNumRows() == 0) {
                        break;
                    }
                    arrayList.add(window2);
                    startPosition = window2.getStartPosition() + window2.getNumRows();
                }
                aVar.close();
                this(columnNames, (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]), i12, bundle);
                return;
            } catch (Throwable th2) {
                aVar.close();
                throw th2;
            }
        }
        throw new IllegalArgumentException("Unknown type: ".concat(cursor.getClass().getName()));
    }
}
