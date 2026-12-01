package com.taobao.downloader.download.impl2;

import android.os.Environment;
import com.taobao.analysis.v3.Constants;
import com.taobao.downloader.download.IDownloader;
import com.taobao.downloader.download.IListener;
import com.taobao.downloader.download.protocol.DLConnection;
import com.taobao.downloader.download.protocol.DLInputStream;
import com.taobao.downloader.request.Param;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.util.Dlog;
import com.taobao.downloader.util.DownloadErrorCode;
import com.taobao.downloader.util.FileUtils;
import com.taobao.downloader.util.MonitorUtil;
import com.taobao.downloader.util.Switcher;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DefaultDownloader2 implements IDownloader {
    public static final int ST_CANCELED = 2;
    public static final int ST_PAUSED = 1;
    private static final String TAG = "Downloader";
    private InputContext inputContext;
    private int mStatus;
    private OutputContext outputContext;

    private boolean doNetworkDownload() throws Throwable {
        DLInputStream inputStream;
        DLConnection connection;
        Throwable th;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            connection = getConnection();
            try {
                MonitorUtil.DownloadStat downloadStat = this.outputContext.downloadStat;
                downloadStat.connectTime = (System.currentTimeMillis() - jCurrentTimeMillis) + downloadStat.connectTime;
                if (connection == null) {
                    if (connection != null) {
                        try {
                            connection.disConnect();
                            return false;
                        } catch (Throwable th2) {
                            Dlog.e(TAG, "on exception", th2, new Object[0]);
                        }
                    }
                    return false;
                }
                try {
                    try {
                        inputStream = connection.getInputStream();
                        if (inputStream == null) {
                            try {
                                throw new IOException("inputstream is null");
                            } catch (IOException e) {
                                e = e;
                                Dlog.e(TAG, "conn.getinputstream exception", e, new Object[0]);
                                this.outputContext.errorInfo.addErrorInfo(-12, DownloadErrorCode.GET_INPUTSTREAM, connection.getErrorMsg()).connectError = true;
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th3) {
                                        Dlog.e(TAG, "on exception", th3, new Object[0]);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th4) {
                                    Dlog.e(TAG, "on exception", th4, new Object[0]);
                                }
                                return false;
                            }
                        }
                        try {
                            RandomAccessFile randomAccessFile3 = this.inputContext.getRandomAccessFile();
                            if (randomAccessFile3 == null) {
                                throw new FileNotFoundException("outputStream is null");
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            boolean zSaveData = saveData(inputStream, randomAccessFile3);
                            MonitorUtil.DownloadStat downloadStat2 = this.outputContext.downloadStat;
                            downloadStat2.downloadTime = (System.currentTimeMillis() - jCurrentTimeMillis2) + downloadStat2.downloadTime;
                            if (!zSaveData) {
                                if (randomAccessFile3 != null) {
                                    try {
                                        randomAccessFile3.close();
                                    } catch (IOException e2) {
                                        Dlog.e(TAG, "on exception", e2, new Object[0]);
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th5) {
                                        Dlog.e(TAG, "on exception", th5, new Object[0]);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th6) {
                                    Dlog.e(TAG, "on exception", th6, new Object[0]);
                                }
                                return false;
                            }
                            if (!this.inputContext.hitTmpCache()) {
                                this.inputContext.tempFile.delete();
                                this.outputContext.errorInfo.addErrorInfo(this.inputContext.getFileErrorCode(), 106, "download invalid");
                                if (randomAccessFile3 != null) {
                                    try {
                                        randomAccessFile3.close();
                                    } catch (IOException e3) {
                                        Dlog.e(TAG, "on exception", e3, new Object[0]);
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th7) {
                                        Dlog.e(TAG, "on exception", th7, new Object[0]);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th8) {
                                    Dlog.e(TAG, "on exception", th8, new Object[0]);
                                }
                                return false;
                            }
                            InputContext inputContext = this.inputContext;
                            if (FileUtils.mvFile(inputContext.tempFile, inputContext.downloadFile)) {
                                this.outputContext.successCode = 10;
                                if (randomAccessFile3 != null) {
                                    try {
                                        randomAccessFile3.close();
                                    } catch (IOException e4) {
                                        Dlog.e(TAG, "on exception", e4, new Object[0]);
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th9) {
                                        Dlog.e(TAG, "on exception", th9, new Object[0]);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th10) {
                                    Dlog.e(TAG, "on exception", th10, new Object[0]);
                                }
                                return true;
                            }
                            this.outputContext.errorInfo.addErrorInfo(-11, this.inputContext.downloadFile.getParentFile().canWrite() ? 104 : DownloadErrorCode.MV_CANTWRITE, "rename tmp file error").ioError = true;
                            if (randomAccessFile3 != null) {
                                try {
                                    randomAccessFile3.close();
                                } catch (IOException e5) {
                                    Dlog.e(TAG, "on exception", e5, new Object[0]);
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th11) {
                                    Dlog.e(TAG, "on exception", th11, new Object[0]);
                                }
                            }
                            try {
                                connection.disConnect();
                            } catch (Throwable th12) {
                                Dlog.e(TAG, "on exception", th12, new Object[0]);
                            }
                            return false;
                        } catch (FileNotFoundException e6) {
                            Dlog.e(TAG, "getRandomAccessFile", e6, new Object[0]);
                            this.outputContext.errorInfo.addErrorInfo(-11, 103, connection.getErrorMsg()).ioError = true;
                            if (0 != 0) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException e7) {
                                    Dlog.e(TAG, "on exception", e7, new Object[0]);
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th13) {
                                    Dlog.e(TAG, "on exception", th13, new Object[0]);
                                }
                            }
                            try {
                                connection.disConnect();
                            } catch (Throwable th14) {
                                Dlog.e(TAG, "on exception", th14, new Object[0]);
                            }
                            return false;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        randomAccessFile = null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    inputStream = null;
                }
            } catch (Throwable th16) {
                inputStream = null;
                th = th16;
                randomAccessFile = null;
            }
        } catch (Throwable th17) {
            inputStream = null;
            connection = null;
            th = th17;
            randomAccessFile = null;
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e9) {
                Dlog.e(TAG, "on exception", e9, new Object[0]);
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable th18) {
                Dlog.e(TAG, "on exception", th18, new Object[0]);
            }
        }
        if (connection == null) {
            throw th;
        }
        try {
            connection.disConnect();
            throw th;
        } catch (Throwable th19) {
            Dlog.e(TAG, "on exception", th19, new Object[0]);
            throw th;
        }
    }

    private DLConnection getConnection() {
        InputContext inputContext = this.inputContext;
        DLConnection connection = Switcher.getConnection(inputContext.mTask.item, inputContext.mConfig);
        try {
            InputContext inputContext2 = this.inputContext;
            connection.openConnection(inputContext2.url, inputContext2.mConfig);
            connection.addRequestProperty("f-refer", "download_" + this.inputContext.mTask.param.bizId);
            long previousFileSize = this.inputContext.getPreviousFileSize();
            if (0 != previousFileSize) {
                String str = "bytes=" + previousFileSize + "-";
                Dlog.i(TAG, "getConnection", "add request property range", str);
                connection.addRequestProperty("Range", str);
                this.outputContext.downloadStat.range = true;
            } else {
                this.outputContext.downloadStat.range = false;
            }
            try {
                connection.connect();
                try {
                    int statusCode = connection.getStatusCode();
                    if (this.inputContext.isHttpStatusCodeOk(connection.getDownloadLength(), statusCode)) {
                        return connection;
                    }
                    this.outputContext.errorInfo.addErrorInfo(-12, statusCode, connection.getErrorMsg()).connectError = true;
                    return null;
                } catch (Exception e) {
                    Dlog.e(TAG, "conn.getstatuscode exception", e, new Object[0]);
                    this.outputContext.errorInfo.addErrorInfo(-12, DownloadErrorCode.GET_STATUS, connection.getErrorMsg()).connectError = true;
                    return null;
                }
            } catch (IOException e2) {
                Dlog.e(TAG, "conn.conn exception", e2, new Object[0]);
                this.outputContext.errorInfo.addErrorInfo(-12, DownloadErrorCode.DO_CONNECTION, connection.getErrorMsg()).connectError = true;
                return null;
            }
        } catch (IOException e3) {
            Dlog.e(TAG, "conn.open exception", e3, new Object[0]);
            this.outputContext.errorInfo.addErrorInfo(-12, DownloadErrorCode.OPEN_CONNECTION, connection.getErrorMsg()).connectError = true;
            return null;
        }
    }

    private String getErrorMsg(Throwable th) {
        if (!(th instanceof RuntimeException) || th.getMessage() == null || th.getMessage().length() >= 20) {
            return th.getClass().getSimpleName();
        }
        return th.getClass().getSimpleName() + Constants.Symbol.COLON + th.getMessage();
    }

    private int getStatus() {
        int i = this.mStatus;
        if (i <= 0) {
            return 0;
        }
        if ((i & 1) == 1) {
            return 1;
        }
        if ((i & 2) != 2) {
            return 0;
        }
        if (this.inputContext.tempFile.exists()) {
            this.inputContext.tempFile.delete();
        }
        return 2;
    }

    private boolean isAvailableSapce(long j) {
        return Environment.getExternalStorageDirectory().getFreeSpace() >= j;
    }

    private boolean saveData(DLInputStream dLInputStream, RandomAccessFile randomAccessFile) {
        if (dLInputStream == null || randomAccessFile == null) {
            OutputContext.ErrorInfo errorInfo = this.outputContext.errorInfo;
            StringBuilder sb = new StringBuilder("savedataParam:");
            sb.append(dLInputStream == null);
            sb.append("|");
            sb.append(randomAccessFile == null);
            errorInfo.addErrorInfo(-19, 0, sb.toString());
            return false;
        }
        this.outputContext.mDownloadSize = this.inputContext.tempFile.length();
        FileChannel channel = randomAccessFile.getChannel();
        try {
            channel.position(randomAccessFile.length());
            byte[] bArr = new byte[Switcher.getDLReadBufferSize()];
            while (true) {
                int status = getStatus();
                if (status > 0) {
                    this.outputContext.errorInfo.addErrorInfo(-20, status, "");
                    return false;
                }
                try {
                    int i = dLInputStream.read(bArr);
                    if (-1 == i) {
                        return true;
                    }
                    this.outputContext.hasReadData = true;
                    try {
                        channel.write(ByteBuffer.wrap(bArr, 0, i));
                        OutputContext outputContext = this.outputContext;
                        long j = i;
                        outputContext.mDownloadSize += j;
                        outputContext.downloadStat.traffic += j;
                        outputContext.updateProgress();
                    } catch (IOException e) {
                        Dlog.e(TAG, "fc.write exception", e, new Object[0]);
                        this.outputContext.errorInfo.addErrorInfo(-11, 102, getErrorMsg(e)).ioError = true;
                        return false;
                    }
                } catch (Exception e2) {
                    Dlog.e(TAG, "input.read exception", e2, new Object[0]);
                    this.outputContext.errorInfo.addErrorInfo(-12, 201, getErrorMsg(e2)).readStreamError = true;
                    return false;
                }
            }
        } catch (IOException e3) {
            Dlog.e(TAG, "fc.position exception", e3, new Object[0]);
            this.outputContext.errorInfo.addErrorInfo(-11, 101, getErrorMsg(e3)).ioError = true;
            return false;
        }
    }

    @Override // com.taobao.downloader.download.IDownloader
    public void cancel() {
        this.mStatus |= 2;
    }

    @Override // com.taobao.downloader.download.IDownloader
    public void download(SingleTask singleTask, IListener iListener) {
        OutputContext outputContext;
        this.inputContext = new InputContext(singleTask);
        this.outputContext = new OutputContext(iListener);
        try {
            int status = getStatus();
            if (status <= 0) {
                try {
                    this.inputContext.prepareDownload();
                    if (this.inputContext.hitFileCache()) {
                        outputContext = this.outputContext;
                        outputContext.successCode = 11;
                    } else if (this.inputContext.hitTmpCache()) {
                        InputContext inputContext = this.inputContext;
                        if (FileUtils.mvFile(inputContext.tempFile, inputContext.downloadFile)) {
                            this.outputContext.successCode = 11;
                        } else {
                            this.outputContext.errorInfo.addErrorInfo(-11, this.inputContext.downloadFile.getParentFile().canWrite() ? 104 : DownloadErrorCode.MV_CANTWRITE, "rename tmp file error").ioError = true;
                        }
                    } else {
                        if (!isAvailableSapce(singleTask.item.size)) {
                            OutputContext outputContext2 = this.outputContext;
                            OutputContext.ErrorInfo errorInfo = outputContext2.errorInfo;
                            errorInfo.success = false;
                            errorInfo.errorCode = -21;
                            InputContext inputContext2 = this.inputContext;
                            Param param = inputContext2.mTask.param;
                            param.retryTimes = 0;
                            param.callbackCondition = 0;
                            outputContext2.callback(inputContext2);
                            return;
                        }
                        doNetworkDownload();
                    }
                } catch (Throwable th) {
                    this.outputContext.errorInfo.addErrorInfo(-10, 0, singleTask.item.url).urlError = true;
                    Dlog.e(TAG, "prepare download exception", th, new Object[0]);
                }
                outputContext.callback(this.inputContext);
            }
            this.outputContext.errorInfo.addErrorInfo(-20, status, "");
            outputContext = this.outputContext;
            outputContext.callback(this.inputContext);
        } catch (Throwable th2) {
            try {
                Dlog.e(TAG, "do download exception", th2, new Object[0]);
                this.outputContext.errorInfo.addErrorInfo(-19, DownloadErrorCode.DOWNLOAD_EXCP, getErrorMsg(th2));
            } finally {
                this.outputContext.callback(this.inputContext);
            }
        }
    }

    @Override // com.taobao.downloader.download.IDownloader
    public void pause() {
        this.mStatus |= 1;
    }
}
