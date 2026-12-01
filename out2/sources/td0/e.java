package td0;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import com.aliexpress.component.photopickerv2.bean.UriPathInfo;
import com.aliexpress.component.photopickerv2.widget.cropimage.CropImageView;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:71:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0163 A[Catch: IOException -> 0x015f, TRY_LEAVE, TryCatch #5 {IOException -> 0x015f, blocks: (B:68:0x015b, B:72:0x0163), top: B:81:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:81:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static UriPathInfo a(FragmentActivity fragmentActivity, String str, String str2, MimeType mimeType) throws Throwable {
        File externalStoragePublicDirectory;
        OutputStream outputStreamOpenOutputStream;
        FileInputStream fileInputStream;
        Exception e;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "394624379")) {
            return (UriPathInfo) iSurgeon.surgeon$dispatch("394624379", new Object[]{fragmentActivity, str, str2, mimeType});
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", mimeType.toString());
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        }
        boolean zIsImage = MimeType.isImage(mimeType.toString());
        if (zIsImage) {
            int[] iArrF = f(str);
            contentValues.put("width", Integer.valueOf(iArrF[0]));
            contentValues.put("height", Integer.valueOf(iArrF[1]));
        } else {
            contentValues.put("duration", Long.valueOf(g(str)));
        }
        String str3 = "." + mimeType.getSuffix();
        StringBuilder sb = new StringBuilder();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-406221122")) {
            externalStoragePublicDirectory = (File) iSurgeon2.surgeon$dispatch("-406221122", new Object[0]);
        } else {
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
            if (!externalStoragePublicDirectory.exists()) {
                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            }
        }
        sb.append(externalStoragePublicDirectory.getAbsolutePath());
        String strA = b.b.a(File.separator, str2, str3, sb);
        try {
            contentValues.put("_data", strA);
        } catch (Exception unused) {
        }
        Uri uriInsert = fragmentActivity.getContentResolver().insert(zIsImage ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1493173803")) {
            ((Boolean) iSurgeon3.surgeon$dispatch("1493173803", new Object[]{fragmentActivity, str, uriInsert})).getClass();
        } else if (uriInsert != null) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    outputStreamOpenOutputStream = fragmentActivity.getContentResolver().openOutputStream(uriInsert);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            File file = new File(str);
                            if (file.exists()) {
                                fileInputStream = new FileInputStream(file);
                                try {
                                    try {
                                        b(outputStreamOpenOutputStream, fileInputStream);
                                        fileInputStream.close();
                                        outputStreamOpenOutputStream.close();
                                    } catch (Exception e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        if (outputStreamOpenOutputStream != null) {
                                            outputStreamOpenOutputStream.close();
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream2 = fileInputStream;
                                    if (fileInputStream2 != null) {
                                        try {
                                            fileInputStream2.close();
                                            if (outputStreamOpenOutputStream != null) {
                                                outputStreamOpenOutputStream.close();
                                            }
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                            throw th;
                                        }
                                    } else if (outputStreamOpenOutputStream != null) {
                                        outputStreamOpenOutputStream.close();
                                    }
                                    throw th;
                                }
                            } else {
                                outputStreamOpenOutputStream.close();
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                                if (outputStreamOpenOutputStream != null) {
                                    outputStreamOpenOutputStream.close();
                                }
                            } else if (outputStreamOpenOutputStream != null) {
                                outputStreamOpenOutputStream.close();
                            }
                            throw th;
                        }
                    } else if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.close();
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } catch (Exception e6) {
                fileInputStream = null;
                e = e6;
                outputStreamOpenOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStreamOpenOutputStream = null;
            }
        }
        return new UriPathInfo(uriInsert, strA);
    }

    public static boolean b(OutputStream outputStream, FileInputStream fileInputStream) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618944199")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-618944199", new Object[]{outputStream, fileInputStream})).booleanValue();
        }
        try {
            byte[] bArr = new byte[1444];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    try {
                        return true;
                    } catch (IOException e) {
                        return true;
                    }
                }
                outputStream.write(bArr, 0, i);
                outputStream.flush();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        } finally {
            try {
                outputStream.close();
                fileInputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    public static Uri c(long j, String str) {
        Uri contentUri;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "665087795")) {
            return (Uri) iSurgeon.surgeon$dispatch("665087795", new Object[]{str, Long.valueOf(j)});
        }
        if (j <= 0) {
            return null;
        }
        if (MimeType.isImage(str)) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MimeType.isVideo(str) ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(contentUri, j);
    }

    public static Uri d(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528624962")) {
            return (Uri) iSurgeon.surgeon$dispatch("-1528624962", new Object[]{context, str});
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = contentResolver.query(uri, new String[]{"_id"}, "_data=? ", new String[]{str}, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
        cursorQuery.close();
        return Uri.withAppendedPath(uri, InitSecurityBridge.BLANK_STRING + i);
    }

    public static int[] e(Context context, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794412346")) {
            return (int[]) iSurgeon.surgeon$dispatch("-794412346", new Object[]{context, uri});
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                return new int[]{bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight()};
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new int[]{0, 0};
    }

    public static int[] f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702627803")) {
            return (int[]) iSurgeon.surgeon$dispatch("702627803", new Object[]{str});
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            return new int[]{options.outWidth, options.outHeight};
        } catch (Exception e) {
            e.printStackTrace();
            return new int[]{0, 0};
        }
    }

    public static long g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "428256011")) {
            return ((Long) iSurgeon.surgeon$dispatch("428256011", new Object[]{str})).longValue();
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static String h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2131507774") ? (String) iSurgeon.surgeon$dispatch("-2131507774", new Object[]{str}) : URLConnection.getFileNameMap().getContentTypeFor(new File(str).getName());
    }

    public static String i(Activity activity, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1415346032") ? (String) iSurgeon.surgeon$dispatch("1415346032", new Object[]{activity, uri}) : activity.getContentResolver().getType(uri);
    }

    public static File j(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120842661")) {
            return (File) iSurgeon.surgeon$dispatch("-1120842661", new Object[]{activity});
        }
        File file = new File(activity.getExternalFilesDir(null), "imagePicker");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static Uri k(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744336418")) {
            return (Uri) iSurgeon.surgeon$dispatch("-744336418", new Object[]{context, str});
        }
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=? ", new String[]{str}, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        cursorQuery.close();
        return Uri.withAppendedPath(uri, InitSecurityBridge.BLANK_STRING + i);
    }

    public static Bitmap l(CropImageView cropImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2063075405")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-2063075405", new Object[]{cropImageView});
        }
        cropImageView.measure(View.MeasureSpec.makeMeasureSpec(cropImageView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(cropImageView.getMeasuredHeight(), 1073741824));
        cropImageView.setDrawingCacheQuality(1048576);
        cropImageView.setDrawingCacheEnabled(true);
        cropImageView.buildDrawingCache(true);
        return cropImageView.getDrawingCache(true);
    }
}
