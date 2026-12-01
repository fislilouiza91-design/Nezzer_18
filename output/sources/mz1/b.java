package mz1;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Cursor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CursorWindow f62565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62567c;

    public b(CursorWindow cursorWindow) {
        this.f62565a = cursorWindow;
        this.f62567c = cursorWindow.getNumRows();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void copyStringToBuffer(int i12, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void deactivate() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final byte[] getBlob(int i12) {
        return this.f62565a.getBlob(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final int getColumnCount() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final int getColumnIndex(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final String getColumnName(int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final int getCount() {
        return this.f62565a.getNumRows();
    }

    @Override // android.database.Cursor
    public final double getDouble(int i12) {
        return this.f62565a.getDouble(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final float getFloat(int i12) {
        return this.f62565a.getFloat(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final int getInt(int i12) {
        return this.f62565a.getInt(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final long getLong(int i12) {
        return this.f62565a.getLong(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public final int getPosition() {
        return this.f62566b;
    }

    @Override // android.database.Cursor
    public final short getShort(int i12) {
        return this.f62565a.getShort(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final String getString(int i12) {
        return this.f62565a.getString(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final int getType(int i12) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isAfterLast() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isBeforeFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean isFirst() {
        return this.f62566b == 0;
    }

    @Override // android.database.Cursor
    public final boolean isLast() {
        return this.f62566b == this.f62567c - 1;
    }

    @Override // android.database.Cursor
    public final boolean isNull(int i12) {
        return this.f62565a.isNull(this.f62566b, i12);
    }

    @Override // android.database.Cursor
    public final boolean move(int i12) {
        return moveToPosition(this.f62566b + i12);
    }

    @Override // android.database.Cursor
    public final boolean moveToFirst() {
        this.f62566b = 0;
        return this.f62567c > 0;
    }

    @Override // android.database.Cursor
    public final boolean moveToLast() {
        int i12 = this.f62567c;
        if (i12 <= 0) {
            return false;
        }
        this.f62566b = i12 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public final boolean moveToNext() {
        int i12 = this.f62566b;
        if (i12 >= this.f62567c - 1) {
            return false;
        }
        this.f62566b = i12 + 1;
        return true;
    }

    @Override // android.database.Cursor
    public final boolean moveToPosition(int i12) {
        if (i12 < 0 || i12 >= this.f62567c) {
            return false;
        }
        this.f62566b = i12;
        return true;
    }

    @Override // android.database.Cursor
    public final boolean moveToPrevious() {
        int i12 = this.f62566b;
        if (i12 <= 0) {
            return false;
        }
        this.f62566b = i12 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public final void registerContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final boolean requery() {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final Bundle respond(Bundle bundle) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void unregisterContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    @Override // android.database.Cursor
    public final void setExtras(Bundle bundle) {
    }
}
