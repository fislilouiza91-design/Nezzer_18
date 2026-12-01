package od0;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.LongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends k2.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] v = {"_id", "bucket_id", "bucket_display_name", "uri", "count"};
    public static final String[] w = {"_id", "bucket_id", "bucket_display_name", "mime_type"};
    public boolean t;
    public boolean u;

    public static k2.b o(Context context, Set<MimeType> set, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373484007")) {
            return (k2.b) iSurgeon.surgeon$dispatch("373484007", new Object[]{context, set, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String[] strArr = new String[mimeTypeList.size()];
        Iterator<String> it = mimeTypeList.iterator();
        String strB = InitSecurityBridge.BLANK_STRING;
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next();
            strB = "mime_type =? OR ".concat(strB);
            i++;
        }
        if (strB.endsWith(" OR ")) {
            strB = anet.channel.session.h.b(4, 0, strB);
        }
        h hVar = new h(context, i.a, w, android.taobao.windvane.extra.uc.i.b("(media_type=3 OR media_type=1) AND _size>0 AND (", strB, ")"), strArr, "date_modified DESC");
        hVar.t = z;
        hVar.u = z2;
        return hVar;
    }

    public static Uri p(Cursor cursor) {
        Uri uri;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143947638")) {
            return (Uri) iSurgeon.surgeon$dispatch("143947638", new Object[]{cursor});
        }
        long j = cursor.getLong(cursor.getColumnIndex("_id"));
        String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        if (MimeType.isImage(string)) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MimeType.isVideo(string) ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : i.a;
        }
        return ContentUris.withAppendedId(uri, j);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784294676")) {
            iSurgeon.surgeon$dispatch("1784294676", new Object[]{this});
        }
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final Cursor k() {
        char c;
        char c2;
        Uri uriP;
        int i;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054876092")) {
            return (Cursor) iSurgeon.surgeon$dispatch("1054876092", new Object[]{this});
        }
        Cursor cursorN = super.n();
        String[] strArr = v;
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        LongSparseArray longSparseArray = new LongSparseArray();
        if (cursorN != null) {
            while (cursorN.moveToNext()) {
                long j = cursorN.getLong(cursorN.getColumnIndex("bucket_id"));
                Long l = (Long) longSparseArray.get(j);
                long jLongValue = 1;
                if (l != null) {
                    jLongValue = 1 + l.longValue();
                }
                longSparseArray.put(j, Long.valueOf(jLongValue));
            }
        }
        MatrixCursor matrixCursor2 = new MatrixCursor(strArr);
        if (cursorN == null || !cursorN.moveToFirst()) {
            c = 1;
            c2 = 0;
            uriP = null;
            i = 0;
        } else {
            uriP = p(cursorN);
            HashSet hashSet = new HashSet();
            i = 0;
            do {
                long j2 = cursorN.getLong(cursorN.getColumnIndex("bucket_id"));
                if (hashSet.contains(Long.valueOf(j2))) {
                    c = 1;
                    c2 = 0;
                } else {
                    long j3 = cursorN.getLong(cursorN.getColumnIndex("_id"));
                    c = 1;
                    String string2 = cursorN.getString(cursorN.getColumnIndex("bucket_display_name"));
                    Uri uriP2 = p(cursorN);
                    long jLongValue2 = ((Long) longSparseArray.get(j2)).longValue();
                    c2 = 0;
                    matrixCursor2.addRow(new String[]{Long.toString(j3), Long.toString(j2), string2, uriP2.toString(), String.valueOf(jLongValue2)});
                    hashSet.add(Long.valueOf(j2));
                    i = (int) (((long) i) + jLongValue2);
                }
            } while (cursorN.moveToNext());
        }
        boolean z = this.t;
        Context context = ((k2.c) this).c;
        boolean z2 = this.u;
        if (z2 && z) {
            string = context.getString(2131890182);
        } else if (z2) {
            string = context.getString(2131890183);
        } else {
            string = z ? context.getString(2131890184) : InitSecurityBridge.BLANK_STRING;
        }
        matrixCursor.addRow(new String[]{ImageSet.ID_ALL_MEDIA, ImageSet.ID_ALL_MEDIA, string, uriP == null ? null : uriP.toString(), String.valueOf(i)});
        Cursor[] cursorArr = new Cursor[2];
        cursorArr[c2] = matrixCursor;
        cursorArr[c] = matrixCursor2;
        return new MergeCursor(cursorArr);
    }
}
