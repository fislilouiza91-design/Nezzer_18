package com.taobao.av.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Environment;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MediaFileUtils {
    public static boolean checkSDCardAvailable() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static int getDuration(Context context, String str) {
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, Uri.parse(str));
        if (mediaPlayerCreate == null) {
            return 0;
        }
        int duration = mediaPlayerCreate.getDuration();
        mediaPlayerCreate.release();
        return duration;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    public static String getVideoPath(Context context, Uri uri) throws Throwable {
        String string;
        Throwable th;
        String strReplace;
        if (context == null || uri == null) {
            return "";
        }
        Cursor cursor = null;
        string = null;
        string = null;
        String string2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        Cursor cursor3 = null;
        try {
            try {
                if (uri.getScheme().toString().compareTo("content") != 0) {
                    if (uri.getScheme().compareTo(MonitorCacheEvent.CACHE_FILE) == 0) {
                        string = uri.toString();
                        try {
                            strReplace = uri.toString().replace("file://", "");
                        } catch (Exception unused) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            return string;
                        }
                    } else {
                        strReplace = null;
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return strReplace;
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_size"));
                        }
                    } catch (Exception unused2) {
                        String str = string2;
                        cursor = cursorQuery;
                        string = str;
                        if (cursor != null) {
                            cursor.close();
                        }
                        return string;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor3 = cursorQuery;
                        if (cursor3 == null) {
                            throw th;
                        }
                        cursor3.close();
                        throw th;
                    }
                }
                String str2 = string2;
                cursor2 = cursorQuery;
                strReplace = str2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                return strReplace;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused3) {
            string = cursor;
        }
        if (cursor != null) {
            cursor.close();
        }
        return string;
    }

    public static long getVideoSize(Context context, Uri uri) {
        if (context != null && uri != null) {
            Cursor cursorQuery = null;
            try {
                if (uri.getScheme().toString().compareTo("content") == 0) {
                    cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                        cursorQuery.close();
                        return j;
                    }
                } else if (uri.getScheme().compareTo(MonitorCacheEvent.CACHE_FILE) == 0) {
                    uri.toString();
                    uri.toString().replace("file://", "");
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception unused) {
                if (0 != 0) {
                }
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        }
        return -1L;
    }

    public static Bitmap getVideoThumbnail(String str, int i, int i2, int i3) {
        return ThumbnailUtils.extractThumbnail(ThumbnailUtils.createVideoThumbnail(str, i3), i, i2, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.FileOutputStream] */
    public static String savePhotoToSDCard(Bitmap bitmap, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (!checkSDCardAvailable()) {
            return "";
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, str2);
        String absolutePath = null;
        absolutePath = null;
        absolutePath = null;
        absolutePath = null;
        absolutePath = null;
        ?? r4 = 0;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    if (bitmap != 0) {
                        try {
                            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream)) {
                                fileOutputStream.flush();
                            }
                        } catch (FileNotFoundException e) {
                            e = e;
                            file2.delete();
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return absolutePath;
                        } catch (IOException e2) {
                            e = e2;
                            file2.delete();
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            return absolutePath;
                        }
                    }
                    absolutePath = file2.getAbsolutePath();
                    fileOutputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (FileNotFoundException e4) {
                e = e4;
                fileOutputStream = null;
            } catch (IOException e5) {
                e = e5;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                if (r4 != 0) {
                    try {
                        r4.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
            return absolutePath;
        } catch (Throwable th2) {
            th = th2;
            r4 = str2;
        }
    }
}
