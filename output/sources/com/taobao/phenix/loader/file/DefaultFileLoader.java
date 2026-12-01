package com.taobao.phenix.loader.file;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import com.alibaba.fastjson.serializer.b;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.SchemeInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultFileLoader implements FileLoader {
    public String getThumbnailPath(Context context, String str, int i12, boolean z12) {
        Cursor cursorQueryMiniThumbnail;
        Uri uri = z12 ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=?", new String[]{str}, null);
        long j12 = -1;
        if (cursorQuery != null) {
            j12 = cursorQuery.moveToFirst() ? cursorQuery.getInt(cursorQuery.getColumnIndex("_id")) : -1L;
            cursorQuery.close();
        }
        String string = null;
        if (j12 > 0) {
            if (z12) {
                cursorQueryMiniThumbnail = contentResolver.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, new String[]{"_data"}, "video_id=" + j12 + " AND kind=" + i12, null, null);
            } else {
                cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(contentResolver, j12, i12, null);
            }
            if (cursorQueryMiniThumbnail != null) {
                string = cursorQueryMiniThumbnail.moveToFirst() ? cursorQueryMiniThumbnail.getString(cursorQueryMiniThumbnail.getColumnIndexOrThrow("_data")) : null;
                cursorQueryMiniThumbnail.close();
            }
        }
        return string;
    }

    @Override // com.taobao.phenix.loader.file.FileLoader
    public ResponseData load(SchemeInfo schemeInfo, String str, Map<String, String> map) throws Resources.NotFoundException, IOException, UnSupportedSchemeException {
        int i12 = schemeInfo.type;
        if (i12 == 33) {
            String thumbnailPath = schemeInfo.path;
            int i13 = schemeInfo.thumbnailType;
            if (i13 == 1 || i13 == 3) {
                Context contextApplicationContext = Phenix.instance().applicationContext();
                if (contextApplicationContext == null) {
                    throw new IOException("Phenix.with(Context) hasn't been called before FileLoader(thumbnail) loading");
                }
                String thumbnailPath2 = getThumbnailPath(contextApplicationContext, thumbnailPath, schemeInfo.thumbnailType, false);
                thumbnailPath = TextUtils.isEmpty(thumbnailPath2) ? getThumbnailPath(contextApplicationContext, thumbnailPath, schemeInfo.thumbnailType, true) : thumbnailPath2;
                if (TextUtils.isEmpty(thumbnailPath) || !u.c(thumbnailPath)) {
                    if (!schemeInfo.useOriginIfThumbNotExist) {
                        throw new IOException(b.c(schemeInfo.thumbnailType, ") failed from local path", new StringBuilder("Retrieved thumbnail(type:")));
                    }
                    thumbnailPath = schemeInfo.path;
                }
            }
            File file = new File(thumbnailPath);
            return new ResponseData(new FileInputStream(file), (int) file.length());
        }
        if (i12 == 34) {
            Context contextApplicationContext2 = Phenix.instance().applicationContext();
            if (contextApplicationContext2 == null) {
                throw new IOException("Phenix.with(Context) hasn't been called before FileLoader(asset) loading");
            }
            InputStream inputStreamOpen = contextApplicationContext2.getResources().getAssets().open(schemeInfo.path);
            return new ResponseData(inputStreamOpen, inputStreamOpen.available());
        }
        if (i12 == 36) {
            Context contextApplicationContext3 = Phenix.instance().applicationContext();
            if (contextApplicationContext3 == null) {
                throw new IOException("Phenix.with(Context) hasn't been called before FileLoader(resource) loading");
            }
            TypedValue typedValue = new TypedValue();
            InputStream inputStreamOpenRawResource = contextApplicationContext3.getResources().openRawResource(schemeInfo.resId, typedValue);
            return new ResponseData(inputStreamOpenRawResource, inputStreamOpenRawResource.available(), typedValue);
        }
        if (i12 == 40) {
            byte[] bArrDecode = Base64.decode(schemeInfo.base64, 0);
            return new ResponseData(bArrDecode, 0, bArrDecode.length);
        }
        if (i12 != 48) {
            throw new UnSupportedSchemeException(i12);
        }
        try {
            return Phenix.instance().getExtendedSchemeHandlers().get(schemeInfo.handleIndex).handleScheme(str);
        } catch (IndexOutOfBoundsException unused) {
            throw new UnSupportedSchemeException(i12);
        }
    }
}
