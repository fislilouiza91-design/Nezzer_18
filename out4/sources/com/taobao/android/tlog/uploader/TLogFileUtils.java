package com.taobao.android.tlog.uploader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TLogFileUtils {
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:61:? A[SYNTHETIC] */
    public static File copyFile(File file, File file2) throws Exception {
        Throwable th;
        FileChannel channel;
        int i = 0;
        while (true) {
            FileChannel fileChannel = null;
            if (i >= 3) {
                return null;
            }
            try {
                if (!file2.exists()) {
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    file2.createNewFile();
                }
                FileChannel channel2 = new FileInputStream(file).getChannel();
                try {
                    channel = new FileOutputStream(file2).getChannel();
                    try {
                        channel2.transferTo(0L, channel2.size(), channel);
                        channel2.close();
                        if (channel != null) {
                            channel.close();
                        }
                        return file2;
                    } catch (Exception e) {
                        e = e;
                        fileChannel = channel2;
                        try {
                            file2.delete();
                            if (i == 2) {
                                throw e;
                            }
                            if (fileChannel != null) {
                                fileChannel.close();
                            }
                            if (channel != null) {
                                channel.close();
                            }
                            i++;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileChannel != null) {
                                fileChannel.close();
                            }
                            if (channel != null) {
                                throw th;
                            }
                            channel.close();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileChannel = channel2;
                        if (fileChannel != null) {
                            fileChannel.close();
                        }
                        if (channel != null) {
                            throw th;
                        }
                        channel.close();
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    channel = null;
                } catch (Throwable th4) {
                    th = th4;
                    channel = null;
                }
            } catch (Exception e3) {
                e = e3;
                channel = null;
            } catch (Throwable th5) {
                th = th5;
                channel = null;
            }
            i++;
        }
    }
}
