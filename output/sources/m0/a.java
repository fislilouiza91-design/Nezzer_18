package m0;

import android.taobao.windvane.file.NotEnoughSpace;
import c1.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static boolean a(File file, boolean z12) {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                try {
                    for (File file2 : file.listFiles()) {
                        if (file2.isDirectory()) {
                            a(file2, true);
                        } else {
                            try {
                                file2.delete();
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                    }
                } catch (NullPointerException e13) {
                    e13.printStackTrace();
                }
            }
            if (z12) {
                try {
                    return file.delete();
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[SYNTHETIC] */
    public static byte[] b(File file) {
        FileInputStream fileInputStream;
        Throwable th2;
        FileChannel channel;
        try {
            if (!file.exists()) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                channel = fileInputStream.getChannel();
                try {
                    try {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) channel.size());
                        channel.read(byteBufferAllocate);
                        byte[] bArrArray = byteBufferAllocate.array();
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                        }
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                        return bArrArray;
                    } catch (Exception unused3) {
                        n.h();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (channel != null) {
                            try {
                                channel.close();
                            } catch (IOException unused5) {
                            }
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused6) {
                        }
                    }
                    if (channel != null) {
                        throw th2;
                    }
                    try {
                        channel.close();
                        throw th2;
                    } catch (IOException unused7) {
                        throw th2;
                    }
                }
            } catch (Exception unused8) {
                channel = null;
            } catch (Throwable th4) {
                th2 = th4;
                channel = null;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (channel != null) {
                    throw th2;
                }
                channel.close();
                throw th2;
            }
        } catch (Exception unused9) {
            channel = null;
            fileInputStream = null;
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            channel = null;
        }
        n.h();
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (channel != null) {
            channel.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[SYNTHETIC] */
    public static boolean c(File file, ByteBuffer byteBuffer) throws NotEnoughSpace {
        FileChannel fileChannel;
        FileOutputStream fileOutputStream = null;
        channel = null;
        FileChannel channel = null;
        fileOutputStream = null;
        try {
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return false;
                }
                parentFile.mkdirs();
                file.createNewFile();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                channel = fileOutputStream2.getChannel();
                byteBuffer.position(0);
                channel.write(byteBuffer);
                channel.force(true);
                try {
                    fileOutputStream2.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                try {
                    channel.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                return true;
            } catch (Exception e14) {
                e = e14;
                fileChannel = channel;
                fileOutputStream = fileOutputStream2;
                try {
                    String message = e.getMessage();
                    if (message != null && message.contains("ENOSPC")) {
                        throw new NotEnoughSpace("not enouth space in flash");
                    }
                    file.delete();
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    if (fileChannel != null) {
                        throw th;
                    }
                    try {
                        fileChannel.close();
                        throw th;
                    } catch (IOException e18) {
                        e18.printStackTrace();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileChannel = channel;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (fileChannel != null) {
                    throw th;
                }
                fileChannel.close();
                throw th;
            }
        } catch (Exception e19) {
            e = e19;
            fileChannel = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
        }
    }
}
