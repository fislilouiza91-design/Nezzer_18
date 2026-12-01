package com.aliexpress.component.photopicker;

import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.PrintStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements j2.a.a<Cursor> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] c = {"_id", "title", "mime_type", "latitude", "longitude", "datetaken", "date_added", "date_modified", "_data", "orientation", "bucket_id", "_size", "bucket_display_name"};
    public static final Uri d = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    public final FragmentActivity a;
    public AlbumFragment b;

    public g(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final void a(k2.c<Cursor> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983623488")) {
            iSurgeon.surgeon$dispatch("983623488", new Object[]{this, cVar});
        }
    }

    public final void b(k2.c cVar, Object obj) {
        Cursor cursor = (Cursor) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299307745")) {
            iSurgeon.surgeon$dispatch("1299307745", new Object[]{this, cVar, cursor});
            return;
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("AllAlbumImagesLoader onLoadFinished called, data=");
        sb.append(cursor == null ? "null" : "exists");
        sb.append(", isClosed=");
        sb.append(cursor != null ? Boolean.valueOf(cursor.isClosed()) : "N/A");
        printStream.println(sb.toString());
        if (cursor != null && cursor.isClosed()) {
            System.out.println("AllAlbumImagesLoader onLoadFinished -> cursor is closed, skipping");
            return;
        }
        ArrayList<a61.b> arrayList = new ArrayList<>();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    arrayList.add(new a61.b(cursor));
                } catch (Exception e) {
                    System.out.println("AllAlbumImagesLoader onLoadFinished exception: " + e.getMessage());
                }
            }
        }
        PrintStream printStream2 = System.out;
        StringBuilder sb2 = new StringBuilder("AllAlbumImagesLoader onLoadFinished -> images.size=");
        sb2.append(arrayList.size());
        sb2.append(", support=");
        sb2.append(this.b == null ? "null" : "exists");
        printStream2.println(sb2.toString());
        AlbumFragment albumFragment = this.b;
        if (albumFragment != null) {
            albumFragment.Q2(arrayList);
        }
    }

    public final k2.c c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008708570")) {
            return (k2.c) iSurgeon.surgeon$dispatch("-2008708570", new Object[]{this, Integer.valueOf(i), null});
        }
        return new k2.b(this.a, d, c, (String) null, (String[]) null, "datetaken DESC, _id DESC");
    }

    public final void d(AlbumFragment albumFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453537232")) {
            iSurgeon.surgeon$dispatch("-1453537232", new Object[]{this, albumFragment});
        } else {
            this.b = albumFragment;
        }
    }
}
